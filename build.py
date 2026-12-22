#!/usr/bin/env python3
"""Build the AI-262 language plugin offline. Only --fetch allows a download."""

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
from zipfile import ZIP_DEFLATED, ZipFile, ZipInfo

ROOT = Path(__file__).resolve().parent
BASE = Path("dependencies/localization-zh-262.jar")
SHA = "a8246f5b029f80fa0324a467b22a24f4115307f2999cf3ebce2d11dfba2f6ac1"
URL = (
    "https://github.com/buffcow/AndroidStudioChineseLanguagePack/releases/download/zh.262/"
    + BASE.name
)
OUTPUT = Path("dist/AndroidStudio-zh-CN-262.zip")
PLUGIN = "studio-zh-cn"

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
class BuildArgs:
    fetch: bool


def parse_args(argv: list[str] | None = None) -> BuildArgs:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument(
        "--fetch",
        action="store_true",
        help="download the pinned base JAR if absent",
    )
    ns = parser.parse_args(argv)
    return BuildArgs(fetch=bool(ns.fetch))


def studio_home() -> Path:
    if "STUDIO_HOME" in os.environ:
        return Path(os.environ["STUDIO_HOME"]).resolve()
    raise SystemExit("Set STUDIO_HOME to Android Studio 2026.2.2 (AI-262), or enter `nix develop`.")


def base_jar(fetch: bool) -> Path:
    if "BASE_JAR" in os.environ:
        path = Path(os.environ["BASE_JAR"]).resolve()
        if not path.is_file():
            raise SystemExit(f"BASE_JAR not found: {path}")
        if hashlib.sha256(path.read_bytes()).hexdigest() != SHA:
            raise SystemExit("Base JAR checksum mismatch")
        return path
    if BASE.exists():
        data = BASE.read_bytes()
    elif fetch:
        with urllib.request.urlopen(URL, timeout=90) as response:
            data = cast(bytes, response.read())
    else:
        raise SystemExit(
            f"Missing {BASE}. Enter `nix develop`, set BASE_JAR, or run python3 build.py --fetch."
        )
    if hashlib.sha256(data).hexdigest() != SHA:
        raise SystemExit("Base JAR checksum mismatch")
    if not BASE.exists():
        BASE.parent.mkdir(exist_ok=True)
        BASE.write_bytes(data)
    return BASE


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


def merge_bundles() -> BundleMap:
    source_pair = cast(list[BundleMap], json.loads(Path("build/source.json").read_text("utf-8")))
    en, zh = source_pair[0], source_pair[1]
    custom = cast(BundleMap, json.loads(Path("translations/overrides.json").read_text("utf-8")))
    unknown = custom.keys() - en.keys()
    if unknown:
        raise ValueError(f"Unknown resource bundle(s): {sorted(unknown)}")

    result: BundleMap = {}
    for name, source in en.items():
        if re.search(r"_(?:zh_CN|ja|ko)\.properties$", name):
            continue
        values = {
            k: v
            for k, v in zh[name].items()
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
    return result


def load_bundle_paths() -> dict[str, str]:
    paths: dict[str, str] = {}
    for line in Path("translations/bundles.tsv").read_text("utf-8").splitlines():
        jar, name = line.split("\t")
        paths[name] = jar
    return paths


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
    base = base_jar(args.fetch)
    classes = Path("build/classes")
    sources = compile_java(studio, classes)

    java_cmd = [
        "java",
        "-cp",
        f"{classes}{os.pathsep}{studio / 'lib/intellij.libraries.gson.jar'}",
        "Resources",
    ]
    subprocess.run([*java_cmd, str(studio), str(base), "build/source.json"], check=True)

    bundles = merge_bundles()
    paths = load_bundle_paths()

    entries: dict[str, bytes] = {
        path.relative_to(classes).as_posix(): path.read_bytes()
        for path in (classes / "local/studio/zh").rglob("*.class")
    }
    entries.update({f"META-INF/{src.name}": src.read_bytes() for src in sources})
    entries["META-INF/plugin.xml"] = Path("src/main/resources/META-INF/plugin.xml").read_bytes()
    entries["META-INF/LICENSE-Apache-2.0.txt"] = Path("LICENSE").read_bytes()
    entries["META-INF/NOTICE.txt"] = Path("NOTICE.txt").read_bytes()
    entries["studio-wizard.tsv"] = Path("translations/wizard.tsv").read_bytes()
    entries["studio-api-distribution.tsv"] = Path("translations/api-distribution.tsv").read_bytes()

    helper = "local/studio/zh/TemplateText.class"
    side: dict[str, bytes] = {helper: entries[helper]}
    for xml_name in SIDE_XML_FILES:
        side[xml_name] = (Path("translations") / xml_name).read_bytes()

    for name, values in bundles.items():
        header = "# Adapted for Android Studio AI-262. See META-INF/NOTICE.txt\n"
        lines = (f"{escape(k, key=True)}={escape(v)}\n" for k, v in sorted(values.items()))
        encoded = (header + "".join(lines)).encode("utf-8")
        entries[name] = encoded
        if paths[name].startswith(SIDE_BUNDLE_PREFIXES):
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

    OUTPUT.parent.mkdir(exist_ok=True)
    OUTPUT.write_bytes(pack_archive(files))
    print(OUTPUT, hashlib.sha256(OUTPUT.read_bytes()).hexdigest())
    return OUTPUT


if __name__ == "__main__":
    build()
