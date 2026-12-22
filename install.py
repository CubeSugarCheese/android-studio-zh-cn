#!/usr/bin/env python3
"""Stop running Android Studio instances, remove the old plugin, and install the built zip."""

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
DEFAULT_ZIP = ROOT / "dist/AndroidStudio-zh-CN-262.zip"


@dataclass(frozen=True)
class InstallArgs:
    plugin_zip: Path
    plugins_dir: Path | None
    build: bool
    no_kill: bool


def parse_args(argv: list[str] | None = None) -> InstallArgs:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument(
        "--zip",
        type=Path,
        default=DEFAULT_ZIP,
        help="built plugin zip archive",
    )
    parser.add_argument(
        "--plugins-dir",
        type=Path,
        default=None,
        help="Android Studio plugins directory",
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
        plugin_zip=cast(Path, ns.zip),
        plugins_dir=cast(Path | None, ns.plugins_dir),
        build=bool(ns.build),
        no_kill=bool(ns.no_kill),
    )


def default_plugins_dir() -> Path:
    if platform.system() == "Darwin":
        base = Path.home() / "Library/Application Support/Google"
    else:
        data_home = Path(os.environ.get("XDG_DATA_HOME", str(Path.home() / ".local/share")))
        base = data_home / "Google"
    candidates = sorted(base.glob("AndroidStudio2026.2*"), reverse=True)
    if candidates:
        return candidates[0]
    return base / "AndroidStudio2026.2.2"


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
        if pid != me and "Android Studio.app/Contents/MacOS/studio" in cmd:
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


def read_plugin_version(installed_dir: Path) -> str:
    jar_path = installed_dir / "lib/studio-zh-cn.jar"
    if not jar_path.is_file():
        return "unknown"
    with ZipFile(jar_path) as zf:
        xml = zf.read("META-INF/plugin.xml").decode("utf-8", "ignore")
    match = re.search(r"<version>([^<]+)</version>", xml)
    return match.group(1) if match else "unknown"


def run_build() -> None:
    build_cmd = ["python3", str(ROOT / "build.py")]
    if "STUDIO_HOME" not in os.environ and shutil.which("nix"):
        build_cmd = ["nix", "develop", str(ROOT), "--command", *build_cmd]
    subprocess.run(build_cmd, check=True)


def main(argv: list[str] | None = None) -> None:
    args = parse_args(argv)
    if args.build:
        run_build()

    plugin_zip = args.plugin_zip.resolve()
    if not plugin_zip.is_file():
        raise SystemExit(f"Missing plugin archive: {plugin_zip}. Run `python3 build.py` first.")

    if not args.no_kill:
        stop_studio()

    plugins_dir = (args.plugins_dir or default_plugins_dir()).expanduser().resolve()
    plugins_dir.mkdir(parents=True, exist_ok=True)
    target = plugins_dir / PLUGIN
    if target.exists():
        print(f"Removing old plugin: {target}")
        shutil.rmtree(target)

    with ZipFile(plugin_zip) as zf:
        zf.extractall(plugins_dir)

    version = read_plugin_version(target)
    print(f"Installed {PLUGIN} {version} -> {target}")


if __name__ == "__main__":
    main()
