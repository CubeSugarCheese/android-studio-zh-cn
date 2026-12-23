# Android Studio 简体中文翻译与本地化指南

本文总结了 Android Studio（基于 IntelliJ 平台 + Google Android/Firebase/Gemini 等插件）中所有常见 UI 文本的来源类型、定位方法、汉化实现方式、术语规范与高频避坑指南，供日常查漏补缺及跨版本维护参考。

---

## 一、UI 文本类型总览

在 Android Studio 中，界面上看到的英文并不都来自 `.properties` 语言包，按来源与技术机制可分为 **9 大类**：

| 类型 | 典型界面场景 | 英文藏在哪 | 本项目处理方式 | 维护位置 |
| --- | --- | --- | --- | --- |
| **1. 标准 Resource Bundle** | 大多数菜单、弹窗、设置项、通知、AGP/应用链接助手消息 | JAR 内 `messages/*.properties` | 基础中文包提取 + 自定义覆写 | `translations/bundles.tsv`、`translations/overrides.json` |
| **2. 插件 XML 硬编码 Action** | 菜单栏/工具栏/右键菜单按钮、悬浮提示（无 `<resource-bundle>`） | `META-INF/*plugin*.xml` 的 `text`/`description` | 若所属插件有主 Bundle，优先在 `overrides.json` 加 `action.<id>.text`；否则启动期覆写 `TemplatePresentation` | `translations/overrides.json`、`src/main/java/local/studio/zh/ActionUi.java` |
| **3. 工具窗口标题与设置树节点** | 右侧/底部侧边栏按钮、设置对话框左侧分类树 | 工厂类 `setStripeTitle(...)`、`<library.toolWindow>`、`Configurable.getDisplayName()` | 监听工具窗口注册/显示并在 EDT 上覆写；覆写设置节点显示名 | `ToolWindowTitles.java`、`SettingsUi.java` |
| **4. 字节码硬编码字面量（`LDC`）** | Swing 组件、`.form` 编译出的 `$$$setupUI$$$`、Kotlin Compose `Text(...)`、重构处理器、SDK 升级指南 | `.class` 常量池字符串 | 类加载前向 `UrlClassLoader` 注入 ASM 修改后的类（SHA-256 + 精确次数校验） | `Bridge.java` + `src/main/java/local/studio/zh/patch/*.java` |
| **5. 字节码拼接模板（`invokedynamic`）** | Kotlin 字符串模板 `"Found $n $items"`、Java 9+ 字符串拼接 | `.class` 的 `BootstrapMethods`（`makeConcatWithConstants`，含 `\u0001` 占位符） | `BytecodePatcher.patch(..., indyMap, expectedLdc, expectedIndy)` | `src/main/java/local/studio/zh/patch/*.java` |
| **6. JAR 内嵌 XML 教程束** | 连接助手、应用链接助手、Firebase 助手的功能目录与步骤卡片 | 插件 JAR 内 `*tutorial_bundle*.xml` / `*assistant*bundle*.xml` | 小 XML 直接维护 `*_zh.xml`；大 XML 用 JSON 译文表在 `build.py` 中基于原版 XML 生成，再通过字节码重定向加载路径 | `translations/*_zh.xml`、`translations/firebase_assistant.json`、`build.py`、`FirebasePatch.java`、`UrlAssistantPatch.java` |
| **7. ZIP/JAR 内嵌 Markdown** | “新增功能（What's New）”多版本更新说明 | `whats-new-content.jar` 内的 `whats-new.zip`（`2026.2.2.md` 等） | 翻译 `.md` 后由 `build.py` 合并生成 `whats-new-zh.zip`，字节码重定向路径并适配标题解析前缀 | `translations/whats_new/*.md`、`build.py`、`EditorUi.java` |
| **8. 结构化数据资源（JSON / TSV）** | 数据共享同意书、新建项目向导模板与描述、API 级别分布图表 | `consents-Google.json`、模板元数据、分布表数据 | 覆写 JSON 或通过 TSV 映射表在运行时替换模型文案 | `translations/consents-Google.json`、`wizard.tsv`、`api-distribution.tsv`、`Wizard.java`、`ApiLevelDialogFix.java` |
| **9. 运行期动态组件与复合视图** | 欢迎页、项目视图下拉、登录弹窗、编辑器 Gradle 同步横幅 | 运行时动态拼接 Swing/Compose 组件或回调 | 专用 UI 适配器 / 监听器 / 精确类补丁 | `Welcome.java`、`ProjectView.java`、`SignInDialog.java`、`EditorUi.java` |

