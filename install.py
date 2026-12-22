#!/usr/bin/env python3
"""Stop running Android Studio instances, remove old plugin installs, and install the built zip."""

from __future__ import annotations

import argparse
import contextlib
from dataclasses import dataclass
import os
from pathlib import Path
import platform
import re
import shutil
import signal
import subprocess
import time
from typing import cast
from zipfile import ZipFile

ROOT = Path(__file__).resolve().parent
PLUGIN = "studio-zh-cn"
DIST_DIR = ROOT / "dist"


@dataclass(frozen=True)
class PluginMetadata:
    version: str
    since_build: str | None
    until_build: str | None


@dataclass(frozen=True)
class InstallArgs:
    plugin_zip: Path | None
    plugins_dir: Path | None
    target: str | None
    install_all: bool
    list_only: bool
    build: bool
    no_kill: bool


def parse_args(argv: list[str] | None = None) -> InstallArgs:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument(
        "--zip",
        type=Path,
        default=None,
        help="built plugin zip archive (defaults to newest dist/AndroidStudio-zh-CN-*.zip)",
    )
    parser.add_argument(
        "--plugins-dir",
        type=Path,
        default=None,
        help="explicit Android Studio plugins directory",
    )
    parser.add_argument(
        "--target",
        type=str,
        default=None,
        help="filter detected Studio directories by name substring (e.g. 2026.2, Preview)",
    )
    parser.add_argument(
        "--all",
        dest="install_all",
        action="store_true",
        help="install into all detected Android Studio plugin directories",
    )
    parser.add_argument(
        "--list",
        dest="list_only",
        action="store_true",
        help="list detected Android Studio plugin directories and exit",
    )
    parser.add_argument(
        "--build",
        action="store_true",
        help="rebuild the plugin via build.py before installing",
    )
    parser.add_argument(
        "--no-kill",
        action="store_true",
        help="do not stop running Android Studio instances",
    )
    ns = parser.parse_args(argv)
    return InstallArgs(
        plugin_zip=cast(Path | None, ns.zip),
        plugins_dir=cast(Path | None, ns.plugins_dir),
        target=cast(str | None, ns.target),
        install_all=bool(ns.install_all),
        list_only=bool(ns.list_only),
        build=bool(ns.build),
        no_kill=bool(ns.no_kill),
    )


def google_data_root() -> Path:
    if platform.system() == "Darwin":
        return Path.home() / "Library/Application Support/Google"
    data_home = Path(os.environ.get("XDG_DATA_HOME", str(Path.home() / ".local/share")))
    return data_home / "Google"


def _version_sort_key(path: Path) -> tuple[tuple[int, ...], int, str]:
    nums = tuple(int(part) for part in re.findall(r"\d+", path.name))
    is_stable = 0 if "Preview" in path.name else 1
    return (nums, is_stable, path.name)


def discover_plugins_dirs() -> list[Path]:
    base = google_data_root()
    if not base.is_dir():
        return []
    dirs = [
        entry
        for entry in base.iterdir()
        if entry.is_dir() and re.match(r"^AndroidStudio(?:Preview)?\d{4}\.", entry.name)
    ]
    return sorted(dirs, key=_version_sort_key, reverse=True)


def parse_plugin_xml(xml: str) -> PluginMetadata:
    ver_m = re.search(r"<version>([^<]+)</version>", xml)
    since_m = re.search(r'since-build="([^"]+)"', xml)
    until_m = re.search(r'until-build="([^"]+)"', xml)
    return PluginMetadata(
        version=ver_m.group(1) if ver_m else "unknown",
        since_build=since_m.group(1) if since_m else None,
        until_build=until_m.group(1) if until_m else None,
    )


def read_zip_metadata(plugin_zip: Path) -> PluginMetadata:
    with ZipFile(plugin_zip) as outer:
        jar_bytes = outer.read(f"{PLUGIN}/lib/studio-zh-cn.jar")
    from io import BytesIO

    with ZipFile(BytesIO(jar_bytes)) as inner:
        xml = inner.read("META-INF/plugin.xml").decode("utf-8", "ignore")
    return parse_plugin_xml(xml)


def read_installed_version(plugins_dir: Path) -> str | None:
    jar_path = plugins_dir / PLUGIN / "lib/studio-zh-cn.jar"
    if not jar_path.is_file():
        return None
    with ZipFile(jar_path) as zf:
        xml = zf.read("META-INF/plugin.xml").decode("utf-8", "ignore")
    return parse_plugin_xml(xml).version


def find_default_zip() -> Path:
    candidates = sorted(
        DIST_DIR.glob("AndroidStudio-zh-CN-*.zip"),
        key=lambda p: p.stat().st_mtime,
        reverse=True,
    )
    if candidates:
        return candidates[0]
    return DIST_DIR / "AndroidStudio-zh-CN-262.zip"


