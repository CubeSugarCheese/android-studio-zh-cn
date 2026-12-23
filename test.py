#!/usr/bin/env python3
"""Smoke-test the plugin in a separate Studio profile, never in the user's IDE."""

from __future__ import annotations

import argparse
from dataclasses import dataclass
import json
import os
from pathlib import Path
import shutil
import subprocess
from typing import Literal, cast
from xml.sax.saxutils import quoteattr
from zipfile import ZipFile

from build import PLUGIN, ROOT, default_output_for, studio_home

Mode = Literal["headless", "templates", "welcome"]
LocaleCode = Literal["zh-CN", "en"]

REQUIRED_ZH_STRINGS = (
    "DEVICE 设备管理器",
    "LOGCAT 清除 Logcat",
    "WHATSNEW 新增功能",
    "SYNCBANNER 正在同步 Gradle 项目…",
    "BACKUPSYNC 备份与同步",
    "AIV2 选择一个智能体以开始使用",
    "STUDIOLABS Studio 实验室",
    "ACTION Android.AdbDevicePairing | 通过 Wi-Fi 配对设备",
    "ACTION AndroidConnectDebuggerAction | 将调试器附加到 Android 进程",
    "ACTION MakeGradleProject | 组装项目",
    "ACTION CleanGradleProject | 清理项目",
    "ACTION RebuildGradleProject | 清理并组装项目及测试",
    "ACTION Android.AnalyzeApk | 分析 APK…",
    "ACTION com.android.build.attribution.ui.OpenBuildAnalyzerAction | 分析构建性能",
    "ACTION SelectBuildVariant | 选择构建变体…",
    "ACTION CompileAllSources | 编译所有源代码",
    "ACTION Android.SyncProject | 使用 Gradle 文件同步项目",
    "ACTION android.deploy.ApplyChanges | 应用更改并重启 Activity",
    "ACTION android.deploy.CodeSwap | 应用代码更改",
    "ACTION GoogleCloudTesting.TestRecorder | 录制 Espresso 测试",
    "ACTION DeveloperServices.UrlAssistant | 应用链接助手",
    "ACTION Android.AddCppToModule | 向模块添加 C++",
    "ACTION OpenFile | 打开…",
    "ACTION HelpTopics | Android Studio 帮助",
    "ACTION CollectZippedLogs | 收集日志和诊断数据",
    "ACTION RestoreDefaultLayout | 恢复默认布局",
    "ACTION ResourceExplorer.open | 资源管理器",
    "ACTION Android Profiler | 性能分析",
    "ACTION android.device.power.button | 电源",
    "ACTION Logcat.ClearLogcat | 清除 Logcat",
    "ACTION Adtui.ZoomInAction | 放大",
    "ACTION sml.KeepAllChanges | 全部保留",
    "ACTION Android.Designer.ForceRefreshPreview | 强制刷新布局",
    "MEMSET 内存设置",
    "DMDELETE 删除",
    "CONSENT 发送使用情况统计信息",
    "URLASSIST 应用链接助手",
    "CONNASSIST true true",
    "MARKETING 消息与通知",
    "FIREBASE 连接到 Firebase",
    "TESTRECORDER Espresso 测试录制器",
    "AGPUPGRADE AGP 升级助手",
    "WHATSNEWDOC true Rabbit 2",
    "TARGETSDK Android SDK 升级助手",
)

REQUIRED_EN_STRINGS = (
    "DEVICE Device Manager",
    "LOGCAT Clear Logcat",
    "WHATSNEW What's New",
    "SYNCBANNER Gradle project sync in progress...",
    "BACKUPSYNC Backup and Sync",
    "STUDIOLABS Studio Labs",
    "ACTION Android.AdbDevicePairing | Pair Devices Using Wi-Fi",
    "ACTION AndroidConnectDebuggerAction | Attach Debugger to Android Process",
    "ACTION MakeGradleProject | Assemble Project",
    "ACTION CleanGradleProject | Clean Project",
    "ACTION Android.AnalyzeApk | Analyze APK...",
    "CONSENT Send usage statistics",
    "URLASSIST App Links Assistant",
    "TESTRECORDER Espresso Test Recorder",
)

