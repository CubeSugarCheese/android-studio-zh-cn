# Android Studio 简体中文语言包（AI-262）

适用于 Android Studio 2026.2.2（`AI-262`）的非官方简体中文语言包与界面适配插件。详见 [NOTICE.txt](NOTICE.txt)。

## 项目结构

```text
.
├── flake.nix          # Nix 构建与开发测试依赖管理
├── flake.lock         # 锁定的 Nix 依赖版本
├── build.py           # 离线构建并校验插件压缩包
├── test.py            # 独立 IDE 配置目录的冒烟与 GUI 测试
├── src/               # 插件 Java 源码与 META-INF/plugin.xml
├── translations/      # 资源包清单、自定义覆写与安装向导译文
├── tools/             # 构建辅助工具（Resources.java）
├── tests/probe/       # 测试用探针插件
├── LICENSE
└── NOTICE.txt
```

## 使用 Nix 构建与测试

### 直接构建插件

```bash
nix build
# 产物位于 result/AndroidStudio-zh-CN-262.zip
```

### 进入开发环境

`nix develop` 会自动配置 `jdk25`、`python3`、`Xvfb`、`STUDIO_HOME`、`BASE_JAR` 以及 GUI 测试所需的 `STUDIO_LD_LIBRARY_PATH`。

```bash
nix develop

# 构建到 dist/AndroidStudio-zh-CN-262.zip
python3 build.py

# 无头冒烟测试（zh-CN / en）
python3 test.py

# 完整测试（含 Xvfb 上的向导与欢迎页检查，需本地配置 ANDROID_HOME）
python3 test.py --gui
```

## 非 Nix 环境

设置 `STUDIO_HOME` 指向 Android Studio 2026.2.2 安装目录，并传入 `BASE_JAR` 或使用 `--fetch` 下载基础中文资源包：

```bash
STUDIO_HOME=/path/to/android-studio python3 build.py --fetch
```