def select_target_dirs(args: InstallArgs) -> list[Path]:
    if args.plugins_dir is not None:
        return [args.plugins_dir.expanduser().resolve()]

    detected = discover_plugins_dirs()
    if args.target is not None:
        needle = args.target.lower()
        matched = [d for d in detected if needle in d.name.lower()]
        if not matched:
            available = ", ".join(d.name for d in detected) or "(none)"
            raise SystemExit(
                f"No Android Studio directory matching {args.target!r}. Detected: {available}"
            )
        return matched if args.install_all else [matched[0]]

    if not detected:
        return [google_data_root() / "AndroidStudio2026.2.2"]
    return detected if args.install_all else [detected[0]]


def find_studio_pids() -> list[int]:
    me = os.getpid()
    pids: list[int] = []
    proc_dir = Path("/proc")
    if platform.system() == "Linux" and proc_dir.is_dir():
        for entry in proc_dir.iterdir():
            if not entry.name.isdigit():
                continue
            pid = int(entry.name)
            if pid == me:
                continue
            try:
                raw_cmd = (entry / "cmdline").read_bytes()
            except OSError:
                continue
            cmd = raw_cmd.replace(b"\x00", b" ").decode("utf-8", "ignore")
            if re.search(r"android-studio[^ ]*/bin/studio\b", cmd) and "bwrap " not in cmd:
                pids.append(pid)
        return pids

    proc = subprocess.run(
        ["ps", "-axo", "pid=,command="],
        capture_output=True,
        text=True,
        check=False,
    )
    for line in proc.stdout.splitlines():
        parts = line.strip().split(None, 1)
        if len(parts) != 2 or not parts[0].isdigit():
            continue
        pid, cmd = int(parts[0]), parts[1]
        if pid != me and re.search(r"Android Studio[^/]*/Contents/MacOS/studio\b", cmd):
            pids.append(pid)
    return pids


def pid_exists(pid: int) -> bool:
    try:
        os.kill(pid, 0)
    except ProcessLookupError:
        return False
    except PermissionError:
        return True
    else:
        return True


def stop_studio(timeout: float = 8.0) -> None:
    pids = find_studio_pids()
    if not pids:
        print("No running Android Studio process found.")
        return

    print(f"Stopping Android Studio process(es): {pids}")
    for pid in pids:
        with contextlib.suppress(ProcessLookupError):
            os.kill(pid, signal.SIGTERM)

    deadline = time.monotonic() + timeout
    while time.monotonic() < deadline:
        if not [pid for pid in pids if pid_exists(pid)]:
            print("Android Studio exited cleanly.")
            return
        time.sleep(0.25)

    alive = [pid for pid in pids if pid_exists(pid)]
    if alive:
        print(f"Force-killing stubborn process(es): {alive}")
        for pid in alive:
            with contextlib.suppress(ProcessLookupError):
                os.kill(pid, signal.SIGKILL)
        time.sleep(0.3)


def run_build() -> None:
    build_cmd = ["python3", str(ROOT / "build.py")]
    if "STUDIO_HOME" not in os.environ and shutil.which("nix"):
        build_cmd = ["nix", "develop", str(ROOT), "--command", *build_cmd]
    subprocess.run(build_cmd, check=True)


def list_installations() -> None:
    detected = discover_plugins_dirs()
    if not detected:
        print(f"No Android Studio plugin directories found under {google_data_root()}")
        return
    print(f"Detected Android Studio plugin directories under {google_data_root()}:")
    for directory in detected:
        installed = read_installed_version(directory)
        status = f"installed: {installed}" if installed else "not installed"
        print(f"  - {directory.name} ({status}) -> {directory}")


def install_into(plugin_zip: Path, plugins_dir: Path, meta: PluginMetadata) -> None:
    plugins_dir.mkdir(parents=True, exist_ok=True)
    target = plugins_dir / PLUGIN
    if target.exists():
        print(f"Removing old plugin: {target}")
        shutil.rmtree(target)

    with ZipFile(plugin_zip) as zf:
        zf.extractall(plugins_dir)

    compat = f"since={meta.since_build}" + (
        f", until={meta.until_build}" if meta.until_build else ", open-ended"
    )
    print(f"Installed {PLUGIN} {meta.version} ({compat}) -> {target}")


def main(argv: list[str] | None = None) -> None:
    args = parse_args(argv)
    if args.list_only:
        list_installations()
        return

    if args.build:
        run_build()

    plugin_zip = (args.plugin_zip or find_default_zip()).expanduser().resolve()
    if not plugin_zip.is_file():
        raise SystemExit(f"Missing plugin archive: {plugin_zip}. Run `python3 build.py` first.")

    meta = read_zip_metadata(plugin_zip)
    targets = select_target_dirs(args)

    if not args.no_kill:
        stop_studio()

    for plugins_dir in targets:
        install_into(plugin_zip, plugins_dir, meta)


if __name__ == "__main__":
    main()