REQUIRED_TEMPLATE_STRINGS = (
    "SDK true",
    "NPW JBLabel 空白界面（Compose）",
    "NPW JLabel 包名",
    "NPW JTextField My Application",
    "NPW JTextField com.example.myapplication",
    "此应用可在约",
    "API_DIALOG maxSet=false title=Android 平台 / API 版本分布",
    "最后更新：",
    "SIGNIN_DIALOG shown=true",
)

REQUIRED_STARTUP_LOGS = (
    "Localized Android project chooser",
    "Patched ChooseApiLevelDialog maximum size for Wayland",
    "Localized Android API distribution chart",
    "Localized startup sign-in dialog",
    "Localized editor sync banners and What's New tab",
    "Localized Device Streaming actions",
    "Localized Android menus, toolbars, Device Manager, and Connection Assistant actions",
    "Localized Android Studio settings and onboarding pages",
    "Localized Android Studio dialogs, AVD, and Asset Studio UI",
    "Localized Build Analyzer, Upgrade Assistant, and Project Structure UI",
    "Localized Android tool windows, insights, banners, and notifications",
    "Localized Design Tools actions, editor states, and Navigation Editor",
    "Localized Android NDK actions and native debugger UI",
    "Localized Gemini actions, settings, agent tools, and Compose UI",
    "Localized Device Streaming dialogs, panels, and notifications",
    "Localized Espresso Test Recorder settings and actions",
    "Localized App Links Assistant tutorial bundle",
    "Localized Firebase onboarding and Crashlytics insights UI",
    "Localized Android SDK Upgrade Assistant UI",
)


@dataclass(frozen=True)
class TestArgs:
    gui: bool
    plugin_zip: Path | None


@dataclass(frozen=True)
class TestPaths:
    studio: Path
    profile: Path
    results: Path
    options: Path


def parse_args(argv: list[str] | None = None) -> TestArgs:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument(
        "--gui",
        action="store_true",
        help="also exercise the wizards and welcome screen on Xvfb",
    )
    parser.add_argument(
        "--zip",
        type=Path,
        default=None,
        help="built plugin zip archive (defaults to dist/AndroidStudio-zh-CN-<branch>.zip)",
    )
    ns = parser.parse_args(argv)
    zip_arg = cast(Path | None, ns.zip)
    return TestArgs(gui=bool(ns.gui), plugin_zip=zip_arg.resolve() if zip_arg else None)


def prepare(paths: TestPaths, plugin_zip: Path) -> None:
    if not plugin_zip.is_file():
        raise SystemExit(
            f"Missing plugin archive {plugin_zip}. Run python3 build.py or nix build first."
        )
    for directory in (
        paths.options,
        paths.results,
        paths.profile / "home",
        paths.profile / "system",
        paths.profile / "log",
        paths.profile / "plugins",
    ):
        directory.mkdir(parents=True, exist_ok=True)

    installed = paths.profile / "plugins" / PLUGIN
    if installed.exists():
        shutil.rmtree(installed)
    with ZipFile(plugin_zip) as archive:
        archive.extractall(paths.profile / "plugins")

    dest = paths.profile / "plugins/probe/lib/probe.jar"
    dest.parent.mkdir(parents=True, exist_ok=True)
    classes = ROOT / "build/test-classes"
    classes.mkdir(exist_ok=True)
    cp = os.pathsep.join(str(paths.studio / p) for p in ("lib/*", "plugins/android/lib/*"))
    probe_sources = sorted(Path("tests/probe").glob("*.java"))
    subprocess.run(
        [
            "javac",
            "-proc:none",
            "-encoding",
            "UTF-8",
            "-classpath",
            cp,
            "-d",
            str(classes),
            *(str(src) for src in probe_sources),
        ],
        check=True,
    )
    subprocess.run(
        ["jar", "cf", str(dest), "-C", str(classes), ".", "-C", "tests/probe", "META-INF"],
        check=True,
    )


