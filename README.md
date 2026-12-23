# Android Studio 简体中文语言包（AI-262）

适用于 Android Studio 2026.2.2（`AI-262`）的非官方简体中文语言包与界面适配插件。详见 [NOTICE.txt](NOTICE.txt) 与 [翻译指南](TRANSLATION_GUIDE.md)。

## 项目结构

```text
.
├── .github/workflows/ # GitHub Actions CI 自动构建与 Release 发布工作流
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
├── TRANSLATION_GUIDE.md # UI 文本类型总结与本地化翻译指南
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

# 查看本机检测到的所有 Android Studio 版本目录
python3 install.py --list

# 安装到指定版本或全部已安装的 Android Studio（含 Canary / Preview）
python3 install.py --target 2026.2
python3 install.py --all
```

## 多版本 Android Studio 适配（2026.2.x 及 263+ 新版本）

- **自动识别版本构建**：`build.py` 会从 `STUDIO_HOME/product-info.json`（或 `build.txt`）自动识别分支号（如 `262`、`263`），动态生成对应 `plugin.xml` 的 `since-build` / `until-build` 与 `dist/AndroidStudio-zh-CN-<branch>.zip`。
- **自定义兼容范围与基础包**：
  ```bash
  # 生成开放上限版本包（兼容 262 及后续新版本）
  python3 build.py --since-build 262 --until-build ""

  # 针对其他版本指定对应基础中文包构建（非 262 分支会自动跨 JAR 定位/跳过变动 bundle）
  STUDIO_HOME=/path/to/android-studio-263 python3 build.py --base-jar /path/to/localization-zh-263.jar
  ```
- **运行时跨版本容错**：字节码补丁采用“SHA-256 精确匹配优先 + 精确字面量上界降级”两级校验；在同系列小版本或后续新版本中，即使类字节码有无关改动，仍能安全命中并汉化保留的英文文案（结构化槽位补丁 `ProjectView` 保持严格 SHA 保护以防栈帧异常）。

## GitHub Actions CI 与自动 Release

- **CI（`.github/workflows/ci.yml`）**：在推送到 `main` 或发起 PR 时自动运行 `ruff format --check`、`ruff check`、`mypy`、`basedpyright`，并通过 Nix 构建 `AndroidStudio-zh-CN-262.zip` 与开放上限包 `AndroidStudio-zh-CN-262-plus.zip`，执行 `zh-CN` / `en` 双语言无头冒烟测试并上传产物与 `SHA256SUMS.txt`。
- **Release（`.github/workflows/release.yml`）**：推送与 `src/main/resources/META-INF/plugin.xml` 版本一致的标签即可自动校验、测试并发布 GitHub Release（带 `-` 后缀的标签如 `v262.10.0-rc1` 会自动标记为 Pre-release）：
  ```bash
  git tag v262.10.0
  git push origin v262.10.0
  ```

## 非 Nix 环境

### 1. 必需依赖

- **Android Studio 2026.2.2（`AI-262`）**
- **JDK 25**（需提供 `javac`、`java`、`jar`）
- **Python 3.12+**（`build.py`、`test.py`、`install.py` 仅依赖标准库，无需额外第三方包）
- **GUI 测试可选依赖（仅 Linux 运行 `test.py --gui` 时需要）**：`Xvfb`、基础 X11/OpenGL/字体库，以及已安装至少一个平台（`platforms/`）的 Android SDK（`ANDROID_HOME`）
- **Python 开发检查工具（可选）**：`ruff`、`mypy`、`basedpyright`

### 2. 各平台安装依赖

#### Ubuntu / Debian

```bash
# 基础构建与无头测试依赖（JDK 25 可通过 Adoptium/Temurin、SDKMAN 或发行版源安装）
sudo apt update
sudo apt install -y python3

# 如需运行 GUI 测试（test.py --gui）
sudo apt install -y xvfb libasound2t64 libfontconfig1 libfreetype6 libgl1 \
  libx11-6 libxcomposite1 libxcursor1 libxdamage1 libxext6 libxfixes3 \
  libxi6 libxinerama1 libxkbcommon0 libxrandr2 libxrender1 libxss1 libxtst6
```

#### Arch Linux

```bash
# 基础构建与无头测试依赖
sudo pacman -S --needed jdk25-openjdk python

# 如需运行 GUI 测试（test.py --gui）
sudo pacman -S --needed xorg-server-xvfb alsa-lib fontconfig freetype2 libglvnd \
  libx11 libxcomposite libxcursor libxext libxfixes libxi libxinerama \
  libxkbcommon libxrandr libxrender libxscrnsaver libxtst
```

#### Fedora

```bash
# 基础构建与无头测试依赖（JDK 25 如源中未提供可通过 Adoptium/SDKMAN 安装）
sudo dnf install -y python3

# 如需运行 GUI 测试（test.py --gui）
sudo dnf install -y xorg-x11-server-Xvfb alsa-lib fontconfig freetype mesa-libGL \
  libX11 libXcomposite libXcursor libXext libXfixes libXi libXinerama \
  libxkbcommon libXrandr libXrender libXScrnSaver libXtst
```

#### macOS（Homebrew）

```bash
brew install openjdk@25 python@3.12
# 将 openjdk@25 加入 PATH（按 Homebrew 提示配置）
export PATH="$(brew --prefix openjdk@25)/bin:$PATH"
```

#### Python Lint / 格式化 / 类型检查工具（可选）

可使用 `uv`、`pipx` 或虚拟环境安装：

```bash
# 方式一：uv
uv tool install ruff
uv tool install mypy
uv tool install basedpyright

# 方式二：venv + pip
python3 -m venv .venv
source .venv/bin/activate
pip install ruff mypy basedpyright
```

### 3. 设置环境变量并构建 / 测试 / 安装

将 `STUDIO_HOME` 指向 Android Studio 2026.2.2 安装目录，并传入 `BASE_JAR` 或使用 `--fetch` 自动下载并校验基础中文资源包（`localization-zh-262.jar`）：

```bash
# Linux 示例
export STUDIO_HOME=/opt/android-studio

# macOS 示例
# export STUDIO_HOME="/Applications/Android Studio.app/Contents"

# 首次构建（自动下载并校验基础包到 dependencies/localization-zh-262.jar）
python3 build.py --fetch

# 后续离线构建
python3 build.py

# 无头冒烟测试
python3 test.py

# 完整 GUI 测试（Linux 需先安装 Xvfb，且配置 ANDROID_HOME）
ANDROID_HOME="$HOME/Android/Sdk" python3 test.py --gui

# 安装到本机 Android Studio 插件目录
python3 install.py
```

运行 Python 代码检查：

```bash
ruff format --check build.py test.py install.py
ruff check build.py test.py install.py
mypy build.py test.py install.py
basedpyright build.py test.py install.py
```
