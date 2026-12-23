#!/usr/bin/env python3
"""Build the Android Studio language plugin offline. Only --fetch allows a download."""

from __future__ import annotations

import argparse
from dataclasses import dataclass
import hashlib
import io
import json
import os
from pathlib import Path
import re
import shutil
import subprocess
from typing import cast
import urllib.request
import xml.etree.ElementTree as ET
from zipfile import ZIP_DEFLATED, ZipFile, ZipInfo

ROOT = Path(__file__).resolve().parent
PLUGIN = "studio-zh-cn"
DEFAULT_BRANCH = "262"
OUTPUT = Path(f"dist/AndroidStudio-zh-CN-{DEFAULT_BRANCH}.zip")

PINNED_BASE_JARS: dict[str, tuple[str, str]] = {
    "262": (
        "https://github.com/buffcow/AndroidStudioChineseLanguagePack/releases/download/zh.262/localization-zh-262.jar",
        "a8246f5b029f80fa0324a467b22a24f4115307f2999cf3ebce2d11dfba2f6ac1",
    ),
}

SIDE_BUNDLE_PREFIXES = (
    "plugins/android",
    "plugins/design-tools",
    "plugins/gemini",
    "plugins/url-assistant",
    "plugins/firebase",
)
SIDE_XML_FILES = (
    "connection_assistant_bundle_zh.xml",
    "connection_assistant_unsupported_bundle_zh.xml",
    "url_assist_tutorial_bundle_zh.xml",
    "url_assist_tutorial_bundle_with_ai_zh.xml",
)
EXTRA_KEY_PREFIXES = ("action.", "group.", "configurable.", "toolwindow.", "notification.group.")
EXCLUDED_FEEDBACK_KEYS = (
    "dialog.feedback.consent.withEmail",
    "dialog.feedback.consent.withoutEmail",
)
PROPERTIES_CONTROLS = {"\n": r"\n", "\r": r"\r", "\t": r"\t", "\f": r"\f"}

BundleMap = dict[str, dict[str, str]]


@dataclass(frozen=True)
class StudioVersion:
    branch: str
    build_number: str
    version: str


@dataclass(frozen=True)
class BuildArgs:
    fetch: bool
    base_jar: Path | None
    since_build: str | None
    until_build: str | None
    output: Path | None
    strict: bool


def parse_args(argv: list[str] | None = None) -> BuildArgs:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument(
        "--fetch",
        action="store_true",
        help="download a base localization JAR if absent",
    )
    parser.add_argument(
        "--base-jar",
        type=Path,
        default=None,
        help="path to a base Chinese localization JAR (overrides BASE_JAR env var)",
    )
    parser.add_argument(
        "--since-build",
        type=str,
        default=None,
        help="override plugin.xml since-build (defaults to detected Studio branch, e.g. 262)",
    )
    parser.add_argument(
        "--until-build",
        type=str,
        default=None,
        help='override plugin.xml until-build (defaults to "<branch>.*"; pass "" for open-ended)',
    )
    parser.add_argument(
        "--output",
        type=Path,
        default=None,
        help="output zip path (defaults to dist/AndroidStudio-zh-CN-<branch>.zip)",
    )
    parser.add_argument(
        "--strict",
        action="store_true",
        help="fail if any bundle in bundles.tsv or overrides.json is absent in STUDIO_HOME",
    )
    ns = parser.parse_args(argv)
    return BuildArgs(
        fetch=bool(ns.fetch),
        base_jar=cast(Path | None, ns.base_jar),
        since_build=cast(str | None, ns.since_build),
        until_build=cast(str | None, ns.until_build),
        output=cast(Path | None, ns.output),
        strict=bool(ns.strict),
    )


def studio_home() -> Path:
    if "STUDIO_HOME" in os.environ:
        return Path(os.environ["STUDIO_HOME"]).resolve()
    raise SystemExit("Set STUDIO_HOME to an Android Studio installation, or enter `nix develop`.")


def detect_studio_version(studio: Path) -> StudioVersion:
    product_info_path = studio / "product-info.json"
    if product_info_path.is_file():
        info = cast(dict[str, object], json.loads(product_info_path.read_text("utf-8")))
        build_number = str(info.get("buildNumber", "")).strip()
        version = str(info.get("version", "")).strip()
        match = re.search(r"(\d{3})\.", build_number)
        if match:
            return StudioVersion(
                branch=match.group(1),
                build_number=build_number,
                version=version or build_number,
            )

    build_txt = studio / "build.txt"
    if build_txt.is_file():
        raw = build_txt.read_text("utf-8").strip()
        match = re.search(r"(\d{3})(?:\.[\d.]+)?", raw)
        if match:
            return StudioVersion(branch=match.group(1), build_number=raw, version=raw)

    return StudioVersion(branch=DEFAULT_BRANCH, build_number=DEFAULT_BRANCH, version="unknown")