def verify_startup_logs(profile: Path) -> None:
    idea_log = (profile / "log/idea.log").read_text("utf-8")
    last = idea_log.rsplit("Loaded custom plugins:", 1)[-1]
    for marker in REQUIRED_STARTUP_LOGS:
        if marker not in last:
            raise RuntimeError(f"Missing startup log marker: {marker!r}. Check the Studio version.")
    warn_lines = [line for line in last.splitlines() if "WARN - #local.studio.zh." in line]
    if warn_lines:
        raise RuntimeError("Unexpected plugin warnings in idea.log:\n" + "\n".join(warn_lines))


def launch(
    paths: TestPaths,
    env: dict[str, str],
    mode: Mode,
    plugin_zip: Path,
    lang: LocaleCode = "zh-CN",
) -> None:
    ui = mode != "headless"
    (paths.profile / "config/early-access-registry.txt").write_text(
        f"i18n.locale\n{lang}\n",
        "utf-8",
    )
    (paths.options / "ide.general.xml").write_text(
        '<application><component name="LocalizationStateService">'
        f'<option name="selectedLocale" value="{lang}"/></component></application>',
        "utf-8",
    )

    product_info = cast(
        dict[str, object],
        json.loads((paths.studio / "product-info.json").read_text("utf-8")),
    )
    launch_info = cast(list[dict[str, object]], product_info["launch"])[0]
    additional_args = cast(list[str], launch_info["additionalJvmArguments"])
    boot_jars = cast(list[str], launch_info["bootClassPathJarNames"])
    main_class = cast(str, launch_info["mainClass"])

    cmd: list[str] = [
        str(paths.studio / "jbr/bin/java"),
        f"@{paths.studio / 'bin/studio64.vmoptions'}",
        *(opt.replace("$IDE_HOME", str(paths.studio)) for opt in additional_args),
    ]
    props: dict[str, str] = {
        "idea.home.path": str(paths.studio),
        "user.home": str(paths.profile / "home"),
        "java.awt.headless": str(not ui).lower(),
        "idea.auto.reload.plugins": "false",
        "idea.initially.ask.config": "false",
        "splash": "false",
        "idea.trust.all.projects": "false",
        "idea.no.platform.update": "true",
        "idea.is.internal": "false",
        "http.proxyHost": "127.0.0.1",
        "http.proxyPort": "1",
        "https.proxyHost": "127.0.0.1",
        "https.proxyPort": "1",
        "probe.zip": str(plugin_zip.resolve()),
        "probe.dir": str(paths.results),
        "probe.ui": str(ui).lower(),
    }
    if ui:
        props["sun.java2d.uiScale"] = "1" if mode == "templates" else "2"
        props["skiko.renderApi"] = "SOFTWARE"
        props["probe.templates"] = str(mode == "templates").lower()
    for name in ("config", "system", "log", "plugins"):
        props[f"idea.{name}.path"] = str(paths.profile / name)

    cmd.extend(f"-D{k}={v}" for k, v in props.items())
    boot_cp = os.pathsep.join(str(paths.studio / "lib" / jar) for jar in boot_jars)
    cmd.extend(["-cp", boot_cp, main_class, "checkZh"])

    log = paths.results / f"{mode}-{lang}.log"
    with log.open("w", encoding="utf-8") as out:
        proc = subprocess.run(
            cmd,
            cwd=paths.studio / "bin",
            env=env,
            timeout=85,
            stdout=out,
            stderr=subprocess.STDOUT,
            check=False,
        )

    text = log.read_text("utf-8")
    required = ["ZIP local.androidstudio.lang.zhCN", "PROBE DONE"]
    required.extend(REQUIRED_ZH_STRINGS if lang == "zh-CN" else REQUIRED_EN_STRINGS)

    if mode == "templates":
        required.extend(REQUIRED_TEMPLATE_STRINGS)
        if text.count("DIALOG ") < 8:
            raise RuntimeError(f"Incomplete wizard navigation. See {log}")
        verify_startup_logs(paths.profile)

    if mode == "welcome":
        required.extend(
            (
                "HOMETEXT CreateNewProject 新建项目",
                "HOMETEXT OpenProject 打开",
                "SCREEN customize",
                "SCREEN plugins",
                "SCREEN learn",
                "defaultsUnchanged=true",
            )
        )
        if "OVERFLOW" in text.partition("SCREEN customize")[2]:
            raise RuntimeError(f"Welcome layout overflow. See {log}")

    missing = [item for item in required if item not in text]
    if proc.returncode or missing:
        raise RuntimeError(f"Failed {mode}/{lang}, missing {missing}. See {log}")
    print("PASS", mode, lang, flush=True)