> **优先级原则**：能用 `.properties`（`overrides.json`）解决的，绝不写运行时反射或字节码补丁；能用外部资源重定向（XML / Markdown / JSON）解决的，绝不把大段文章写死在 Java 源码里。

---

## 二、看到一处漏译英文时的标准排查顺序

在 `nix develop`（或配置好 `STUDIO_HOME`）环境下，按以下顺序定位英文来源最快：

1. **先搜 `.properties` 与 `plugin.xml`**
   - 在 `$STUDIO_HOME/lib` 与 `$STUDIO_HOME/plugins` 的所有 JAR 中搜索原文片段：
     - 命中 `messages/*.properties`：确认该 bundle 是否已在 `translations/bundles.tsv` 中，然后把键值加到 `translations/overrides.json` 对应 bundle 下。
     - 命中 `META-INF/*.xml` 的 `<action id="Foo" text="..."/>` 或 `<group id="Bar" text="..."/>`：
       - 若所在插件声明了 `<resource-bundle>`（例如 `messages.AndroidBundle`），直接向该 bundle 添加 `action.Foo.text` / `action.Foo.description` / `group.Bar.text` 即可覆写 XML 中的硬编码属性。
       - 若所在插件**未声明** `<resource-bundle>`，加入 `ActionUi.java` 的 `XML_ONLY_ACTIONS`。
2. **再搜 XML / Markdown / JSON 资源文件**
   - 助手面板、更新日志、同意书通常打包为 `.xml`、`.zip`（内含 `.md`）或 `.json`。
3. **最后搜 `.class` 字节码**
   - 若资源文件里搜不到，说明文本硬编码在 Java / Kotlin 编译产物中（包括 GUI Designer 的 `.form` 与 Kotlin Compose 的 Lambda 合成类，如 `FooKt$Bar$1$2.class`）。
   - 使用 `javap -v` 或 ASM 扫描确认：
     - 目标类所在插件 ID（需确保在 `Bridge.java` 的 `TARGET_PLUGINS` 与 `installPluginPatches` 中已注册）；
     - 类的 SHA-256；
     - 文本是普通 `LDC` 常量，还是 `invokedynamic`（`StringConcatFactory.makeConcatWithConstants`）拼接模板；
     - 每个字符串在类中的**出现次数**，以及是否被非 UI 逻辑复用。

---

## 三、各类文本处理规范与注意事项

### 1. `.properties` 资源包（`translations/overrides.json`）

- **保留格式占位符**：`{0}`、`{1}`、`%s`、`%d`、`%1$s` 等必须保留，数量与类型不变。
- **注意 `MessageFormat` 单引号转义**：若英文里使用了 `''`（表示字面单引号）或 `{0,choice,...}`，中文译文中不要误引入单个 `'` 导致后续 `{0}` 失效。
- **保留助记符（Mnemonic）**：菜单项中的 `&` 或 `_`（如 `&File` → `文件(&F)` 或保持与基础包一致风格）；不破坏原有快捷键语义。
- **跳过纯技术键**：不要翻译插件 ID、URL、类名、Action ID、正则表达式或仅作内部枚举标识的键。

### 2. 无 Bundle 的 `plugin.xml` Action（`ActionUi.java`）

- 仅当插件未配置 `<resource-bundle>` 时才登记到 `ActionUi.XML_ONLY_ACTIONS`。
- `new String[]{text, description}` 中某项为 `null` 表示保持原值不覆盖。
- 必须在 `Locale.SIMPLIFIED_CHINESE.equals(DynamicBundle.getLocale())` 判断之后才修改，保证切换回英文环境（`test.py` 的 `en` 测试）零污染。

### 3. 工具窗口标题（`ToolWindowTitles.java`）

- IntelliJ 262 打开项目时，`ToolWindowManagerListener.toolWindowsRegistered` 会在**后台协程线程**触发。
- `ToolWindow.setStripeTitle(...)` 与 `setTitle(...)` 内部强校验 EDT，**必须**检查 `Application.isDispatchThread()`，非 EDT 时通过 `Application.invokeLater(...)` 并在执行前判断 `!tw.isDisposed()`，否则会产生 `SEVERE - Assert: must be called on EDT`。

### 4. 字节码常量替换（`LDC`）