def default_output_for(studio: Path) -> Path:
    info = detect_studio_version(studio)
    return Path(f"dist/AndroidStudio-zh-CN-{info.branch}.zip")


def verify_sha256(data: bytes, expected_sha: str, label: str) -> None:
    actual = hashlib.sha256(data).hexdigest()
    if actual != expected_sha:
        raise SystemExit(f"{label} checksum mismatch: expected {expected_sha}, got {actual}")


def resolve_base_jar(branch: str, *, fetch: bool, explicit_path: Path | None = None) -> Path:
    pinned = PINNED_BASE_JARS.get(branch)
    expected_env_sha = os.environ.get("BASE_JAR_SHA256", "").strip()

    supplied = explicit_path or (Path(os.environ["BASE_JAR"]) if "BASE_JAR" in os.environ else None)
    if supplied is not None:
        path = supplied.expanduser().resolve()
        if not path.is_file():
            raise SystemExit(f"BASE_JAR not found: {path}")
        data = path.read_bytes()
        if expected_env_sha:
            verify_sha256(data, expected_env_sha, str(path))
        elif pinned is not None and path.name.endswith(f"localization-zh-{branch}.jar"):
            verify_sha256(data, pinned[1], str(path))
        else:
            print(f"Using custom base JAR {path} (sha256={hashlib.sha256(data).hexdigest()[:12]})")
        return path

    branch_local = Path(f"dependencies/localization-zh-{branch}.jar")
    fallback_local = Path(f"dependencies/localization-zh-{DEFAULT_BRANCH}.jar")
    if branch_local.is_file():
        data = branch_local.read_bytes()
        if pinned is not None:
            verify_sha256(data, pinned[1], str(branch_local))
        return branch_local

    if branch != DEFAULT_BRANCH and fallback_local.is_file():
        print(f"No {branch_local.name} found; reusing {fallback_local} for branch {branch}")
        return fallback_local

    if not fetch:
        raise SystemExit(
            f"Missing {branch_local}. Enter `nix develop`, pass --base-jar / BASE_JAR, "
            "or run `python3 build.py --fetch`."
        )

    download_branch = branch if pinned is not None else DEFAULT_BRANCH
    url, expected_sha = PINNED_BASE_JARS[download_branch]
    dest = Path(f"dependencies/localization-zh-{download_branch}.jar")
    if branch != download_branch:
        print(
            f"No pinned base JAR for branch {branch}; fetching pinned {download_branch} base JAR."
        )
    with urllib.request.urlopen(url, timeout=90) as response:
        data = cast(bytes, response.read())
    verify_sha256(data, expected_sha, dest.name)
    dest.parent.mkdir(exist_ok=True)
    dest.write_bytes(data)
    return dest


def signature(text: str) -> set[str]:
    return set(re.findall(r"\{(\d+)\b", text))


def compatible(original: str, translated: str) -> bool:
    return (
        bool(translated)
        and signature(original) == signature(translated)
        and "\ufffd" not in translated
    )


def escape(value: str, *, key: bool = False) -> str:
    chars: list[str] = []
    for index, ch in enumerate(value):
        if ch == "\\" or (key and ch in " =:#!") or (index == 0 and ch == " "):
            chars.append("\\" + ch)
        else:
            chars.append(PROPERTIES_CONTROLS.get(ch, ch))
    return "".join(chars)


def merge_bundles(*, strict: bool) -> tuple[BundleMap, dict[str, str]]:
    payload = cast(list[object], json.loads(Path("build/source.json").read_text("utf-8")))
    en = cast(BundleMap, payload[0])
    zh = cast(BundleMap, payload[1])
    paths = cast(dict[str, str], payload[2])
    custom = cast(BundleMap, json.loads(Path("translations/overrides.json").read_text("utf-8")))

    unknown = sorted(custom.keys() - en.keys())
    if unknown:
        if strict:
            raise ValueError(f"Unknown resource bundle(s): {unknown}")
        print(f"Skipping {len(unknown)} override bundle(s) absent in target Studio: {unknown}")

    result: BundleMap = {}
    for name, source in en.items():
        if re.search(r"_(?:zh_CN|ja|ko)\.properties$", name):
            continue
        values = {
            k: v
            for k, v in zh.get(name, {}).items()
            if (k in source and compatible(source[k], v))
            or (k not in source and k.startswith(EXTRA_KEY_PREFIXES))
        }
        for key, val in custom.get(name, {}).items():
            if key in source and not compatible(source[key], val):
                raise ValueError(f"Placeholder mismatch in {name} / {key}")
            values[key] = val
        if "FeedbackMessagesBundle" in name:
            for key in EXCLUDED_FEEDBACK_KEYS:
                values.pop(key, None)
        if values:
            result[name] = values
    return result, paths