def run_gui_suite(paths: TestPaths, env: dict[str, str], plugin_zip: Path) -> None:
    sdk = Path(os.environ.get("ANDROID_HOME", str(Path.home() / "Android/Sdk"))).expanduser()
    sdk = sdk.resolve()
    if not (sdk / "platforms").is_dir():
        raise SystemExit("Set ANDROID_HOME to the SDK directory.")

    (paths.options / "android.sdk.path.xml").write_text(
        '<application><component name="AndroidSdkPathStore">'
        f'<option name="androidSdkAbsolutePath" value={quoteattr(str(sdk))}/>'
        "</component></application>",
        "utf-8",
    )
    (paths.options / "other.xml").write_text(
        '<application><component name="NotRoamableUiSettings">'
        '<option name="fontSize" value="14.0"/><option name="overrideLafFonts" value="true"/>'
        '<option name="fontFace" value="Microsoft YaHei UI"/></component></application>',
        "utf-8",
    )

    xvfb = shutil.which("Xvfb")
    if not xvfb:
        raise SystemExit("Install Xvfb (or enter `nix develop`) to run --gui.")

    server = subprocess.Popen(
        [xvfb, "-displayfd", "1", "-screen", "0", "2880x1800x24", "-nolisten", "tcp", "-noreset"],
        stdout=subprocess.PIPE,
        stderr=subprocess.DEVNULL,
    )
    try:
        assert server.stdout is not None
        display = server.stdout.readline().decode("utf-8").strip()
        if not display.isdigit():
            raise RuntimeError("Cannot start Xvfb")
        gui_env = dict(env)
        gui_env["DISPLAY"] = f":{display}"
        gui_env.pop("WAYLAND_DISPLAY", None)
        launch(paths, gui_env, "templates", plugin_zip)
        launch(paths, gui_env, "welcome", plugin_zip)
    finally:
        server.terminate()
        server.wait()


def main(argv: list[str] | None = None) -> None:
    os.chdir(ROOT)
    args = parse_args(argv)
    studio = studio_home()
    plugin_zip = args.plugin_zip or default_output_for(studio).resolve()
    profile = (ROOT / "build/ide").resolve()
    paths = TestPaths(
        studio=studio,
        profile=profile,
        results=ROOT / "build/results",
        options=profile / "config/options",
    )
    prepare(paths, plugin_zip)

    environment = dict(os.environ)
    studio_ld_path = environment.get("STUDIO_LD_LIBRARY_PATH")
    if studio_ld_path:
        existing = environment.get("LD_LIBRARY_PATH", "")
        environment["LD_LIBRARY_PATH"] = (
            f"{studio_ld_path}{os.pathsep}{existing}" if existing else studio_ld_path
        )

    locales: tuple[LocaleCode, ...] = ("zh-CN", "en")
    for locale in locales:
        launch(paths, environment, "headless", plugin_zip, locale)
    if args.gui:
        run_gui_suite(paths, environment, plugin_zip)


if __name__ == "__main__":
    main()
