package local.studio.zh.patch;

import com.intellij.openapi.diagnostic.Logger;
import com.intellij.util.lang.UrlClassLoader;
import java.util.Map;

/** Localizes Android tool windows, insights, banners, and notifications. */
public final class AndroidViewsPatch {
    private static final Logger LOG = Logger.getInstance(AndroidViewsPatch.class);

    private AndroidViewsPatch() {}

    public static void install(UrlClassLoader loader) {
        int count = 0;
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.editors.strings.table.StringResourceTableModel",
            "f5e0c0e56f45c5373cf38d9e96dccef061cae4f2d5130b0ce4e3d6e049e79aa2",
            Map.of(
                "Key", "键",
                "Resource Folder", "资源文件夹",
                "Untranslatable", "不可翻译",
                "Default Value", "默认值"
            ),
            Map.of(),
            4, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.updater.configure.PlatformComponentsPanel",
            "c8a927d95d86722ddd98477911a2b80f6e522a1b64aa4301bd0dc086932eb323",
            Map.of(
                "<html>Each Android SDK Platform package includes the Android platform and sources pertaining to an API level by default. Once installed, the IDE will automatically check for updates. Check \"show package details\" to display individual SDK components.</html>",
                "<html>每个 Android SDK 平台软件包默认包含对应 API 级别的 Android 平台和源代码。安装后，IDE 将自动检查更新。勾选“显示软件包详情”可查看各个 SDK 组件。</html>",
                "Hide incompatible system images", "隐藏不兼容的系统映像",
                "Hide obsolete packages", "隐藏已过时的软件包",
                "Loading...", "正在加载…",
                "Looking for updates...", "正在检查更新…",
                "Name", "名称",
                "Show package details", "显示软件包详情"
            ),
            Map.of(),
            8, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.updater.configure.ToolComponentsPanel",
            "0c1d687c236a83d15c3b43af36346184b108f350cbfd81fa111b559ba8247e6b",
            Map.of(
                "<html>Below are the available SDK developer tools. Once installed, the IDE will automatically check for updates. Check \"show package details\" to display available versions of an SDK Tool.</html>",
                "<html>以下是可用的 SDK 开发者工具。安装后，IDE 将自动检查更新。勾选“显示软件包详情”可查看 SDK 工具的各个可用版本。</html>",
                "Hide obsolete packages", "隐藏已过时的软件包",
                "Loading...", "正在加载…",
                "Looking for updates...", "正在检查更新…",
                "Name", "名称",
                "Show package details", "显示软件包详情"
            ),
            Map.of(),
            7, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.streaming.uisettings.ui.UiSettingsPanel",
            "099bc6dc0568c12a59c14ff626ce068ed3c877465127f495ba021d30274aa6da",
            Map.ofEntries(
                Map.entry("App Language:", "应用语言："),
                Map.entry("Buttons", "三键导航"),
                Map.entry("Dark Theme:", "深色主题："),
                Map.entry("Display Size:", "显示大小："),
                Map.entry("Font Size:", "字体大小："),
                Map.entry("Gestures", "手势导航"),
                Map.entry("More options may be available if \"Disable permission monitoring\" is turned on in", "如果在以下位置开启“停用权限监控”并重启设备，可能会显示更多选项："),
                Map.entry("Navigation Mode:", "导航模式："),
                Map.entry("Select to Speak:", "随选朗读："),
                Map.entry("Show Layout Bounds:", "显示布局边界："),
                Map.entry("TalkBack:", "TalkBack："),
                Map.entry("\"Developer Options\" and the device is restarted.", "“开发者选项”（修改后需重启设备）。")
            ),
            Map.of(),
            28, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.apk.viewer.ApkViewPanel",
            "84bce039c869260bbb4d6a42e1060acb819cc8c92cc3ec829e8b09a1a1598df5",
            Map.ofEntries(
                Map.entry(" (Version Name: ", "（版本名称："),
                Map.entry("% of Download Size", "占下载大小百分比"),
                Map.entry(", Download Size: ", "，下载大小："),
                Map.entry(", Version Code: ", "，版本代码："),
                Map.entry(
                    "1. The <b>APK size</b> reflects the actual size of the file, and is the minimum amount of space it will consume on the disk after installation.\n2. The <b>download size</b> is the estimated size of the file for new installations (Google Play serves a highly compressed version of the file).\nFor application updates, Google Play serves patches that are typically much smaller.\nThe installation size may be higher than the APK size depending on various other factors.",
                    "1. <b>APK 大小</b>反映文件的实际大小，也是安装后在磁盘上占用的最小空间。\n2. <b>下载大小</b>是首次安装时文件的估算大小（Google Play 会提供高度压缩的版本）。\n对于应用更新，Google Play 通常会提供体积小得多的补丁。\n受其他因素影响，实际安装大小可能会高于 APK 大小。"
                ),
                Map.entry("APK size: ", "APK 大小："),
                Map.entry("Alignment", "对齐"),
                Map.entry("Compare with previous APK...", "与之前的 APK 比较…"),
                Map.entry("Compressed", "压缩后"),
                Map.entry("Download Size", "下载大小"),
                Map.entry("Estimating download size..", "正在估算下载大小…"),
                Map.entry("File", "文件"),
                Map.entry("Parsing Manifest", "正在解析清单"),
                Map.entry("Raw File Size: ", "原始文件大小："),
                Map.entry("Regular .zip, not valid .apk file.", "普通 .zip 文件，不是有效的 .apk 文件。"),
                Map.entry("Size", "大小"),
                Map.entry("The <b>zip file size</b> reflects the actual size of the zip file on disk.\n", "<b>Zip 文件大小</b>反映该 zip 文件在磁盘上的实际大小。\n"),
                Map.entry("Zip file size: ", "Zip 文件大小：")
            ),
            Map.of(),
            19, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.editors.strings.StringResourceViewPanel",
            "8d517d841687303e8c8c9278cd426e0322b40f5b6bc1239200555fdfad0454d4",
            Map.of(
                "Default value:", "默认值：",
                "Delete Strings", "删除字符串",
                "Invalid value", "无效值",
                "Key:", "键：",
                "Loading string resource data", "正在加载字符串资源数据",
                "Translation:", "译文：",
                "Translations editor", "翻译编辑器",
                "Updating string resource data", "正在更新字符串资源数据",
                "XML:", "XML："
            ),
            Map.of(),
            9, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.run.editor.AndroidProfilersPanel",
            "60fc8ac8024a10326f9d655199bf40b84dd53b8aff033f27c41f9e3bb9816f21",
            Map.of(
                "CPU activity (Requires API level >= 26)", "CPU 活动（需要 API 级别 >= 26）",
                "Enable additional support for older devices (API level < 26)", "为旧设备（API 级别 < 26）启用额外支持",
                "Native memory activity (Requires API level >= 29)", "原生内存活动（需要 API 级别 >= 29）",
                "Native memory sampling interval (bytes)", "原生内存采样间隔（字节）",
                "Native memory sampling rate. This value when set will remain for both startup and non-startup recordings.", "原生内存采样率。设置后，此值将同时保留用于启动录制和非启动录制。",
                "Start this recording on startup:", "启动时开始此录制：",
                "You must select Run > Profile from the main menu and deploy your app to a device", "必须从主菜单中选择“运行 > 性能分析”并将应用部署到设备"
            ),
            Map.of(),
            7, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.assistant.AssistSidePanel",
            "b2ef5ec3df4ee691cc03368c2653c99379a4fb3615d04d693d1de70d6ccdf0d6",
            Map.of(
                "Error loading assistant panel. Please check idea.log for detailed error message.", "加载助手面板时出错。请查看 idea.log 了解详细错误信息。",
                "Loading assistant content", "正在加载助手内容"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.layoutinspector.tree.LayoutInspectorTreePanel",
            "c349d4445249e987b929e0081c1eb33758d7aa439409de5de2a0925b8238baf6",
            Map.of(
                "Child Counts", "子项计数",
                "Child Recompositions", "子项重组次数",
                "Click to reset recomposition counts", "点击以重置重组计数",
                "Counts", "计数",
                "Recomposition counts", "重组计数",
                "Recompositions", "重组次数",
                "Reset", "重置",
                "Skipped Recompositions", "跳过的重组次数",
                "Skips", "跳过次数"
            ),
            Map.of(),
            9, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.insights.ui.DistributionsContainerPanel",
            "1ae6976af0bb1f72a4bd53bfcf317ffedd66e07c4c6f2b7449100d5edde02086",
            Map.of(
                "Android Versions", "Android 版本",
                "Detailed stats unavailable.", "详细统计数据不可用。",
                "Devices", "设备",
                "Select an issue to view the details.", "选择一个问题以查看详细信息。",
                "Select an issue.", "选择一个问题。"
            ),
            Map.of(),
            6, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.insights.ui.insight.AutoGenerateInsightPanel",
            "dec276b5b9db75929d8e16a1b8201881ef23cfd34a8305546c7852f4e54cf4b0",
            Map.of(
                "<b>Insight auto-generation</b><br>\nAutomatically generate an AI insight for every issue you select using the model selected in the Agent tool window.<br>\nNote: This may increase usage or charges. You can disable this anytime via the gear icon on any generated insight.",
                "<b>自动生成洞察</b><br>\n使用智能体工具窗口中选定的模型，为你选择的每个问题自动生成 AI 洞察。<br>\n注意：这可能会增加用量或费用。你可以随时通过任意已生成洞察上的齿轮图标停用此功能。",
                "Agent tool window", "智能体工具窗口",
                "Assign model", "分配模型",
                "Enable auto-generation", "启用自动生成",
                "Generate insight for this issue", "为此问题生成洞察",
                "Regenerate", "重新生成",
                "Settings", "设置"
            ),
            Map.of(
                "<b>No model assigned:</b> To view AI-generated insights, add or assign a model in \u0001, then click Regenerate.",
                "<b>未分配模型：</b>要查看 AI 生成的洞察，请在\u0001中添加或分配模型，然后点击“重新生成”。"
            ),
            7, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.insights.ui.insight.onboarding.EnableInsightPanel",
            "bb261158bdceba6f225e4e412404e07ee363260bcfb17197b3a4f5260791eaed",
            Map.of(
                "Enable Insights", "启用洞察",
                "Insights require Gemini", "洞察功能需要 Gemini",
                "You can set up Gemini and enable insights via the button below.", "你可以通过下方按钮设置 Gemini 并启用洞察功能。"
            ),
            Map.of(),
            3, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.adtui.FilterComponent",
            "6d01cdb9134418c1093473db801b17eb0d5a6e5ff03868b8d78b1e5f04899639",
            Map.of(
                "Filter (%s)", "筛选 (%s)",
                "Match Case", "区分大小写",
                "No matches", "无匹配项",
                "One match", "1 个匹配项",
                "Regex", "正则表达式"
            ),
            Map.of(
                "\u0001 matches", "\u0001 个匹配项"
            ),
            6, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.adtui.PaginatedTableView",
            "3d283d416e5537e462e459bd3475ccd9cc450278a917bcb00e597f4aa29602b7",
            Map.of(
                "Go to first page", "转到首页",
                "Go to last page", "转到末页",
                "Go to next page", "转到下一页",
                "Go to previous page", "转到上一页"
            ),
            Map.of(
                "\u0001 - \u0001 of \u0001", "第 \u0001 - \u0001 项，共 \u0001 项"
            ),
            4, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.vitals.ui.VitalsTabProvider",
            "02549c9e2f5ad50df89931d1de40c623c10eb5a9862f2a4c85896c74e95a821b",
            Map.of(
                "See insights from Play Console with Android Vitals", "通过 Android Vitals 查看来自 Play 管理中心的洞察",
                "Authorize", "授权",
                " Android Studio to connect to your Play Console account.", " Android Studio 连接到你的 Play 管理中心账号。",
                "Log in", "登录",
                " to Android Studio to connect to your Play Console account.", " Android Studio 以连接到你的 Play 管理中心账号。",
                "More Info", "更多信息",
                "Failed to query for accessible Android Vitals apps.", "无法查询可访问的 Android Vitals 应用。",
                "Refresh", "刷新"
            ),
            Map.of(),
            8, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.vitals.ui.VitalsTabProvider$placeholderContent$1",
            "347189e891b4f14c58cafa7d98b20ce646e829646e9f0ce4aaf6be5bff422d26",
            Map.of(
                "Waiting for initial sync...", "正在等待初始同步…"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.vitals.ui.VitalsContentContainerPanel",
            "4c98ad0f28ab431b64ce529531b0aceecc646a082f730090aa43cfcc65782bd3",
            Map.of(
                "No apps available", "没有可用的应用",
                "Request that your app Admin provides you with the ", "请请求你的应用管理员通过 Play 管理中心为你授予“",
                "View App Quality Information (read-only)", "查看应用质量信息（只读）",
                " permission via the Play Console.", "”权限。"
            ),
            Map.of(),
            4, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.vitals.ui.VitalsIssueDetailsPanel",
            "736452b1b1af53fc37e372d2d06b572bbe3751ea05513aadf96e410a689f855f",
            Map.of(
                "Event ID", "事件 ID",
                "View on Android Vitals", "在 Android Vitals 中查看",
                "Affected Device", "受影响的设备",
                "Affected API Level", "受影响的 API 级别",
                "Event Timestamp", "事件时间戳",
                "Select an issue.", "选择一个问题。",
                "Select an issue to view the stack trace.", "选择一个问题以查看堆栈跟踪。",
                "Stack trace", "堆栈跟踪"
            ),
            Map.of(
                "Event \u0001", "事件 \u0001",
                "Versions affected: \u0001", "受影响的版本：\u0001"
            ),
            8, 2
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.insights.ui.AppInsightsCrashesTableView",
            "50443f801dceeaf821795fe2a84c31f32a96246372891b5e0657c29cab9ddfd0",
            Map.of(
                "Loading", "正在加载",
                "Fetching issues is taking longer than expected.", "获取问题所花费的时间超出预期。",
                "You can wait, ", "你可以继续等待、",
                "retry", "重试",
                " or ", "，或者",
                "enter offline mode", "进入离线模式",
                " to see cached data.", "以查看缓存数据。",
                "An unknown failure occurred", "发生了未知错误",
                "Go Back", "返回"
            ),
            Map.of(),
            9, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.insights.ui.AppInsightsCrashesTableView$4$2",
            "24d62da21c81fa8e0fbc78eb917dbf1fa29387c2ede698bd3d7622bf40e27445",
            Map.ofEntries(
                Map.entry("No issues", "没有问题"),
                Map.entry("No issues found within the selected time range and filters.", "在所选时间范围和筛选条件下未找到问题。"),
                Map.entry("It can take 24-48 hours for issues to appear.", "问题可能需要 24–48 小时才会显示。"),
                Map.entry("Request failed", "请求失败"),
                Map.entry("You can ", "你可以"),
                Map.entry("retry", "重试"),
                Map.entry(" the request", "该请求"),
                Map.entry(" or, if you currently don't", "；或者，如果你当前没有"),
                Map.entry("have a network connection, enter ", "网络连接，可以进入"),
                Map.entry("Offline Mode", "离线模式"),
                Map.entry("No types selected", "未选择类型"),
                Map.entry("No event types are selected. Enable a type above to see issues.", "未选择任何事件类型。请在上方启用一个类型以查看问题。"),
                Map.entry("No versions selected", "未选择版本"),
                Map.entry("No versions are selected. Enable a version above to see issues.", "未选择任何版本。请在上方启用一个版本以查看问题。"),
                Map.entry("No devices selected", "未选择设备"),
                Map.entry("No devices are selected. Enable a device above to see issues.", "未选择任何设备。请在上方启用一台设备以查看问题。"),
                Map.entry("No operating systems selected", "未选择操作系统"),
                Map.entry("No operating systems are selected. Enable an operating system above to see issues.", "未选择任何操作系统。请在上方启用一个操作系统以查看问题。"),
                Map.entry("Too many results.", "结果过多。"),
                Map.entry("Choose a shorter time range or add other filters.", "请选择更短的时间范围或添加其他筛选条件。"),
                Map.entry("An unknown failure occurred", "发生了未知错误")
            ),
            Map.of(),
            21, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.adb.wireless.WiFiPairingContentPanel",
            "569fedd5cba3002cced6e7dc7662584aa85b00de0aadb4058ef3f3ab5c6a599f",
            Map.of(
                "Available Wi-Fi devices", "可用的 Wi-Fi 设备",
                "Pair using QR code", "使用二维码配对",
                "Pair using pairing code", "使用配对码配对"
            ),
            Map.of(),
            3, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.adb.wireless.QrCodeTabPanel",
            "8be5c930a296e4d702b43e1a7d36a0a1c396edf0b3281416ea7bba46ea797237",
            Map.of(
                "Connecting to device. This takes up to 2 minutes.", "正在连接到设备，这最多可能需要 2 分钟。",
                "An error occurred connecting device. Scan to try again.", "连接设备时出错。请重新扫码重试。",
                "<html>To pair an <b>Android 11+</b> device<html>", "<html>要配对 <b>Android 11+</b> 设备<html>",
                "scan the QR code from your device", "请使用设备扫描此二维码",
                "Scan new device", "扫描新设备",
                "Try again", "重试",
                "QR scanner available at:", "二维码扫描入口：",
                "Developer options > Wireless debugging > Pair using QR code", "开发者选项 > 无线调试 > 使用二维码配对"
            ),
            Map.of(
                "\u0001 connected", "已连接 \u0001",
                "Scan the QR code from your \u0001", "请使用你的 \u0001 扫描二维码"
            ),
            8, 2
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.adb.wireless.DeviceNeedsUpdateBanner",
            "b17babfc9c25763f14344d928ba85f0fbc12a34604a5087dbaa069d85c79f31c",
            Map.of(
                "ADB Wi-Fi v1.0 device", "ADB Wi-Fi v1.0 设备",
                "ADB Wi-Fi v1.0 has limited pairing capability. Update device to the latest API to use ADB Wi-Fi 2.0 or higher. Note: Some hardware may not support the latest API version.",
                "ADB Wi-Fi v1.0 的配对能力受限。请将设备更新至最新 API 以使用 ADB Wi-Fi 2.0 或更高版本。注意：部分硬件可能不支持最新 API 版本。",
                "Learn more", "了解详情"
            ),
            Map.of(),
            3, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.notification.GeneratedFileNotificationProvider",
            "a1d53308e1af34bf8f6c0986b3c969f75aef42d1bcea8a222d321afcc2b6e8b5",
            Map.of(
                "Files under the \"build\" folder are generated and should not be edited.",
                "“build”文件夹下的文件为自动生成，不应直接编辑。"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.editors.AttachAndroidSdkSourcesNotificationProvider",
            "6a7d9a98a3e5f7c4964928664f0194b363eaf278fbb4b4fc592cc1d225991bf4",
            Map.of(),
            Map.of(
                "Android SDK sources for API \u0001 are not available.",
                "API \u0001 的 Android SDK 源代码不可用。"
            ),
            0, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.editors.manifest.StaleManifestNotificationProvider",
            "233babdfa3e81a3de75382241547bc2a238b1cf35573b67c5072c81500b94d4c",
            Map.of(
                "Failed to compute the merged manifest. The manifest shown here may be out of date.",
                "无法计算合并后的清单。此处显示的清单可能已过时。",
                "The manifest shown here may be out of date. Recomputing the merged manifest in the background...",
                "此处显示的清单可能已过时。正在后台重新计算合并后的清单…"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.apk.debugging.editor.SmaliFileNotificationProvider",
            "0a4029c7e4a049ba862c841e4ad7d7ca467f4d53bd71116e8bd5c5b847acca1b",
            Map.of(
                "Disassembled classes.dex file. To set up breakpoints for debugging, please attach Kotlin/Java source files.",
                "已反汇编的 classes.dex 文件。如需设置断点进行调试，请附加 Kotlin/Java 源代码文件。",
                "Open Kotlin/Java file", "打开 Kotlin/Java 文件",
                "Attach Kotlin/Java Sources...", "附加 Kotlin/Java 源代码…"
            ),
            Map.of(),
            3, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.insights.vcs.AlternativeSourceNotificationProvider$createEditorNotificationPanel$1",
            "3a1e12bd4936bf34f5086d70992fad4b8391cf71881277ac8c5faeada6f306ef",
            Map.of(
                "Alternative sources: ", "备选源代码：",
                "Hide", "隐藏"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.mlkit.notifications.BuildFeatureOffNotificationProvider",
            "1d3083ab6ac3f8333e5a9ab2987119ccbd98a675168c1bebece3133fe0a90f2e",
            Map.of(
                "This operation adds the below build feature\n\nbuildFeatures {\n    mlModelBinding true\n}\n\nWould you like to add this now?",
                "此操作将添加以下构建功能：\n\nbuildFeatures {\n    mlModelBinding true\n}\n\n是否立即添加？",
                "Enable Build Feature", "启用构建功能",
                "ML Model Binding build feature not enabled.", "尚未启用 ML 模型绑定构建功能。",
                "Enable Now", "立即启用",
                "Hide notification", "隐藏通知"
            ),
            Map.of(),
            5, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.mlkit.notifications.DependenciesTooLowNotificationProvider",
            "81e1c6ced4374bc2afed8bd4fa44df078c6684a8add66275e8d1aa7d788d7c1c",
            Map.of(
                "ML Model Binding requires updated dependencies", "ML 模型绑定需要更新依赖项",
                "View dependencies", "查看依赖项",
                "Hide notification", "隐藏通知",
                "Existing:\n%s\nRequired:\n%s", "当前版本：\n%s\n所需版本：\n%s",
                "Dependencies Needing Updates", "需要更新的依赖项"
            ),
            Map.of(),
            5, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.mlkit.notifications.InNonMlFolderNotificationProvider",
            "73b5b9ab467325a78c7139554b6751e62ed9777a408e95a8631ea16ad1e85afd",
            Map.of(
                "Move", "移动",
                "Error moving %s to %s.", "将 %s 移动到 %s 时出错。",
                "This TensorFlow Lite model is not in a configured ml-model directory, so ML Model Binding is disabled. To use ML Model Binding consider moving the file.",
                "此 TensorFlow Lite 模型不在已配置的 ml-model 目录中，因此已停用 ML 模型绑定。如需使用 ML 模型绑定，请考虑移动该文件。",
                "Move File", "移动文件",
                "Hide notification", "隐藏通知"
            ),
            Map.of(),
            5, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.mlkit.notifications.LowAgpVersionNotificationProvider",
            "eceb0971b5d4c47e699618a151a771d4887b7584956ad66eb790113d121f0f1e",
            Map.of(
                "ML Model Binding is not fully supported in the current Android Gradle Plugin, so please update to the latest version.",
                "当前 Android Gradle 插件不完全支持 ML 模型绑定，请更新至最新版本。",
                "Hide notification", "隐藏通知"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.mlkit.notifications.MissingDependenciesNotificationProvider",
            "9c3f3a2ff9ef26f61d4f7bdafa56edc1f7ca149e89a6a80675a9fe3d0f8df081",
            Map.of(
                "ML Model Binding dependencies not found.", "未找到 ML 模型绑定依赖项。",
                "Add Now", "立即添加",
                "Hide notification", "隐藏通知",
                "Add Ml Model Binding Dependencies", "添加 ML 模型绑定依赖项"
            ),
            Map.of(),
            4, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.insights.ui.DistributionsContainerPanel$headerPanel$1$2$2",
            "2ae34548a14cc93f74cbd7daadfa452b8bea61f4f329c2a4de05b049ece21707",
            Map.of(
                "Loading...", "正在加载…",
                "Request failed", "请求失败",
                "Unknown failure", "未知错误"
            ),
            Map.of(),
            3, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.insights.ui.StackTraceConsole",
            "7ded129c2eb58cd37aeaa8bb07f6fc03ed180ff3c4ab69228eb4ce2aefb24366",
            Map.of(
                "Could not fetch a stack trace for this event. Click ", "无法获取此事件的堆栈跟踪。请点击",
                "Refresh", "刷新",
                " to try again", "重试"
            ),
            Map.of(
                "    <\u0001 frames>", "    <\u0001 个堆栈帧>",
                "    Show all \u0001 threads", "    显示全部 \u0001 个线程"
            ),
            3, 2
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.insights.ui.StackTraceConsole$noStackTracePane$1",
            "e2f3ae5f1b3e9e170042f02497621d63d8bcee51cb94198e5fed4079b993f186",
            Map.of(
                "Stack trace not available", "堆栈跟踪不可用"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.insights.ui.insight.InsightMainPanel",
            "70af1ee1c69d2586fa84e94c411c2ba72dcb99f3f577c55bee258087bb2c6a11",
            Map.of(
                "Select an issue", "选择一个问题",
                "Select an issue to view insights.", "选择一个问题以查看洞察。"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.insights.ui.insight.InsightContentPanel$1$2",
            "564361c485dd09865b3cc41f9f62f2efaefeacb32302e198b04eccb63b86d498",
            Map.ofEntries(
                Map.entry("No insights", "暂无洞察"),
                Map.entry("There are no insights available for this issue", "此问题暂无可用洞察"),
                Map.entry("Fetching issue data...", "正在获取问题数据…"),
                Map.entry("Gemini is not available", "Gemini 不可用"),
                Map.entry("To see insights, please enable the Gemini plugin in Settings > Plugins", "要查看洞察，请在“设置 > 插件”中启用 Gemini 插件"),
                Map.entry("No insight available", "暂无可用洞察"),
                Map.entry("AI Insights", "AI 洞察"),
                Map.entry("Quota exhausted", "配额已用尽"),
                Map.entry("You have consumed your available daily quota for insights.", "你今天的洞察可用配额已用完。"),
                Map.entry("Insights data is not available.", "洞察数据不可用。"),
                Map.entry("Failed to generate insight", "生成洞察失败")
            ),
            Map.of(),
            11, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.device.explorer.monitor.ui.DeviceMonitorViewImpl$trackModelChanges$1$1",
            "ab819846c2c83188951d459ee9ee0aa804dd9b72653bf28208a10d532b3e2b13",
            Map.of(
                "No results (Some processes hidden due to app ID filter)", "无结果（部分进程因应用 ID 筛选而被隐藏）",
                "No debuggable process on device", "设备上没有可调试的进程"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.device.explorer.monitor.ui.ProcessListTableBuilder",
            "e8b9b31538396b72720db2d71ed257b2f89e61fc638440581dd61adfe70bed72",
            Map.of(
                "No debuggable process on device", "设备上没有可调试的进程",
                "Process Name", "进程名称",
                "User ID", "用户 ID",
                "Debugger", "调试器",
                "No", "无",
                "Waiting", "等待中",
                "Attached", "已附加",
                "<Error>", "<错误>"
            ),
            Map.of(),
            8, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.apk.viewer.arsc.ResourceTablePanel",
            "2ba46e36cd64095b6e7e0775b88c49182b4284d508ae73c67a155f60d9e74005",
            Map.of(
                "<No Resources>", "<无资源>",
                "Enter filter text...", "输入筛选文本…",
                "Resource types", "资源类型",
                "No resource type selected.", "未选择资源类型。",
                "Package:", "软件包："
            ),
            Map.of(),
            5, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.appinspection.inspectors.network.view.NetworkInspectorView",
            "b5ea53bf2b98f9aa503f165952da2ccc4d34c9ec03794bf686b5c4de1fa702ff",
            Map.of(
                "Connection View", "连接视图",
                "Thread View", "线程视图",
                "Rules", "规则",
                "Connections", "连接",
                "Network inspector data unavailable", "网络检查器数据不可用",
                "There is no information for the network traffic you've selected.", "所选网络流量没有相关信息。",
                "Learn More", "了解详情",
                "Selected range", "所选范围"
            ),
            Map.of(),
            8, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.streaming.core.AbstractDevicePanel",
            "a40e9b5925e4b67ec46054783096719b357883db9dfec7c8cfe3f700126b2714",
            Map.of(
                "Some toolbar buttons have been moved to a context menu. Use right-click to access.",
                "部分工具栏按钮已移至上下文菜单，请右键点击访问。"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.testartifacts.instrumented.testsuite.view.DetailsViewContentView",
            "7a68e0dc50c129a793d217a39edda3c4e0747adde46b78413b1439340d6ca0ed",
            Map.ofEntries(
                Map.entry("Results", "结果"),
                Map.entry("Show the actions taken by Gemini", "显示 Gemini 执行的操作"),
                Map.entry("Screenshot", "屏幕截图"),
                Map.entry("Show screenshot information", "显示屏幕截图信息"),
                Map.entry("Attributes", "属性"),
                Map.entry("Show preview attributes", "显示预览属性"),
                Map.entry("Logs", "日志"),
                Map.entry("Show logcat output", "显示 Logcat 输出"),
                Map.entry("Benchmark", "基准测试"),
                Map.entry("Show benchmark results", "显示基准测试结果"),
                Map.entry("Device Info", "设备信息"),
                Map.entry("Show device information", "显示设备信息"),
                Map.entry("No test status available", "没有可用的测试状态"),
                Map.entry("<html><font color='%s'>Passed</font></html>", "<html><font color='%s'>已通过</font></html>"),
                Map.entry("<html><font color='%s'>Failed</font></html>", "<html><font color='%s'>失败</font></html>"),
                Map.entry("<html><font color='%s'>Failed</font> %s</html>", "<html><font color='%s'>失败</font> %s</html>"),
                Map.entry("<html><font color='%s'>Skipped</font></html>", "<html><font color='%s'>已跳过</font></html>"),
                Map.entry("<html><font color='%s'>Cancelled</font></html>", "<html><font color='%s'>已取消</font></html>"),
                Map.entry("Running on %s", "正在 %s 上运行"),
                Map.entry("Loading logs...", "正在加载日志…"),
                Map.entry("No logs available", "没有可用日志")
            ),
            Map.of(),
            22, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.ui.resourcemanager.importer.FileImportRow",
            "630b7e99fc6790433024ec0a45a5e5359d2f1349b2016ff0910b9a1153545b24",
            Map.of("Do not import", "不导入"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.ui.resourcemanager.qualifiers.QualifierConfigurationPanel",
            "50b6b26a6f68198c2b8ff31c233e9e37a00ac08f977bb188e049d161f1ac4522",
            Map.of(
                "Add another qualifier", "添加其他限定符",
                "QUALIFIER TYPE", "限定符类型",
                "VALUE", "值"
            ),
            Map.of(),
            3, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.adtui.ComboCheckBox",
            "aa4a7a3a27dd8576072105d3dbd3b9ea62a9ca7057d203ff600c6e81b7560053",
            Map.of(
                "Select all", "全选",
                "Deselect all", "取消全选",
                "Apply", "应用"
            ),
            Map.of(),
            3, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.adblib.DeviceCableMonitor",
            "e1fc4f58dcab2d5d00587dbc0823e88219f43724387f3c8523ccaf55d6363272",
            Map.of(
                "Connection speed warning", "连接速度警告",
                "Learn more", "了解详情"
            ),
            Map.of(
                "'\u0001' is capable of faster USB connectivity. Upgrade the cable/hub from \u0001 to \u0001.",
                "“\u0001”支持更快的 USB 连接速度。建议将数据线/集线器从 \u0001 升级到 \u0001。"
            ),
            2, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.build.attribution.BuildAnalyzerNotificationManager",
            "c7093e5c531217cc12eaea7f38a62cdb7332594ff51b0640a5097c145a832667",
            Map.of(
                "Build Analyzer detected new build performance issues", "构建分析器检测到新的构建性能问题"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.editors.liveedit.LiveEditServiceImpl$5",
            "b52dcb3aee345f670d7c8d17ae9120072c6cb935dbddcdb5467c91776f8ddc08",
            Map.of(
                "Live Edit works with multi-device deployments but this is not officially supported.", "实时编辑可在多设备部署下运行，但官方尚未正式支持。",
                "Learn more", "了解详情",
                "Live Edit does not work with previous deployments on different devices.", "实时编辑不支持先前在不同设备上的部署。"
            ),
            Map.of(),
            4, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.run.deployment.liveedit.LiveEditNotifications",
            "4d1a54c18b5d50f1a2edd519e1719eb2a3856c768891c17ed0d6361a6592172c",
            Map.of(
                "Enable Live Edit on Device", "在设备上启用实时编辑"
            ),
            Map.of(
                "Push code edits to the device without rerunning the app\u0001.\u0001", "无需重新运行应用即可将代码修改推送到设备\u0001。\u0001"
            ),
            1, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.run.NativeDebugOnRemoteDeviceChecker",
            "ea5082b3993138f5194a655104ab8a1580b8acfe77b8291814db05676b298e65",
            Map.of(
                "Poor debugger performance", "调试器性能较差",
                "Using a Native debugger with a remote device may result in very poor debugger performance. Do you want to proceed?", "在远程设备上使用原生调试器可能会导致调试性能非常差。是否继续？",
                "Debugging native code with remote devices may result in very poor performance.", "在远程设备上调试原生代码可能会导致性能非常差。"
            ),
            Map.of(),
            4, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.ui.CreateDiagnosticReportDialog$CreateDiagnosticReportTask",
            "dee47b8deb46fe98c36bfd636762f0c53c444c219e085d836001d136663237e4",
            Map.of(
                "Create Diagnostic Report", "创建诊断报告",
                "The diagnostic report has been created.", "诊断报告已创建。"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.streaming.emulator.EmulatorView",
            "160847e919697d3bf619977d858623c5cd14e032171f76128acc67747ad2eebe",
            Map.of(
                "Connecting to the Emulator", "正在连接到模拟器",
                "Rotate camera with mouse or arrow keys", "使用鼠标或方向键旋转相机",
                "Hold Shift to rotate camera", "按住 Shift 键旋转相机",
                "Hold Shift to control camera", "按住 Shift 键控制相机",
                "Disconnected from the Emulator", "已与模拟器断开连接",
                "Emulator is out of date", "模拟器已过时",
                "Please update the Android Emulator", "请更新 Android 模拟器"
            ),
            Map.of(
                "Move camera with \u0001 keys, rotate with mouse or arrow keys", "使用 \u0001 键移动相机，使用鼠标或方向键旋转相机"
            ),
            7, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.gct.login2.GoogleLoginState",
            "2f8f8504e0f7653efd9bd216694219ab79bf580d3c30d155c1c821785e53e3a4",
            Map.of(
                "Authentication error", "身份验证错误",
                "Sign in...", "登录…"
            ),
            Map.of(
                "Your session (for \u0001) has expired. Please sign in again", "你的会话（\u0001）已过期，请重新登录"
            ),
            2, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.actions.BuildRunConfigNotifier",
            "33638e828bd5d4e0da2cab74c93e6373c5402ec9a481dc6849d74c3edf5571e1",
            Map.of(
                "Unable to find Run Configuration to build: No Configuration selected.", "找不到要构建的运行配置：未选择配置。",
                "Unable to find modules to build for '%s' Run Configuration", "找不到“%s”运行配置对应的可构建模块"
            ),
            Map.of(),
            4, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.sync.hyperlink.DoNotShowJdkHomeWarningAgainHyperlink",
            "15fa5e2c3e6d5771700beb0a72a023c2d435dac616b9d686911f246db7607f2d",
            Map.of(
                "Do not show this warning again", "不再显示此警告",
                "Warnings about JDK location not being JAVA_HOME were disabled.\nThey can be enabled again in the Settings dialog.", "已停用关于 JDK 位置不是 JAVA_HOME 的警告。\n你可以在“设置”对话框中重新启用。"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.run.configuration.AndroidBaselineProfileConfigurationExecutor",
            "b3dc93dd2c158240ed3630ab70b79e0c4c3082f792732136a3823e1664e80a0a",
            Map.of(
                "Baseline profile added", "已添加基准配置文件",
                "Baseline profile error", "基准配置文件错误"
            ),
            Map.of(
                "Baseline profile for the project \"\u0001\" has been generated.", "已为项目“\u0001”生成基准配置文件。",
                "Baseline profile generation for the project \"\u0001\" has failed.", "为项目“\u0001”生成基准配置文件失败。"
            ),
            2, 2
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.apk.viewer.dex.DexFileViewer",
            "75e9fe041cdd400b985a4e995c1f8da8a4dc0a4fa307aeab310c82dbcd2a6f8c",
            Map.of(
                "Class", "类",
                "Defined Methods", "已定义的方法",
                "Referenced Methods", "引用的方法",
                "Size", "大小",
                "APK Analyzer couldn't find any ProGuard mapping files. The filenames must match one of: mapping.txt, seeds.txt, usage.txt", "APK 分析器找不到任何 ProGuard 映射文件。文件名必须匹配以下之一：mapping.txt、seeds.txt、usage.txt",
                "Error Loading Mappings...", "加载映射时出错…",
                "Loading dex stats", "正在加载 DEX 统计信息"
            ),
            Map.of(
                "APK Analyzer successfully loaded maps from: \u0001", "APK 分析器已成功从以下位置加载映射：\u0001",
                "APK Analyzer encountered problems loading: \u0001", "APK 分析器加载以下文件时遇到问题：\u0001",
                "APK Analyzer successfully loaded maps from: \u0001\nThere were problems loading: \u0001", "APK 分析器已成功加载映射：\u0001\n加载以下文件时遇到问题：\u0001"
            ),
            7, 3
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.device.explorer.ui.DeviceExplorerViewImpl$DeviceNameRenderer",
            "6b57a64d8bd29630f830368f990c05c0f3d36dd5c21604f12fb10246e62f5809",
            Map.of("No Connected Devices", "没有已连接的设备"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.device.explorer.files.ui.DeviceExplorerPanel$NameRenderer",
            "8c9ec1fa7c231993116044da0994f570b6c07ccedaf305f3246bbe9fa420daa8",
            Map.of("loading", "正在加载"),
            Map.of("Link target: \u0001", "链接目标：\u0001"),
            1, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.layoutinspector.ui.toolbar.actions.SelectDeviceAction",
            "e14c94583ddcc82652a5813b4af5794ea95e516f47eb08340e6abc202b4f35da",
            Map.of(
                "Select device", "选择设备",
                "Select a device to connect to.", "选择要连接的设备。",
                "No Device Available", "没有可用设备",
                "No Device Selected", "未选择设备"
            ),
            Map.of(),
            4, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.layoutinspector.ui.toolbar.actions.SingleDeviceSelectProcessAction",
            "d7d04d650408fa0c10ba83418b241f0780cce9f6d17a7979cccc3bb963cce309",
            Map.of(
                "Select Process", "选择进程",
                "Select a process to connect to.", "选择要连接的进程。"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.ui.resourcemanager.ResourceExplorerToolFactoryKt",
            "58d6b60c03b1ea108f50d3c1b198ac2269cf0d5e2fd812d2cac1e58890da1d33",
            Map.of(
                "Waiting for successful sync...", "正在等待同步成功…",
                "Loading...", "正在加载…"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.ui.resourcemanager.qualifiers.QualifierConfigurationPanel$getRenderer$1",
            "f823f2fe031e42678e5472ec3897216949a32d676ac356890d64c4dca7daae06",
            Map.of("Select a value...", "请选择一个值…"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.ui.resourcemanager.qualifiers.QualifierConfigurationPanel$ConfigurationRow",
            "df4612b0bb155c7f54132943361a634b26e5e8157f7c1a2a5759836047dfd22a",
            Map.of(
                "Select a type", "选择类型",
                "Resource Explorer", "资源管理器"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.ui.resourcemanager.widget.SingleAssetCard",
            "35d5e4c0f0d539a177b28be256f1907a18cb441e5b112044b28da5c175436515",
            Map.of("Nothing to show", "没有可显示的内容"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.insights.ui.FilterSelectorAction",
            "bfb56a5162dfa9f9e81a72820f505a4c9d0e2bdb31db9b2a619690e5fa540f69",
            Map.of("No apps available", "没有可用的应用"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.insights.ui.FilterSelectorPopup",
            "bc3986088ce502684065c3ef36cc40f09381f8139ac8fc043fcb3df285d2d3f8",
            Map.of(
                "Suggested apps for this project", "为此项目推荐的应用",
                "No suggested apps", "无推荐应用",
                "Other", "其他",
                "All", "全部",
                "No apps accessible to you", "没有你可以访问的应用"
            ),
            Map.of("\u0001 apps", "\u0001 个应用"),
            5, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.insights.ui.FilterSelectorPopup$NoAvailableAppsBanner",
            "4b6fc5fe5a559b0175e403bc7f54f4fa9a6f6153665488b6087b838bb229b728",
            Map.of("No apps available.", "没有可用的应用。"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.insights.ui.DistributionPanel",
            "29041c9d634f034035763cb216c47733c20945899468fee28062658578bafa6c",
            Map.of("No data available", "暂无可用数据"),
            Map.of("Most affected \u0001: \u0001", "受影响最严重的 \u0001：\u0001"),
            1, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.insights.ui.VariantComboBox$3",
            "def3b45b259a342bf3dfb28800dc7c16f9df9ada4fe79643c4a2086a958fe7d8",
            Map.of(
                "No variants available.", "没有可用的变体。",
                "Not available offline.", "离线状态下不可用。",
                "Failed to load variants.", "加载变体失败。",
                "Loading variants...", "正在加载变体…"
            ),
            Map.of(),
            4, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.insights.ui.actions.AppInsightsGutterIconAction",
            "3907a38ce0a6959fc60813e2cb6e65cc4e3af5ae8d3bc76641b008cb6f3f6308",
            Map.of(
                "App Quality Insights", "应用质量洞察",
                "Select an issue to see details", "选择一个问题以查看详情"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.vitals.ui.VitalsConnectionSelectorAction",
            "5dcd0a3f88329a354d86076a52387418d78fe062b34f44ef323c78212c98feea",
            Map.of("No apps available", "没有可用的应用"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.vitals.ui.VitalsConnectionSelectorPopup",
            "8dd0a58dcc4771ab59ae68ff10cd5199257a42372bf077d97591ce9d8b834a54",
            Map.of(
                "Suggested apps for this project", "为此项目推荐的应用",
                "No suggested apps", "无推荐应用",
                "Other", "其他",
                "All", "全部",
                "No apps accessible to you", "没有你可以访问的应用"
            ),
            Map.of("\u0001 apps", "\u0001 个应用"),
            5, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.apk.viewer.dex.DexFileViewer$6",
            "ead3212fbcb3c408f8aedf9741b21cda9004a37e170846d9298eb7e8b9fe0599",
            Map.of(
                "This dex file defines ", "此 DEX 文件定义了 ",
                "These dex files define ", "这些 DEX 文件共定义了 ",
                " classes with ", " 个类、",
                " methods, and references ", " 个方法，并引用了 ",
                " methods.", " 个方法。"
            ),
            Map.of("Error parsing dex file: \u0001", "解析 DEX 文件时出错：\u0001"),
            5, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.inspectors.common.ui.dataviewer.IntellijDataViewer$Companion",
            "0ce616b28880640cd8ba073dc7b96626af722f41a29ad026820782d271368017",
            Map.of("No preview available", "暂无可用预览"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.inspectors.common.ui.dataviewer.IntellijImageDataViewer$1$1",
            "4a50035f8135c43508696821223f31f01af3005f15a9a031d21ed94b3923a47c",
            Map.of("No preview available", "暂无可用预览"),
            Map.of("Dimension: \u0001 x \u0001", "尺寸：\u0001 x \u0001"),
            1, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.assistant.view.TutorialCard$FooterNav",
            "d7b80034299ded208e0aab0a15cf1540e9cb6ae4e581aeb56eb7d7eb38494312",
            Map.of(),
            Map.of("Back to \u0001", "返回 \u0001"),
            0, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.assistant.view.TutorialCard$StepByStepFooter",
            "3c94ef38ab656217133c1c4b715f9f86835a776e6d8511a0d7c2509c5b6ca1ae",
            Map.of(
                "Previous", "上一步",
                "Next", "下一步",
                "Finish", "完成"
            ),
            4
        );
        BytecodePatcher.report(LOG, "Android tool windows, insights, banners, and notifications", count, 80);
    }
}