def render_plugin_xml(
    template_xml: str,
    studio_ver: StudioVersion,
    *,
    since_build: str | None,
    until_build: str | None,
) -> bytes:
    effective_since = since_build if since_build is not None else studio_ver.branch
    effective_until = until_build if until_build is not None else f"{studio_ver.branch}.*"

    if effective_until:
        idea_tag = (
            f'<idea-version since-build="{effective_since}" until-build="{effective_until}"/>'
        )
    else:
        idea_tag = f'<idea-version since-build="{effective_since}"/>'

    rendered = re.sub(r"<idea-version\b[^>]*/>", idea_tag, template_xml, count=1)
    if studio_ver.branch != DEFAULT_BRANCH:
        rendered = re.sub(
            r"(<version>)\d{3}(\.[^<]+</version>)",
            rf"\g<1>{studio_ver.branch}\g<2>",
            rendered,
            count=1,
        )
    return rendered.encode("utf-8")


def build_firebase_tutorial_xml(studio: Path) -> bytes | None:
    firebase_jar = studio / "plugins/firebase/lib/firebase.jar"
    if not firebase_jar.is_file():
        return None
    with ZipFile(firebase_jar) as zf:
        if "firebase_tutorial_bundle.xml" not in zf.namelist():
            return None
        raw = zf.read("firebase_tutorial_bundle.xml")

    mapping = cast(
        dict[str, dict[str, str]],
        json.loads(Path("translations/firebase_assistant.json").read_text("utf-8")),
    )
    welcome_map = mapping.get("welcome", {})
    desc_map = mapping.get("descriptions", {})
    tut_label_map = mapping.get("tutorial_labels", {})
    remote_link_map = mapping.get("remote_link_labels", {})
    step_label_map = mapping.get("step_labels", {})
    action_label_map = mapping.get("action_labels", {})
    action_msg_map = mapping.get("action_success_messages", {})
    section_map = mapping.get("sections", {})

    def normalize(text: str | None) -> str:
        return re.sub(r"\s+", " ", (text or "").strip())

    root = ET.fromstring(raw)
    for el in root.findall("welcome"):
        translated = welcome_map.get(normalize(el.text))
        if translated is not None:
            el.text = translated
    for el in root.iter("description"):
        translated = desc_map.get(normalize(el.text))
        if translated is not None:
            el.text = translated
    for el in root.iter("tutorial"):
        label = el.attrib.get("label")
        if label and label in tut_label_map:
            el.attrib["label"] = tut_label_map[label]
        link_label = el.attrib.get("remoteLinkLabel")
        if link_label and link_label in remote_link_map:
            el.attrib["remoteLinkLabel"] = remote_link_map[link_label]
    for el in root.iter("step"):
        label = el.attrib.get("label")
        if label and label in step_label_map:
            el.attrib["label"] = step_label_map[label]
    for el in root.iter("action"):
        label = el.attrib.get("label")
        if label and label in action_label_map:
            el.attrib["label"] = action_label_map[label]
        msg = el.attrib.get("successMessage")
        if msg and msg in action_msg_map:
            el.attrib["successMessage"] = action_msg_map[msg]
    for el in root.iter("section"):
        translated = section_map.get(normalize(el.text))
        if translated is not None:
            el.text = translated

    return cast(bytes, ET.tostring(root, encoding="utf-8", xml_declaration=True))


def build_whats_new_zip(studio: Path) -> bytes | None:
    content_jar = studio / "plugins/android/lib/whats-new-content.jar"
    if not content_jar.is_file():
        return None
    with ZipFile(content_jar) as zf:
        if "whats-new.zip" not in zf.namelist():
            return None
        original_zip = zf.read("whats-new.zip")

    translated_dir = Path("translations/whats_new")
    overrides = (
        {f"md/{path.name}": path.read_bytes() for path in sorted(translated_dir.glob("*.md"))}
        if translated_dir.is_dir()
        else {}
    )
    merged: dict[str, bytes] = {}
    with ZipFile(io.BytesIO(original_zip)) as inner:
        for info in inner.infolist():
            if info.is_dir():
                continue
            merged[info.filename] = overrides.get(info.filename, inner.read(info.filename))
    return pack_archive(merged)


def pack_archive(entries: dict[str, bytes]) -> bytes:
    target = io.BytesIO()
    with ZipFile(target, "w") as jar:
        for name, data in sorted(entries.items()):
            jar.writestr(ZipInfo(name), data, compress_type=ZIP_DEFLATED, compresslevel=9)
    return target.getvalue()