- **精准分模块维护**：按功能归属放入 `src/main/java/local/studio/zh/patch/` 对应类（如 Gradle/AGP 放 `AndroidGradleUiPatch.java`、SDK 升级助手放 `TargetSdkAssistantPatch.java`）。
- **两级校验机制**：`BytecodePatcher.patch(loader, className, sha256, ldcMap, indyMap, expectedLdc, expectedIndy)` 优先按 SHA-256 精确匹配并校验替换次数；跨小版本或新分支时可安全降级到字面量上界校验。
- **严禁误翻内部字符串**：对短词（如 `"true"`、`"false"`、`"default"`、`"name"`、`"id"`、`"text"`、`"action"`）做全类替换极度危险，因为同一类里可能同时拿它做 XML 属性名、Map key 或日志标签。**只替换明确用于 UI 显示的短语，或先用 `javap -c` 核对每一处 `ldc` 的调用上下文。**

### 5. `invokedynamic` 拼接模板（`\u0001` 铁律）

Kotlin 字符串插值与 Java 9+ `+` 拼接会编译为 `makeConcatWithConstants`，其 recipe 中的每个 `\u0001` 都是**按位置顺序**消耗操作数栈上的参数，**没有任何参数名**。

- **规则 1（数量一致）**：译文中的 `\u0001` 数量必须与原文完全一致。
- **规则 2（严禁随意调序）**：中文语序常想把英文的 `add X if using Y` 翻成 `使用 Y 时添加 X`，但这会把第 1 个 `\u0001`（`X`）和第 2 个 `\u0001`（`Y`）填反！
  - ✅ 正确写法：`需要添加 \u0001（如果使用 \u0001）`（保持 1 → 2 顺序）
  - ❌ 错误写法：`使用 \u0001 时需要添加 \u0001`（参数错位！）
- **规则 3（多槽位必核栈）**：遇到 2 个及以上 `\u0001` 且不得不调整语序时，必须先用 `javap -v` 查看对应 `invokedynamic` 前面的压栈指令，确认每个槽位的实际值，并在真实 GUI 截图里肉眼复查。

### 6. XML 教程束与 Markdown 更新日志

- **XML 教程束**：
  - 优先采用“原版 XML + JSON 译文表 + `build.py` 构建期注入”（如 `translations/firebase_assistant.json`），避免复制粘贴大量代码块和外链，也便于上游版本更新时只补新增条目。
  - 若文本嵌入在 HTML 节点内，注意 XML/HTML 转义（`&lt;`、`&gt;`、`&amp;`、`&quot;`）以及内联标签（`<a>`、`<code>`、`<b>`、`<ul>`、`<li>`）闭合完整。
- **Markdown（`translations/whats_new/*.md`）**：
  - 完整保留 `<!-- FEATURE_FLAG=... -->`、`<!-- /FEATURE_FLAG -->` 条件标记、所有图片路径与外部链接 URL。
  - 标题前缀需与 `EditorUi.java` 中 `WhatsNewMarkdownParser` 的补丁一致（如 `# 新增功能：Rabbit 2`），同时保留原版 `"What's New in "` 的兼容分支，避免未来新增未翻译版本时目录解析异常。

---

## 四、翻译风格与术语规范

### 1. 保留英文不翻译的内容

- **产品与品牌名**：Android Studio、Android、Android SDK、Google Play、Play Console、Firebase、Crashlytics、Logcat、Gradle、Kotlin、Java、Jetpack Compose、WorkManager、ProGuard、LeakCanary、Android Emulator、Studio Labs、Gemini、Git、GitHub、GitLab、Mercurial。
- **技术缩写与协议**：AGP、API、SDK、NDK、JDK、APK、AAB、DEX、URL、URI、HTTP/HTTPS、JSON、XML、CSV、HTML、YAML、SHA-1、SHA-256、OAuth、ADB、Wi-Fi、USB、mDNS、CPU、GPU、ANR、DND。
- **代码标识符与命令**：类名、方法名、属性名、权限名（如 `TextView`、`EditText`、`PendingIntent`、`POST_NOTIFICATIONS`、`compileSdk`、`targetSdkVersion`、`adb shell ...`）、文件路径与代码片段。

### 2. 排版与标点规范

