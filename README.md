# Android Studio 简体中文语言包（AI-262）

适用于 Android Studio 2026.2.2（`AI-262`）的非官方简体中文语言包与界面适配插件。详见 [NOTICE.txt](NOTICE.txt)。

## 项目结构

```text
.
├── flake.nix          # Nix 构建与开发测试依赖管理
├── flake.lock         # 锁定的 Nix 依赖版本
├── pyproject.toml     # Python 工具链 ruff / mypy / basedpyright 配置
├── build.py           # 离线构建并校验插件压缩包
├── install.py         # 清理旧进程与旧插件并安装最新构建包
├── test.py            # 独立 IDE 配置目录的冒烟与 GUI 测试
├── src/               # 插件 Java 源码（含 local/studio/zh/patch/ 分模块补丁）与 plugin.xml
├── translations/      # 资源包清单、自定义覆写、教程 XML 与同意书 JSON
├── tools/             # 构建辅助工具（Resources.java）
├── tests/probe/       # 测试用探针插件
├── LICENSE
└── NOTICE.txt
```

## 使用 Nix 构建、检查与测试

### 直接构建插件

```bash
nix build
# 产物位于 result/AndroidStudio-zh-CN-262.zip
```

### 进入开发环境

`nix develop` 会自动配置 `jdk25`、`python3`、`ruff`、`mypy`、`basedpyright`、`Xvfb`、`STUDIO_HOME`、`BASE_JAR` 以及 GUI 测试所需的 `STUDIO_LD_LIBRARY_PATH`。

```bash
nix develop

# Python 代码格式化、Lint 与类型检查
ruff format --check build.py test.py install.py
ruff check build.py test.py install.py
mypy build.py test.py install.py
basedpyright build.py test.py install.py

# 构建到 dist/AndroidStudio-zh-CN-262.zip
python3 build.py

# 无头冒烟测试（zh-CN / en）
python3 test.py

# 完整测试（含 Xvfb 上的向导与欢迎页检查，需本地配置 ANDROID_HOME）
python3 test.py --gui

# 清理残留 AS 进程并安装到本机 Android Studio 插件目录（加 --build 自动通过 nix develop 重建）
python3 install.py --build
```

## 非 Nix 环境

设置 `STUDIO_HOME` 指向 Android Studio 2026.2.2 安装目录，并传入 `BASE_JAR` 或使用 `--fetch` 下载基础中文资源包：

```bash
STUDIO_HOME=/path/to/android-studio python3 build.py --fetch
```