def compile_java(studio: Path, classes: Path) -> list[Path]:
    compiled_pkg = classes / "local"
    if compiled_pkg.exists():
        shutil.rmtree(compiled_pkg)
    classes.mkdir(parents=True, exist_ok=True)
    sources = sorted(Path("src/main/java").rglob("*.java"))
    subprocess.run(
        [
            "javac",
            "-encoding",
            "UTF-8",
            "-proc:none",
            "-classpath",
            str(studio / "lib/*"),
            "-d",
            str(classes),
            *(str(src) for src in sources),
            "tools/Resources.java",
        ],
        check=True,
    )
    return sources


def build(argv: list[str] | None = None) -> Path:
    os.chdir(ROOT)
    args = parse_args(argv)
    studio = studio_home()
    studio_ver = detect_studio_version(studio)
    strict = args.strict or studio_ver.branch == DEFAULT_BRANCH
    base = resolve_base_jar(studio_ver.branch, fetch=args.fetch, explicit_path=args.base_jar)

    classes = Path("build/classes")
    sources = compile_java(studio, classes)

    java_cmd = [
        "java",
        "-cp",
        f"{classes}{os.pathsep}{studio / 'lib/intellij.libraries.gson.jar'}",
        "Resources",
    ]
    extract_cmd = [*java_cmd, str(studio), str(base), "build/source.json"]
    if strict:
        extract_cmd.append("--strict")
    subprocess.run(extract_cmd, check=True)

    bundles, paths = merge_bundles(strict=strict)

    entries: dict[str, bytes] = {
        path.relative_to(classes).as_posix(): path.read_bytes()
        for path in (classes / "local/studio/zh").rglob("*.class")
    }
    entries.update({f"META-INF/{src.name}": src.read_bytes() for src in sources})
    plugin_xml_template = Path("src/main/resources/META-INF/plugin.xml").read_text("utf-8")
    entries["META-INF/plugin.xml"] = render_plugin_xml(
        plugin_xml_template,
        studio_ver,
        since_build=args.since_build,
        until_build=args.until_build,
    )
    entries["META-INF/LICENSE-Apache-2.0.txt"] = Path("LICENSE").read_bytes()
    entries["META-INF/NOTICE.txt"] = Path("NOTICE.txt").read_bytes()
    entries["studio-wizard.tsv"] = Path("translations/wizard.tsv").read_bytes()
    entries["studio-api-distribution.tsv"] = Path("translations/api-distribution.tsv").read_bytes()

    helper = "local/studio/zh/TemplateText.class"
    side: dict[str, bytes] = {helper: entries[helper]}
    for xml_name in SIDE_XML_FILES:
        side[xml_name] = (Path("translations") / xml_name).read_bytes()
    firebase_xml = build_firebase_tutorial_xml(studio)
    if firebase_xml is not None:
        side["firebase_tutorial_bundle_zh.xml"] = firebase_xml
    whats_new_zip = build_whats_new_zip(studio)
    if whats_new_zip is not None:
        side["whats-new-zh.zip"] = whats_new_zip

    for name, values in bundles.items():
        header = f"# Adapted for Android Studio AI-{studio_ver.branch}. See META-INF/NOTICE.txt\n"
        lines = (f"{escape(k, key=True)}={escape(v)}\n" for k, v in sorted(values.items()))
        encoded = (header + "".join(lines)).encode("utf-8")
        entries[name] = encoded
        if paths.get(name, "").startswith(SIDE_BUNDLE_PREFIXES):
            for lang in ("en", "zh"):
                side[name.replace(".properties", f"_{lang}.properties")] = encoded

    consents = {
        "localization/zh/CN/consents-Google.json": Path(
            "translations/consents-Google.json"
        ).read_bytes()
    }
    files = {
        f"{PLUGIN}/lib/studio-zh-cn.jar": pack_archive(entries),
        f"{PLUGIN}/android-ui.jar": pack_archive(side),
        f"{PLUGIN}/consents-zh.jar": pack_archive(consents),
    }

    verify_jar = Path("build/studio-zh-cn.jar")
    verify_jar.write_bytes(files[f"{PLUGIN}/lib/studio-zh-cn.jar"])
    Path("build/expected.json").write_text(json.dumps(bundles, ensure_ascii=False), "utf-8")
    subprocess.run([*java_cmd, "verify", "build/expected.json", str(verify_jar)], check=True)

    output = args.output if args.output is not None else default_output_for(studio)
    output.parent.mkdir(parents=True, exist_ok=True)
    output.write_bytes(pack_archive(files))
    print(
        f"{output} {hashlib.sha256(output.read_bytes()).hexdigest()} "
        f"(AI-{studio_ver.branch}, Studio {studio_ver.version})"
    )
    return output


if __name__ == "__main__":
    build()