- **中英文/数字混排**：中文与英文单词、缩写、数字之间留一个半角空格（如 `Android 15（API 级别 35）`、`6 小时`），中文全角标点旁不加多余空格。
- **中文标点**：正文使用全角标点 `，。：；（）“”！？`；带后续弹窗的菜单/按钮使用中文省略号 `…`（如 `分析或调试 APK…`、`添加网址…`）。
- **语气一致**：界面按钮与菜单简明动宾结构；向导/助手说明采用第二人称“你”或省略主语（与 Android 官方中文文档一致），避免生硬直译。

### 3. 核心术语对照表

| 英文 | 推荐中文译法 |
| --- | --- |
| AGP Upgrade Assistant | AGP 升级助手 |
| Android SDK Upgrade Assistant | Android SDK 升级助手 |
| App Links Assistant | 应用链接助手 |
| Connection Assistant | 连接助手 |
| Firebase Assistant | Firebase 助手 |
| What's New | 新增功能 |
| Device Manager | 设备管理器 |
| Running Devices | 正在运行的设备 |
| Device Explorer | 设备资源管理器 |
| App Inspection | 应用检查 |
| App Quality Insights | 应用质量洞察 |
| Layout Inspector / Layout Validation | 布局检查器 / 布局验证 |
| Build Analyzer / Build Variants | 构建分析器 / 构建变体 |
| Presentation Assistant | 演示助手 |
| Profile or Debug APK | 分析或调试 APK |
| Edge-to-Edge | 全屏无边框显示（Edge-to-Edge） |
| Window Insets | 窗口边衬区（insets） |
| Predictive Back | 预测性返回手势 |
| Scoped Storage | 分区存储 |
| Foreground Service | 前台服务 |
| Manifest | 清单文件（或 `AndroidManifest.xml`） |
| Digital Asset Links | 数字资产链接（Digital Asset Links） |
| Intent Filter | Intent 过滤器 |

---

## 五、高频踩坑与避雷清单

1. **`LinkageError: attempted duplicate class definition`**
   - **原因**：在 `Bridge.execute()` 安装字节码补丁前，测试代码或插件代码已经静态 `import` 并加载了目标插件类。
   - **规避**：补丁安装逻辑与探针代码访问目标插件类时使用反射或延迟到 `Bridge` 之后加载。
2. **多语言切回英文污染**
   - **原因**：`ActionUi`、`ToolWindowTitles`、`Welcome`、`Bridge` 等未判断当前 Locale，导致用户切回英文界面后仍显示中文。
   - **规避**：所有运行时覆写与字节码补丁入口都必须检查 `Locale.SIMPLIFIED_CHINESE.equals(DynamicBundle.getLocale())`。
3. **仅改 `overrides.json` 但界面没变**
   - **常见原因**：(a) 该 bundle 没登记在 `translations/bundles.tsv`；(b) 插件代码没有走该 key 而是硬编码字面量；(c) 旧版 IDE 进程仍在后台残留未退出（使用 `python3 install.py` 自动清理旧进程与旧插件）。
4. **`nix build` 报错找不到新增的翻译文件**
   - **原因**：Nix Flakes 只打包 Git 已追踪（tracked / staged）的文件，未 `git add` 的新文件会被忽略。
   - **规避**：新增 `.java` / `.json` / `.md` / `.xml` 后，先 `git add` 再执行 `nix build --no-link`。
5. **只看静态扫描、不做真实 GUI 检查**
   - **原因**：静态字符串核对无法发现 `\u0001` 占位符错位、文字过长截断、EDT 线程断言或运行时拼接漏译。
   - **规避**：涉及多槽位 `invokedynamic` 或复杂弹窗/向导时，务必跑 `python3 test.py --gui` 并检查截图与 `idea.log`。

---

## 六、提交前标准验证清单

```bash
nix develop

# 1. Python 格式化、Lint 与严格类型检查
ruff format --check build.py test.py install.py
ruff check build.py test.py install.py
mypy build.py test.py install.py
basedpyright build.py test.py install.py

# 2. 离线构建并校验所有 bundle 与字节码补丁编译
python3 build.py

# 3. 完整自动化测试（zh-CN 无头、en 无头、模板向导、欢迎页 GUI）
python3 test.py --gui

# 4. 确认新文件已纳入 Git 后验证 Nix 复现构建
git add -A
nix build --no-link
```

验收通过标准：
- 上述命令全部退出码为 `0`；
- `idea.log` 中无来自 `local.studio.zh` 的 `WARN` / `ERROR` / `SEVERE`（无补丁匹配失败、无 `LinkageError`、无 EDT 断言）；
- 英文模式（`headless en`）保持原生英文不被中文补丁影响。
