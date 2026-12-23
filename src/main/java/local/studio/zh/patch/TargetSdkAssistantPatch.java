package local.studio.zh.patch;

import com.intellij.openapi.diagnostic.Logger;
import com.intellij.util.lang.UrlClassLoader;
import java.util.Map;

/** Localizes the Android SDK Upgrade Assistant plugin UI and upgrade guides. */
public final class TargetSdkAssistantPatch {
    private static final Logger LOG = Logger.getInstance(TargetSdkAssistantPatch.class);

    private TargetSdkAssistantPatch() {}

    public static void install(UrlClassLoader loader) {
        int count = 0;
        count += BytecodePatcher.patch(
            loader,
            "com.google.targetsdkversionassistant.TargetSDKVersionAssistantBundleCreator$Bundle",
            "d7a5e3163b97d9050e2162ed33a507d91869ac6b47707d503430f2a02c26ffae",
            Map.of(
                "Pick an upgrade path", "选择升级路径",
                "Android SDK Upgrade Assistant", "Android SDK 升级助手",
                "Google Play's target API level requirement", "Google Play 的目标 API 级别要求",
                "Android releases", "Android 版本列表",
                "Tools > Android SDK Upgrade Assistant", "工具 > Android SDK 升级助手"
            ),
            Map.of(
                "\n      Starting August 31, 2025, all apps (except for Wear OS, Android Auto, and Android TV) must target Android 15 (API level 35)\n      or higher in order to be submitted to Google Play for review and remain discoverable by all Google Play users.\n      Wear OS, Android Auto, and Android TV apps must target Android 14 (API level 34) or higher.\n      \u0001\n      This panel describes the major breaking changes and steps required to upgrade \u0001.\n      Configuring your app to target a recent API level ensures that users can benefit from security and performance improvements,\n      while still allowing an app to run on older Android versions (down to the specified \u0001).\n      Learn more about meeting\n      \u0001.\n      For a more comprehensive list of version changes, see the\n      \u0001.\n      \u0001\n      To open this panel again later, select \u0001.\n    ",
                "\n      自 2025 年 8 月 31 日起，所有应用（Wear OS、Android Auto 和 Android TV 除外）都必须以 Android 15（API 级别 35）或更高版本为目标平台，才能提交到 Google Play 进行审核并继续向所有 Google Play 用户展示。\n      Wear OS、Android Auto 和 Android TV 应用必须以 Android 14（API 级别 34）或更高版本为目标平台。\n      \u0001\n      此面板介绍了升级 \u0001 所需的主要破坏性变更和步骤。\n      将应用配置为以较新的 API 级别为目标平台，可确保用户受益于安全性和性能改进，同时仍允许应用在较旧的 Android 版本（最低至指定的 \u0001）上运行。\n      进一步了解如何满足\u0001。\n      如需更完整的版本变更列表，请参阅\u0001。\n      \u0001\n      如需稍后再次打开此面板，请选择 \u0001。\n    "
            ),
            5, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.targetsdkversionassistant.VerifyActionStateManager",
            "59c52935140c3ac552b802022134e3acbd0128234494dea7ff43721d7c388b82",
            Map.of(
                "Step complete!", "步骤已完成！",
                "Something went wrong!", "出现问题！",
                "problems", "个问题",
                "problem", "个问题",
                "were", "",
                "was", ""
            ),
            Map.of(
                "Found \u0001 \u0001 without a location.", "发现 \u0001 \u0001（无具体位置）。",
                "Review the \u0001 \u0001 that \u0001 found:", "请查看发现的 \u0001 \u0001\u0001："
            ),
            7, 2
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.targetsdkversionassistant.compiler.CompilerKt",
            "9fda491eb5b400a477477875f7c1dbf522053f67ae02667146f76583e3c15af9",
            Map.of("Reverify", "重新验证"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.targetsdkversionassistant.plan.Api27",
            "32577ec6d331dd9ad195a0c9783a19db0c3e1ad0fa13038839be2bd967c9bb64",
            Map.of(
                "Update the SDK version", "更新 SDK 版本",
                "Android 8 / API level 26", "Android 8 / API 级别 26",
                "Android 8.1 / API level 27", "Android 8.1 / API 级别 27"
            ),
            Map.of(
                "\n        Once you've finished migrating your code, update \u0001 to 27.\n      ",
                "\n        完成代码迁移后，请将 \u0001 更新为 27。\n      ",
                "\n    Android 8.1 (API level 27) was a minor release that included minimal behavior changes for apps,\n    so you can update your app's \u0001 to 27 and then focus on migrating to Android 9 (API level 28).\n  ",
                "\n    Android 8.1（API 级别 27）是一个次要版本，对应用的行为变更极少，因此你可以直接将应用的 \u0001 更新为 27，然后专注于迁移至 Android 9（API 级别 28）。\n  "
            ),
            3, 2
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.targetsdkversionassistant.plan.Api28",
            "5380a38fd6e56fa4e4ceb205e1c9f099d349b18bd05ed54b1bd2b0ec9dd71b27",
            Map.ofEntries(
                Map.entry("foreground services", "前台服务"),
                Map.entry("normal permission", "普通权限"),
                Map.entry("Android Application Sandbox", "Android 应用沙盒"),
                Map.entry("private data", "私有数据"),
                Map.entry("content provider", "内容提供程序"),
                Map.entry("Foreground services", "前台服务"),
                Map.entry("Per-app SELinux domains", "每个应用独立的 SELinux 域"),
                Map.entry("Build serial number deprecation", "构建序列号已弃用"),
                Map.entry("complete set of changes", "完整变更列表"),
                Map.entry("Remember to check for other changes", "记得检查其他变更"),
                Map.entry("Update the SDK version", "更新 SDK 版本"),
                Map.entry("Android 8.1 / API level 27", "Android 8.1 / API 级别 27"),
                Map.entry("Android 9 / API level 28", "Android 9 / API 级别 28"),
                Map.entry("documentation", "文档")
            ),
            Map.of(
                "\n          If your app uses\n          \u0001, request the\n          \u0001 permission. \u0001 is a\n          \u0001, so the system automatically grants it to the requesting app.\n          \u0001\n          When testing your app, you can expect the system to throw a\n          \u0001 if your app attempts to use foreground services without requesting the \u0001 permission.\n        ",
                "\n          如果你的应用使用\u0001，请请求 \u0001 权限。\u0001 属于\u0001，因此系统会自动将其授予请求应用。\n          \u0001\n          测试应用时，如果应用未请求 \u0001 权限就尝试使用前台服务，系统会抛出 \u0001。\n        ",
                "\n          Apps can't share data with other apps using world-accessible Unix permissions.\n          This change improves the integrity of the\n          \u0001, particularly the requirement that an app's\n          \u0001 is accessible only by that app.\n          \u0001\n          To share files with other apps, use a\n          \u0001.\n        ",
                "\n          应用无法再使用全局可访问的 Unix 权限与其他应用共享数据。\n          此变更增强了\u0001的完整性，特别是确保应用的\u0001仅可由该应用自身访问。\n          \u0001\n          如需与其他应用共享文件，请使用\u0001。\n        ",
                "\n          \u0001 is now always set to \u0001 to protect users' privacy.\n          \u0001\n          If your app needs to access a device's hardware serial number, you should instead request the\n          \u0001 permission, then call\n          \u0001.\n        ",
                "\n          为保护用户隐私，\u0001 现始终设为 \u0001。\n          \u0001\n          如果你的应用需要访问设备的硬件序列号，请改为请求 \u0001 权限，然后调用 \u0001。\n        ",
                "\n        Make sure to review the\n        \u0001.\n      ",
                "\n        请务必查看\u0001。\n      ",
                "\n        Once you've finished migrating your code, update \u0001 to 28.\n      ",
                "\n        完成代码迁移后，请将 \u0001 更新为 28。\n      ",
                "\n    Here are the major steps required to migrate from Android 8.1 (API level 27) to Android 9 (API level 28).\n    \u0001\n    For a complete list of all the changes that affect apps targeting Android 9 (API level 28), see the\n    \u0001.\n  ",
                "\n    以下是从 Android 8.1（API 级别 27）迁移到 Android 9（API 级别 28）所需的主要步骤。\n    \u0001\n    如需查看影响以 Android 9（API 级别 28）为目标平台的应用的完整变更列表，请参阅\u0001。\n  "
            ),
            14, 6
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.targetsdkversionassistant.plan.Api29",
            "7e84c133cb3f39a50304040e2920ce0dd03b411d8e42f9912b669bf4bb480159",
            Map.ofEntries(
                Map.entry("Notifications with a full-screen intent", "带有全屏 Intent 的通知"),
                Map.entry("Multi-resume support", "多恢复（Multi-resume）支持"),
                Map.entry("Multi-window support", "多窗口支持"),
                Map.entry("Scoped storage enabled by default", "默认启用分区存储"),
                Map.entry("Permission to access background location", "后台位置信息访问权限"),
                Map.entry("Permission to access non-resettable identifier", "访问不可重置设备标识符的权限"),
                Map.entry("Permission to access physical activity information", "访问身体活动信息的权限"),
                Map.entry("Some telephony, Bluetooth, Wi-Fi APIs require FINE location permission", "部分电话、蓝牙和 Wi-Fi API 需要精确位置权限"),
                Map.entry("Restriction on enabling and disabling Wi-Fi", "启用和停用 Wi-Fi 的限制"),
                Map.entry("Restrictions on access to Wi-Fi networks", "访问 Wi-Fi 网络的限制"),
                Map.entry("complete set of changes", "完整变更列表"),
                Map.entry("Remember to check for other changes", "记得检查其他变更"),
                Map.entry("Update the SDK version", "更新 SDK 版本"),
                Map.entry("Android 9 / API level 28", "Android 9 / API 级别 28"),
                Map.entry("Android 10 / API level 29", "Android 10 / API 级别 29"),
                Map.entry("changes that affect apps targeting Android 10 (API level 29)", "影响以 Android 10（API 级别 29）为目标平台的应用的变更")
            ),
            Map.of(
                "\n          Make sure to review the\n          \u0001.\n      ",
                "\n          请务必查看\u0001。\n      ",
                "\n          Once you've finished migrating your code, update \u0001 to 29.\n      ",
                "\n          完成代码迁移后，请将 \u0001 更新为 29。\n      ",
                "\n    Here are the major steps required to migrate from Android 9 (API level 28) to Android 10 (API level 29).\n    \u0001\n    View the complete set of\n    \u0001.\n  ",
                "\n    以下是从 Android 9（API 级别 28）迁移到 Android 10（API 级别 29）所需的主要步骤。\n    \u0001\n    查看完整列表：\u0001。\n  "
            ),
            16, 3
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.targetsdkversionassistant.plan.Api30",
            "23d5ffbbfd6a4f4ea92ff41adca28c451e8eadc2fa1626cb047683fd90ec3984",
            Map.ofEntries(
                Map.entry("Scoped storage", "分区存储"),
                Map.entry("Auto-reset permissions", "权限自动重置"),
                Map.entry("Incremental location requests", "分步请求位置权限"),
                Map.entry("Background location access", "后台位置信息访问"),
                Map.entry("Package visibility", "软件包可见性"),
                Map.entry("No compressed resource.arsc files", "禁止压缩 resources.arsc 文件"),
                Map.entry("Non-SDK interface restriction", "非 SDK 接口限制"),
                Map.entry("complete set of changes", "完整变更列表"),
                Map.entry("Remember to check for other changes", "记得检查其他变更"),
                Map.entry("Update the SDK version", "更新 SDK 版本"),
                Map.entry("Android 10 / API level 29", "Android 10 / API 级别 29"),
                Map.entry("Android 11 / API level 30", "Android 11 / API 级别 30"),
                Map.entry("Behavior Changes", "行为变更")
            ),
            Map.of(
                "\n          Make sure to review the\n          \u0001.\n      ",
                "\n          请务必查看\u0001。\n      ",
                "\n        Once you've finished migrating your code, update \u0001 to 30.\n      ",
                "\n        完成代码迁移后，请将 \u0001 更新为 30。\n      ",
                "\n    Here are the major steps required to migrate from Android 10 (API level 29) to Android 11 (API level 30).\n    \u0001\n    For the complete list of changes introduced in Android 11 (API level 30), see the\n    \u0001 page.\n  ",
                "\n    以下是从 Android 10（API 级别 29）迁移到 Android 11（API 级别 30）所需的主要步骤。\n    \u0001\n    如需查看 Android 11（API 级别 30）引入的完整变更列表，请参阅\u0001页面。\n  "
            ),
            13, 3
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.targetsdkversionassistant.plan.Api31",
            "f9084f5d748fd2d4a817d75f454e101fb443c7c01207535b34e1818f5679f3ea",
            Map.ofEntries(
                Map.entry("Bluetooth", "蓝牙"),
                Map.entry("Location", "位置信息"),
                Map.entry("Intent filters", "Intent 过滤器"),
                Map.entry("Hibernation", "应用休眠"),
                Map.entry("Pending intent mutability", "PendingIntent 可变性"),
                Map.entry("Custom notifications", "自定义通知"),
                Map.entry("Android App Links verification changes", "Android 应用链接验证变更"),
                Map.entry("Foreground service launch restrictions", "前台服务启动限制"),
                Map.entry("Notification trampoline restrictions", "通知蹦床限制"),
                Map.entry("complete set of changes", "完整变更列表"),
                Map.entry("Remember to check for other changes", "记得检查其他变更"),
                Map.entry("Update the SDK version", "更新 SDK 版本"),
                Map.entry("Android 11 / API level 30", "Android 11 / API 级别 30"),
                Map.entry("Android 12 / API level 31", "Android 12 / API 级别 31"),
                Map.entry("changes that affect apps targeting Android 12 (API level 31)", "影响以 Android 12（API 级别 31）为目标平台的应用的变更")
            ),
            Map.of(
                "\n          Make sure to review the\n          \u0001.\n          ",
                "\n          请务必查看\u0001。\n          ",
                "\n        Once you've finished migrating your code, update \u0001 to 31.\n      ",
                "\n        完成代码迁移后，请将 \u0001 更新为 31。\n      ",
                "\n    Here are the major steps required to migrate from Android 11 (API level 30) to Android 12 (API level 31).\n    \u0001\n    View the complete set of\n    \u0001.\n  ",
                "\n    以下是从 Android 11（API 级别 30）迁移到 Android 12（API 级别 31）所需的主要步骤。\n    \u0001\n    查看完整列表：\u0001。\n  "
            ),
            17, 3
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.targetsdkversionassistant.plan.Api32",
            "261c215ff81f50090881b2fd7d431f181b75da631b2baf7fa10704eaf9a3ed8e",
            Map.of(
                "Update the SDK version", "更新 SDK 版本",
                "Android 12 / API level 31", "Android 12 / API 级别 31",
                "Android 12L / API level 32", "Android 12L / API 级别 32",
                "12L features and changes", "12L 功能与变更"
            ),
            Map.of(
                "\n        Once you've finished migrating your code, update \u0001 to 32.\n      ",
                "\n        完成代码迁移后，请将 \u0001 更新为 32。\n      ",
                "\n    Android 12L (API level 32) is a minor release that makes Android 12 even better on large screens.\n    There are no breaking changes, but you should review the\n    \u0001 and test that your app works well on large screens.\n    Then update your app's\n    \u0001 to 32.\n  ",
                "\n    Android 12L（API 级别 32）是一个次要版本，进一步提升了 Android 12 在大屏幕设备上的体验。\n    此版本没有破坏性变更，但建议查看\u0001并测试应用在大屏幕上的表现，然后将应用的 \u0001 更新为 32。\n  "
            ),
            4, 2
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.targetsdkversionassistant.plan.Api33",
            "ca67c3cc75b86f0133782556fe4a290cbf059924f3254dcc392328a8037553f6",
            Map.ofEntries(
                Map.entry("Permission for notifications", "通知权限"),
                Map.entry("Permission for nearby Wi-Fi devices", "附近 Wi-Fi 设备权限"),
                Map.entry("Granular media permissions", "细化媒体权限"),
                Map.entry("Permission for body sensors in the background", "后台人体传感器权限"),
                Map.entry("Battery resource utilization", "电池资源使用"),
                Map.entry("Media controls derived from PlaybackState", "基于 PlaybackState 的媒体控件"),
                Map.entry("Automatic WebView content theming", "WebView 内容自动主题适配"),
                Map.entry("Permission for advertising ID", "广告 ID 权限"),
                Map.entry("Non-SDK restrictions", "非 SDK 接口限制"),
                Map.entry("Schedule exact alarms are denied by default", "默认拒绝精确闹钟权限"),
                Map.entry("complete set of changes", "完整变更列表"),
                Map.entry("Remember to check for other changes", "记得检查其他变更"),
                Map.entry("Update the SDK version", "更新 SDK 版本"),
                Map.entry("Android 12L / API level 32", "Android 12L / API 级别 32"),
                Map.entry("Android 13 / API level 33", "Android 13 / API 级别 33"),
                Map.entry("behavior changes page", "行为变更页面")
            ),
            Map.of(
                "\n        Make sure to review the\n        \u0001.\n      ",
                "\n        请务必查看\u0001。\n      ",
                "\n        Once you've finished migrating your code, update \u0001 to 33.\n      ",
                "\n        完成代码迁移后，请将 \u0001 更新为 33。\n      ",
                "\n    Here are the major steps required to migrate from\n    Android 12L (API level 32) to Android 13 (API level 33).\n    \u0001\n    For the complete list of changes introduced in Android 13 (API level 33), see the\n    \u0001.\n  ",
                "\n    以下是从 Android 12L（API 级别 32）迁移到 Android 13（API 级别 33）所需的主要步骤。\n    \u0001\n    如需查看 Android 13（API 级别 33）引入的完整变更列表，请参阅\u0001。\n  "
            ),
            17, 3
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.targetsdkversionassistant.plan.Api34",
            "292114ae208e37212ebca79e2a96331d77997084d94556ad0bb817ca49c65a75",
            Map.ofEntries(
                Map.entry("OpenJDK 17 updates", "OpenJDK 17 更新"),
                Map.entry("OpenJDK 17 updates: Changes to regular expressions", "OpenJDK 17 更新：正则表达式变更"),
                Map.entry("OpenJDK 17 updates: UUID handling", "OpenJDK 17 更新：UUID 处理"),
                Map.entry("OpenJDK 17 updates: ProGuard issues", "OpenJDK 17 更新：ProGuard 问题"),
                Map.entry("Reminder: Schedule exact alarms are denied by default", "提醒：默认拒绝精确闹钟权限"),
                Map.entry("Foreground service types are required", "必须声明前台服务类型"),
                Map.entry("Restrictions to implicit and pending intents", "隐式 Intent 与 PendingIntent 限制"),
                Map.entry("Runtime-registered broadcasts receivers must specify export behavior", "运行时注册的广播接收器必须指定导出行为"),
                Map.entry("Safer dynamic code loading", "更安全的动态代码加载"),
                Map.entry("Zip path traversal", "Zip 路径遍历防护"),
                Map.entry("Additional restrictions on starting activities from the background", "后台启动 Activity 的新增限制"),
                Map.entry("Grant partial access to photos and videos", "授予照片和视频的部分访问权限"),
                Map.entry("complete set of changes", "完整变更列表"),
                Map.entry("Remember to check for other changes", "记得检查其他变更"),
                Map.entry("Update the SDK version", "更新 SDK 版本"),
                Map.entry("Android 13 / API level 33", "Android 13 / API 级别 33"),
                Map.entry("Android 14 / API level 34", "Android 14 / API 级别 34"),
                Map.entry("Android 14 behavior changes", "Android 14 行为变更")
            ),
            Map.of(
                "\n          Make sure to review the\n          \u0001.\n        ",
                "\n          请务必查看\u0001。\n        ",
                "\n          Once you've finished migrating your code, update \u0001 to 34.\n        ",
                "\n          完成代码迁移后，请将 \u0001 更新为 34。\n        ",
                "\n    Here are the major steps required to migrate from Android 13 (API level 33) to Android 14 (API level 34).\n    \u0001\n    For the complete list of changes introduced in Android 14 (API level 34), see the\n    \u0001.\n  ",
                "\n    以下是从 Android 13（API 级别 33）迁移到 Android 14（API 级别 34）所需的主要步骤。\n    \u0001\n    如需查看 Android 14（API 级别 34）引入的完整变更列表，请参阅\u0001。\n  "
            ),
            19, 3
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.targetsdkversionassistant.plan.Api35",
            "7da28ccaaa70aa312ca1d27b2fd034679e8c3a501b8a3471e0671adbd2346df8",
            Map.ofEntries(
                Map.entry("Gesture handle navigation bar", "手势操作栏导航栏"),
                Map.entry("Transparent by default.", "默认透明。"),
                Map.entry(
                    "Bottom offset is disabled so content draws behind the system navigation bar unless insets are applied.",
                    "已停用底部偏移，因此除非应用边衬区（insets），否则内容会绘制在系统导航栏后方。"
                ),
                Map.entry("3 button navigation", "三按钮导航"),
                Map.entry(
                    "Opacity set to 80% by default, with color possibly matching the window background.",
                    "默认不透明度为 80%，颜色可能与窗口背景匹配。"
                ),
                Map.entry(
                    "Bottom offset disabled so content draws behind the system navigation bar unless insets are applied.",
                    "已停用底部偏移，因此除非应用边衬区（insets），否则内容会绘制在系统导航栏后方。"
                ),
                Map.entry("Status bar", "状态栏"),
                Map.entry(
                    "The top offset is disabled so content draws behind the status bar unless insets are applied.",
                    "已停用顶部偏移，因此除非应用边衬区（insets），否则内容会绘制在状态栏后方。"
                ),
                Map.entry("Display cutout", "屏幕刘海/挖孔区域"),
                Map.entry(
                    "An app that targets Android 14 and is not edge-to-edge on an Android 15 device",
                    "以 Android 14 为目标平台且在 Android 15 设备上未启用全屏无边框显示的应用"
                ),
                Map.entry(
                    "An app that targets Android 15 (API level 35) and is edge-to-edge on an Android 15 device.\nHowever, many elements are now hidden by the status bar, 3-button navigation bar,\nor display cutout due to the Android 15 edge-to-edge enforcements.\nHidden UI includes the Material 2 top app bar, floating action buttons, and list items.",
                    "以 Android 15（API 级别 35）为目标平台且在 Android 15 设备上启用了全屏无边框显示的应用。\n但是，由于 Android 15 强制启用全屏无边框显示，许多界面元素现在被状态栏、三按钮导航栏或刘海区域遮挡。\n被遮挡的界面包括 Material 2 顶部应用栏、悬浮操作按钮和列表项。"
                ),
                Map.entry(
                    "An app that targets Android 15 (API level 35), is edge to edge on an Android 15 device\nand applies insets so that UI is not hidden.",
                    "以 Android 15（API 级别 35）为目标平台、在 Android 15 设备上启用全屏无边框显示并应用了边衬区（insets）以防止界面被遮挡的应用。"
                ),
                Map.entry("What to check if your app is already edge-to-edge", "如果应用已支持全屏无边框显示，需要检查的内容"),
                Map.entry("edge-to-edge", "全屏无边框显示（edge-to-edge）"),
                Map.entry("Onboarding or sign-in screens", "新手引导或登录界面"),
                Map.entry("Settings pages", "设置页面"),
                Map.entry("What to check if you app is not already edge-to-edge", "如果应用尚未支持全屏无边框显示，需要检查的内容"),
                Map.entry("not", "不"),
                Map.entry("Scaffold padding values", "Scaffold 内边距值"),
                Map.entry("What to check if your app must offer custom background protection", "如果应用必须提供自定义背景保护，需要检查的内容"),
                Map.entry("Additional edge-to-edge resources", "其他全屏无边框显示资源"),
                Map.entry("Edge to Edge Views", "Views 全屏无边框显示"),
                Map.entry("Edge to Edge Compose", "Compose 全屏无边框显示"),
                Map.entry("Deprecated APIs", "已弃用的 API"),
                Map.entry("alternative API", "替代 API"),
                Map.entry("unless", "除非"),
                Map.entry("Changes to foreground service types for Android 15: Media processing", "Android 15 前台服务类型变更：媒体处理"),
                Map.entry("Testing", "测试"),
                Map.entry("exemptions from background start restrictions", "后台启动限制的豁免条件"),
                Map.entry("Collision with other methods in Java", "与 Java 中其他方法的冲突"),
                Map.entry("Example error 2:", "示例错误 2："),
                Map.entry("Example error 3:", "示例错误 3："),
                Map.entry(
                    "To fix these build errors,\nthe class implementing these interfaces should override the method with a compatible return type.\nFor example:",
                    "要修复这些构建错误，实现这些接口的类应使用兼容的返回类型重写该方法。\n例如："
                ),
                Map.entry(
                    "Android 15 protects users from malicious apps and gives them more control over their devices by adding\nchanges that prevent malicious background apps from bringing other apps to the foreground,\nelevating their privileges, and abusing user interaction.\nBackground activity launches have been restricted since Android 10 (API level 29).",
                    "Android 15 通过引入多项变更保护用户免受恶意应用侵害并赋予用户更高的设备控制权，防止恶意后台应用将其他应用带到前台、提升自身权限以及滥用用户交互。\n自 Android 10（API 级别 29）起，后台启动 Activity 便已受到限制。"
                ),
                Map.entry(
                    "Block apps that don't match the top UID on the stack from launching activities",
                    "阻止与任务栈顶部 UID 不匹配的应用启动 Activity"
                ),
                Map.entry("The app performing the launch targets Android 15.", "执行启动操作的应用以 Android 15 为目标平台。"),
                Map.entry("The app on top of the task stack targets Android 15.", "位于任务栈顶部的应用以 Android 15 为目标平台。"),
                Map.entry("Any visible activity has opted in to the new protections", "任意可见 Activity 已选择启用新的保护措施"),
                Map.entry("block background activity launches", "阻止后台启动 Activity"),
                Map.entry("Other changes", "其他变更"),
                Map.entry("Control how the top activity of a task stack can finish its task", "控制任务栈顶部 Activity 结束任务的方式"),
                Map.entry("Prevent launching arbitrary activities from other apps into your own task", "防止将其他应用的任意 Activity 启动到你自己的任务中"),
                Map.entry(
                    "Block non-visible windows from being considered for background activity launches",
                    "禁止将不可见窗口纳入后台启动 Activity 的判定依据"
                ),
                Map.entry("Strict Mode", "严格模式（StrictMode）"),
                Map.entry("Window inset changes: edge-to-edge enforcement", "窗口边衬区变更：强制全屏无边框显示（Edge-to-Edge）"),
                Map.entry("Window inset changes: stable configuration", "窗口边衬区变更：稳定配置"),
                Map.entry(
                    "Standard layout for English text in a cursive font.\nSome of the letters are clipped.\nHere is the corresponding XML:",
                    "使用手写体（cursive）字体的英文文本标准布局。\n部分字母被裁剪。\n以下是对应的 XML："
                ),
                Map.entry(
                    "Layout for the same English text with additional width and padding.\nHere is the corresponding XML:",
                    "为相同英文文本添加额外宽度和内边距后的布局。\n以下是对应的 XML："
                ),
                Map.entry(
                    "Standard layout for Thai text.\nSome of the letters are clipped.\nHere is the corresponding XML:",
                    "泰语文本的标准布局。\n部分字符被裁剪。\n以下是对应的 XML："
                ),
                Map.entry(
                    "Layout for the same Thai text with additional width and padding.\nHere is the corresponding XML:",
                    "为相同泰语文本添加额外宽度和内边距后的布局。\n以下是对应的 XML："
                ),
                Map.entry("request audio focus", "请求音频焦点"),
                Map.entry("Manage audio focus", "管理音频焦点"),
                Map.entry("Data sync foreground service timeout behavior", "数据同步前台服务超时行为"),
                Map.entry("Restrictions on BOOT_COMPLETED broadcast receivers", "BOOT_COMPLETED 广播接收器限制"),
                Map.entry("Restrictions while holding the SYSTEM_ALERT_WINDOW permission", "持有 SYSTEM_ALERT_WINDOW 权限时的限制"),
                Map.entry("Changes to when apps can modify the global state of Do Not Disturb mode", "修改勿扰模式全局状态的限制变更"),
                Map.entry("OpenJDK API: Changes to string formatting APIs", "OpenJDK API：字符串格式化 API 变更"),
                Map.entry("OpenJDK API: Changes to component type of Arrays.asList(...).toArray()", "OpenJDK API：Arrays.asList(...).toArray() 组件类型变更"),
                Map.entry("OpenJDK API: Changes to language code handling", "OpenJDK API：语言代码处理变更"),
                Map.entry("OpenJDK API: Changes to random int sequences", "OpenJDK API：随机整数序列变更"),
                Map.entry("OpenJDK API: SequencedCollection collisions", "OpenJDK API：SequencedCollection 冲突"),
                Map.entry("Secured background activity launches", "后台启动 Activity 安全加固"),
                Map.entry("Safer intents", "更安全的 Intent"),
                Map.entry("elegantTextHeight attribute defaults to true", "elegantTextHeight 属性默认值为 true"),
                Map.entry("TextView width changes for complex letter shapes", "复杂字形下的 TextView 宽度变更"),
                Map.entry("Locale-aware default line height for EditText", "EditText 支持区域设置感知的默认行高"),
                Map.entry("Restrictions on requesting audio focus", "请求音频焦点的限制"),
                Map.entry("complete set of changes", "完整变更列表"),
                Map.entry("Remember to check for other changes", "记得检查其他变更"),
                Map.entry("Update the SDK version", "更新 SDK 版本"),
                Map.entry("Android 14 / API level 34", "Android 14 / API 级别 34"),
                Map.entry("Android 15 / API level 35", "Android 15 / API 级别 35"),
                Map.entry("Android 15 behavior changes", "Android 15 行为变更")
            ),
            Map.ofEntries(
                Map.entry(
                    "\n                      \u0001 and\n                      \u0001 are\n                      deprecated and don't affect gesture navigation.\n                    ",
                    "\n                      \u0001 和 \u0001 已弃用，且不影响手势导航。\n                    "
                ),
                Map.entry(
                    "\n                      \u0001 and\n                      \u0001 continue\n                      to have no effect on gesture navigation.\n                    ",
                    "\n                      \u0001 和 \u0001 继续对手势导航不产生影响。\n                    "
                ),
                Map.entry(
                    "\n                      \u0001 and\n                      \u0001 are set to match the window background by default.\n                      The window background must be a color drawable for this default to apply.\n                      This API is deprecated but continues to affect 3-button navigation.\n                    ",
                    "\n                      \u0001 和 \u0001 默认设为与窗口背景匹配。窗口背景必须是颜色 Drawable 才能应用此默认值。此 API 已弃用，但仍会影响三按钮导航。\n                    "
                ),
                Map.entry(
                    "\n                      \u0001 and\n                      \u0001 is true by default,\n                      which adds an 80% opaque background across 3-button navigation.\n                    ",
                    "\n                      \u0001 和 \u0001 默认为 true，这会为三按钮导航添加 80% 不透明度的背景。\n                    "
                ),
                Map.entry(
                    "\n                      \u0001 and\n                      \u0001 are\n                      deprecated and have no effect on Android 15.\n                    ",
                    "\n                      \u0001 和 \u0001 已弃用，在 Android 15 上不再生效。\n                    "
                ),
                Map.entry(
                    "\n                      \u0001 and\n                      \u0001 are\n                      deprecated but still have an effect on Android 15.\n                    ",
                    "\n                      \u0001 和 \u0001 已弃用，但在 Android 15 上仍然生效。\n                    "
                ),
                Map.entry(
                    "\n                      \u0001 of non-floating windows must be\n                      \u0001.\n                      \u0001, \u0001, and \u0001\n                      are interpreted as \u0001\n                      so that users don't see a black bar caused by the display cutout and appear edge-to-edge.\n                    ",
                    "\n                      非浮动窗口的 \u0001 必须为 \u0001。\u0001、\u0001 和 \u0001 会被解释为 \u0001，以确保用户不会看到因屏幕刘海产生的黑条并实现全屏无边框显示。\n                    "
                ),
                Map.entry(
                    "\n              Apps are edge-to-edge by default on devices running Android 15\n              if the app is targeting Android 15 (API level 35).\n              \u0001\n              If your app is not already edge-to-edge, portions of your app may be obscured and you must handle insets.\n              Depending on the app, this work may or may not be significant.\n              The Material 3 \u0001 component can reduce the work required\n              to be compatible with the Android 15 edge-to-edge enforcement.\n              \u0001\n              This is a breaking change that might negatively impact your app's UI. The changes affect the following UI areas:\n              \u0001\n              The following example shows an app before and after targeting Android 15 (API level 35), and before and after applying insets.\n              This example is not comprehensive, this might appear differently on Android Auto.\n            ",
                    "\n              如果应用以 Android 15（API 级别 35）为目标平台，在运行 Android 15 的设备上默认启用全屏无边框显示（edge-to-edge）。\n              \u0001\n              如果应用尚未适配全屏无边框显示，部分界面可能会被遮挡，你必须正确处理边衬区（insets）。根据应用情况，这项适配工作量可能可大可小。Material 3 的 \u0001 组件可减少适配 Android 15 强制全屏无边框显示所需的工作量。\n              \u0001\n              这是一项破坏性变更，可能会对应用界面产生影响，受影响的界面区域包括：\n              \u0001\n              以下示例展示了应用在以 Android 15（API 级别 35）为目标平台前后以及应用边衬区前后的对比效果。此示例并非详尽无遗，在 Android Auto 上可能有所差异。\n            "
                ),
                Map.entry(
                    "\n                  You have a non-floating window, such as an \u0001 that uses\n                  \u0001, \u0001 or \u0001 instead of\n                  \u0001.\n                  If your app crashes on launch, this may be due to your splashscreen.\n                  You can either upgrade the \u0001 dependency to 1.2.0-alpha01 or later, set\n                  \u0001.\n                ",
                    "\n                  应用包含非浮动窗口（例如 \u0001），使用了 \u0001、\u0001 或 \u0001 而非 \u0001。如果应用在启动时崩溃，可能是启动画面（SplashScreen）所致：可将 \u0001 依赖升级到 1.2.0-alpha01 或更高版本，或设置 \u0001。\n                "
                ),
                Map.entry(
                    "\n                  There may be lower traffic screens with occluded UI.\n                  Verify these less visited screens don't have occluded UI.\n                  Lower traffic screens include:\n                  \u0001\n                ",
                    "\n                  访问频率较低的页面可能存在界面被遮挡的情况。请检查这些不常访问的界面是否存在遮挡，包括：\n                  \u0001\n                "
                ),
                Map.entry(
                    "\n                  If your app uses Material 3 Components\n                  (\u0001) in compose, such as\n                  \u0001, \u0001, and \u0001,\n                  these components are likely \u0001 impacted because they automatically handle insets.\n                ",
                    "\n                  如果你的应用在 Compose 中使用 Material 3 组件（\u0001），例如 \u0001、\u0001 和 \u0001，这些组件通常\u0001会受影响，因为它们会自动处理边衬区。\n                "
                ),
                Map.entry(
                    "\n                  If your app is using Material 2 Components\n                  (\u0001) in Compose,\n                  these components don't automatically handle insets.\n                  However, you can get access to the insets and apply them manually. In\n                  \u0001 and\n                  later, use the \u0001 parameter to apply the insets manually for\n                  \u0001,\n                  \u0001,\n                  \u0001, and\n                  \u0001.\n                  Likewise, use the \u0001 parameter for\n                  \u0001.\n                ",
                    "\n                  如果你的应用在 Compose 中使用 Material 2 组件（\u0001），这些组件不会自动处理边衬区，但你可以获取边衬区并手动应用。在 \u0001 及更高版本中，可使用 \u0001 参数为 \u0001、\u0001、\u0001 和 \u0001 手动应用边衬区；同样地，可使用 \u0001 参数为 \u0001 应用边衬区。\n                "
                ),
                Map.entry(
                    "\n                  If your app uses Views and Material Components (\n                  \u0001),\n                  most views-based Material Components such as\n                  \u0001, \u0001,\n                  \u0001, or \u0001,\n                  handle insets and require no additional work. However, you need to add\n                  \u0001 if using \u0001.\n                ",
                    "\n                  如果你的应用使用 Views 和 Material Components（\u0001），大多数基于 View 的 Material 组件（如 \u0001、\u0001、\u0001 或 \u0001）会自动处理边衬区，无需额外工作；但需要添加 \u0001（如果使用 \u0001）。\n                "
                ),
                Map.entry(
                    "\n                  For custom composables, apply the insets manually as padding.\n                  If your content is within a \u0001,\n                  you can consume insets using the \u0001.\n                  Otherwise, apply padding using one of the \u0001.\n                ",
                    "\n                  对于自定义可组合项，请将边衬区手动应用为内边距。如果内容位于 \u0001 内，可使用 \u0001 消费边衬区；否则，请使用某个 \u0001 应用内边距。\n                "
                ),
                Map.entry(
                    "\n                  If your app is using views and \u0001,\n                  \u0001 or custom containers,\n                  apply padding using \u0001.\n                  For \u0001, apply padding using this listener and also add \u0001.\n                ",
                    "\n                  如果你的应用使用 View 以及 \u0001、\u0001 或自定义容器，请使用 \u0001 应用内边距。对于 \u0001，请使用该监听器应用内边距，并同时添加 \u0001。\n                "
                ),
                Map.entry(
                    "\u0001 (for 3 button navigation, with 80% alpha)",
                    "\u0001（用于三按钮导航，80% 不透明度）"
                ),
                Map.entry(
                    "\u0001 (for gesture navigation)",
                    "\u0001（用于手势导航）"
                ),
                Map.entry(
                    "\n              \u0001\n              If your app is already \u0001 and\n              applies insets, you are mostly unimpacted, except in the following scenarios.\n              However, even if you feel you aren't impacted, we recommend you test your app.\n              \u0001\n              \u0001\n              If your app is not already edge-to-edge, you are most likely impacted.\n              In addition to the scenarios for apps that are already edge-to-edge,\n              you should consider the following:\n              \u0001\n              \u0001\n              If your app must offer custom background protection to 3-button navigation or the status bar,\n              your app should place a composable or view behind the system bar using\n              \u0001 to get the 3-button navigation bar height\n              or \u0001.\n              \u0001\n              See the \u0001 and\n              \u0001 guides for additional considerations on applying insets.\n              \u0001\n              The following APIs are deprecated but not disabled:\n              \u0001\n              The following APIs are deprecated and disabled:\n              \u0001\n            ",
                    "\n              \u0001\n              如果你的应用已支持\u0001并正确应用了边衬区，则除以下场景外基本不受影响。即便如此，仍建议对应用进行全面测试。\n              \u0001\n              \u0001\n              如果你的应用尚未支持全屏无边框显示，则很可能会受到影响。除上述场景外，还应考虑以下事项：\n              \u0001\n              \u0001\n              如果你的应用必须为三按钮导航栏或状态栏提供自定义背景保护，应在系统栏后方放置一个可组合项或 View，并使用 \u0001 获取三按钮导航栏高度或使用 \u0001。\n              \u0001\n              请参阅 \u0001 和 \u0001 指南，了解应用边衬区的更多注意事项。\n              \u0001\n              以下 API 已弃用但尚未停用：\n              \u0001\n              以下 API 已弃用且已停用：\n              \u0001\n            "
                ),
                Map.entry(
                    "\u0001 and \u0001 sizes no longer exclude the system bars.",
                    "\u0001 和 \u0001 尺寸不再排除系统栏。"
                ),
                Map.entry(
                    "\u0001 is indirectly affected by changes to \u0001 and \u0001.",
                    "\u0001 会间接受到 \u0001 和 \u0001 变更的影响。"
                ),
                Map.entry(
                    "\u0001 is indirectly affected by changes to \u0001 and \u0001 on close-to-square devices.",
                    "在接近正方形屏幕的设备上，\u0001 会间接受到 \u0001 和 \u0001 变更的影响。"
                ),
                Map.entry(
                    "\u0001 is indirectly affected by the changes in \u0001. This was deprecated beginning in API level 30.",
                    "\u0001 会间接受到 \u0001 变更的影响。该方法自 API 级别 30 起已弃用。"
                ),
                Map.entry(
                    "\u0001 has already worked like this since API level 33.",
                    "\u0001 自 API 级别 33 起即已采用此行为。"
                ),
                Map.entry(
                    "\n              If your app targets Android 15 (API level 35) or higher, \u0001 no longer excludes the system bars.\n              If you use the screen size in the \u0001 class for layout calculation,\n              you should replace it with better alternatives like an appropriate \u0001, \u0001, or \u0001 depending on your need.\n              \u0001\n              \u0001 has been available since API 1. It is typically obtained from \u0001.\n              It provides information like window density, orientation, and sizes.\n              One important characteristic about the window sizes returned from \u0001 is that it previously excluded the system bars.\n              \u0001\n              The configuration size is typically used for resource selection, such as \u0001,\n              and this is still a valid use case. However, using it for layout calculation has always been discouraged.\n              If you do so, you should move away from it now.\n              You should replace the use of \u0001 with something more suitable depending on your use case.\n              \u0001\n              If you use it to calculate the layout, use an appropriate \u0001, such as \u0001 or \u0001.\n              If you use it to determine the height of the system navbar, use \u0001.\n              If you want to know the current size of your app window, use \u0001.\n              \u0001\n              The following list describes the fields affected by this change:\n              \u0001\n            ",
                    "\n              如果你的应用以 Android 15（API 级别 35）或更高版本为目标平台，\u0001 不再排除系统栏。\n              如果你使用 \u0001 类中的屏幕尺寸进行布局计算，应根据需求替换为更合适的方案，如 \u0001、\u0001 或 \u0001。\n              \u0001\n              \u0001 自 API 1 起可用，通常从 \u0001 获取，提供窗口密度、方向和尺寸等信息。\u0001 返回的窗口尺寸过去有一个重要特性：它排除了系统栏。\n              \u0001\n              配置尺寸通常用于资源选择（如 \u0001），这仍是有效用法；但一直以来都不建议用它进行布局计算。如果你这样做过，现在应尽快迁移，根据实际场景替换 \u0001 的用法：\n              \u0001\n              若用于布局计算，请使用合适的 \u0001（例如 \u0001 或 \u0001）。\n              若用于确定系统导航栏高度，请使用 \u0001。\n              若想获取应用窗口的当前尺寸，请使用 \u0001。\n              \u0001\n              以下列表说明了受此变更影响的字段：\n              \u0001\n            "
                ),
                Map.entry("\u0001 foreground service type", "\u0001 前台服务类型"),
                Map.entry(
                    "\n            Android 15 introduces a new timeout behavior to \u0001 for\n            apps targeting Android 15 (API level 35) or higher.\n            This behavior also applies to the new\n            \u0001.\n            This service type is appropriate for operations like transcoding media files.\n            For example, a media app might download an audio file and need to convert it\n            to a different format before playing it. You can use a \u0001 foreground service\n            to make sure the conversion continues even while the app is in the background.\n            \u0001\n            The system permits an app's \u0001 services to run for a total of 6 hours in a\n            24-hour period, after which the system calls the running service's\n            \u0001 method\n            (introduced in Android 15). At this time, the service has a few seconds to call\n            \u0001.\n            When \u0001 is called,\n            the service is no longer considered a foreground service.\n            If the service does not call \u0001,\n            the system throws an internal exception.\n            The exception is logged in \u0001 with the following message:\n            ",
                    "\n            Android 15 为以 Android 15（API 级别 35）或更高版本为目标平台的应用的 \u0001 引入了新的超时行为。\n            此行为同样适用于新增的 \u0001。\n            该服务类型适用于媒体文件转码等操作。例如，媒体应用可能会下载音频文件并在播放前转换为其他格式，此时可使用 \u0001 前台服务以确保应用在后台时转换仍能继续。\n            \u0001\n            系统允许应用的 \u0001 服务在 24 小时内累计运行 6 小时；达到上限后，系统会调用运行中服务的 \u0001 方法（Android 15 新增）。此时服务只有几秒钟时间调用 \u0001。调用 \u0001 后，该服务将不再被视为前台服务。如果服务未调用 \u0001，系统会抛出内部异常，并在 \u0001 中记录以下消息：\n            "
                ),
                Map.entry(
                    "\n                Have your service implement the new\n                \u0001 method. When your app receives the\n                callback, make sure to call \u0001 within a few seconds.\n                (If you don't stop the app right away, the system generates a failure.)\n              ",
                    "\n                让你的服务实现新的 \u0001 方法。当应用收到该回调时，务必在几秒内调用 \u0001（如果不立即停止，系统将触发失败异常）。\n              "
                ),
                Map.entry(
                    "\n                Make sure your app's \u0001 services don't run for more than\n                a total of 6 hours in any 24-hour period (unless the user interacts with the\n                app, resetting the timer).\n              ",
                    "\n                确保应用的 \u0001 服务在任意 24 小时内累计运行时间不超过 6 小时（除非用户与应用交互以重置计时器）。\n              "
                ),
                Map.entry(
                    "\n                Only start \u0001 foreground services as a result of direct\n                user interaction; since your app is in the foreground when the service starts,\n                your service has the full six hours after the app goes to the background.\n              ",
                    "\n                仅在用户直接交互时启动 \u0001 前台服务；由于服务启动时应用处于前台，应用转入后台后服务将拥有完整的 6 小时运行时间。\n              "
                ),
                Map.entry(
                    "\n                Instead of using a \u0001 foreground service, use an \u0001.\n                Instead of using a \u0001 foreground service, use an\n                \u0001 like WorkManager.\n              ",
                    "\n                请勿使用 \u0001 前台服务，改用\u0001。\n                请勿使用 \u0001 前台服务，改用 WorkManager 等\u0001。\n              "
                ),
                Map.entry(
                    "\n            The 6-hour time limit is shared by all of an app's\n            \u0001 foreground services. For example,\n            if an app runs a \u0001 service for four hours,\n            then starts a different \u0001 service,\n            that second service will only be allowed to run for two hours.\n            However, if the user brings the app to the foreground,\n            the timer resets and the app has 6 hours available.\n            \u0001\n            To avoid problems with this behavior change, you can do one or more of the following:\n            \u0001\n            If your app's \u0001 foreground services have run for 6 hours in\n            the last 24, you cannot start another \u0001 foreground service\n            \u0001 the user has brought your app to the foreground (which resets\n            the timer). If you try to start another \u0001 foreground service,\n            the system throws\n            \u0001 with an error message like\n            \"Time limit already exhausted for foreground service type dataSync\".\n            \u0001\n            For more information about the \u0001 service type, see\n            \u0001.\n            \u0001\n            To test your app's behavior,\n            you can enable data sync timeouts even if your app is not targeting Android 15\n            (as long as the app is running on an Android 15 device).\n            To enable timeouts, run the following \u0001 command:\n          ",
                    "\n            6 小时时长限制由应用的所有 \u0001 前台服务共享。例如，如果应用运行一个 \u0001 服务 4 小时后再启动另一个 \u0001 服务，则第二个服务只能再运行 2 小时。不过，只要用户将应用带回前台，计时器便会重置，应用将重新获得 6 小时配额。\n            \u0001\n            为避免受此行为变更影响，可以采取以下一项或多项措施：\n            \u0001\n            如果应用的 \u0001 前台服务在过去 24 小时内已运行满 6 小时，你将无法启动另一个 \u0001 前台服务，\u0001用户将应用带回前台（从而重置计时器）。如果尝试启动另一个 \u0001 前台服务，系统会抛出 \u0001，错误信息类似“Time limit already exhausted for foreground service type dataSync”。\n            \u0001\n            有关 \u0001 服务类型的更多信息，请参阅\u0001。\n            \u0001\n            如需测试应用行为，即使应用尚未以 Android 15 为目标平台（只要运行在 Android 15 设备上），也可启用数据同步超时限制。请运行以下 \u0001 命令启用超时：\n          "
                ),
                Map.entry(
                    "\n              You can also adjust the timeout period,\n              to make it easier to test how your app behaves when the limit is reached.\n              To set a new \u0001 timeout period, run the following \u0001 command:\n            ",
                    "\n              你还可以调整超时时长，以便更轻松地测试达到上限时应用的行为。要设置新的 \u0001 超时时长，请运行以下 \u0001 命令：\n            "
                ),
                Map.entry(
                    "\n              To set a new \u0001 timeout period, run the following \u0001 command:\n            ",
                    "\n              要设置新的 \u0001 超时时长，请运行以下 \u0001 命令：\n            "
                ),
                Map.entry(
                    "\n            There are new restrictions on \u0001 broadcast receivers launching foreground services.\n            \u0001 receivers are \u0001 allowed to launch the following types of foreground services:\n            \u0001\n            If a \u0001 receiver tries to launch any of those types of foreground services,\n            the system throws \u0001.\n            \u0001\n            To test your app's behavior,\n            you can enable these new restrictions even if your app is not targeting Android 15\n            (as long as the app is running on an Android 15 device).\n            Run the following \u0001 command:\n          ",
                    "\n            针对 \u0001 广播接收器启动前台服务引入了新的限制。\u0001 接收器\u0001允许启动以下类型的前台服务：\n            \u0001\n            如果 \u0001 接收器尝试启动上述任意类型的前台服务，系统会抛出 \u0001。\n            \u0001\n            如需测试应用行为，即使应用尚未以 Android 15 为目标平台（只要运行在 Android 15 设备上），也可启用这些新限制。请运行以下 \u0001 命令：\n          "
                ),
                Map.entry(
                    "To send a \u0001 broadcast without restarting the device, run the following \u0001 command:",
                    "如需在不重启设备的情况下发送 \u0001 广播，请运行以下 \u0001 命令："
                ),
                Map.entry(
                    "\n            Previously, if an app held the \u0001 permission, it could launch a foreground service even\n            if the app was currently in the background (as discussed in \u0001).\n            \u0001\n            If an app targets Android 15, this exemption is now narrower. The app now needs to have the \u0001 permission\n            and also have a visible overlay window. That is, the app needs to first launch a \u0001 window\n            and the window needs to be visible before you start a foreground service.\n            \u0001\n            If your app attempts to start a foreground service from the background without meeting these new requirements\n            (and it does not have some other exemption), the system throws \u0001.\n            \u0001\n            If your app declares the \u0001 permission and launches foreground services from the background,\n            it may be affected by this change. If your app gets a \u0001,\n            check your app's order of operations and make sure your app already has an active overlay window\n            before it attempts to start a foreground service from the background. You can check if your overlay window\n            is currently visible by calling \u0001, or you can override \u0001 to get notified whenever the visibility changes.\n            \u0001\n            To test your app's behavior,\n            you can enable these new restrictions even if your app is not targeting Android 15\n            (as long as the app is running on an Android 15 device).\n            To enable these new restrictions on starting foreground services from the background,\n            run the following \u0001 command:\n          ",
                    "\n            此前，只要应用持有 \u0001 权限，即使处于后台也可以启动前台服务（详见\u0001）。\n            \u0001\n            对于以 Android 15 为目标平台的应用，此豁免范围现已收窄：应用不仅需要 \u0001 权限，还必须拥有可见的悬浮窗口，即必须在启动前台服务之前先启动一个可见的 \u0001 窗口。\n            \u0001\n            如果应用未满足这些新要求（且没有其他豁免）便尝试从后台启动前台服务，系统会抛出 \u0001。\n            \u0001\n            如果你的应用声明了 \u0001 权限并从后台启动前台服务，可能会受此变更影响。若遇到 \u0001，请检查操作顺序，确保从后台启动前台服务前已有处于活动状态的悬浮窗口。可调用 \u0001 检查悬浮窗口当前是否可见，或重写 \u0001 以在可见性变化时收到通知。\n            \u0001\n            如需测试应用行为，即使应用尚未以 Android 15 为目标平台（只要运行在 Android 15 设备上），也可启用这些后台启动前台服务的新限制。请运行以下 \u0001 命令：\n          "
                ),
                Map.entry(
                    "\n            Apps that target Android 15 (API level 35) and higher can no longer change the global state\n            or policy of Do Not Disturb (DND) on a device\n            (either by modifying user settings, or turning off DND mode). Instead, apps must contribute an \u0001,\n            which the system combines into a global policy with the existing most-restrictive-policy-wins scheme.\n            Calls to existing APIs that previously affected global state (\u0001, \u0001)\n            result in the creation or update of an implicit \u0001,\n            which is toggled on and off depending on the call-cycle of those API calls.\n            \u0001\n            Note that this change only affects observable behavior if the app is calling\n            \u0001 and expects that call to deactivate\n            an \u0001 that was previously activated by their owners.\n          ",
                    "\n            以 Android 15（API 级别 35）及更高版本为目标平台的应用无法再更改设备上的勿扰模式（DND）全局状态或策略（无论是修改用户设置还是关闭勿扰模式）。相反，应用必须提交一个 \u0001，系统会按现有的“最严格策略优先”机制将其合并到全局策略中。调用之前会影响全局状态的现有 API（\u0001、\u0001）现在会创建或更新一个隐式 \u0001，并根据这些 API 的调用周期进行开启或关闭。\n            \u0001\n            请注意，仅当应用调用 \u0001 并期望借此停用先前由其所有者激活的 \u0001 时，此变更才会影响可见行为。\n          "
                ),
                Map.entry(
                    "\n            Validation of argument index, flags, width, and precision are now more strict\n            when using the following \u0001 and \u0001 APIs:\n            \u0001\n            For example, the following exception is thrown when an argument index of 0 is used (\u0001 in the format string):\n          ",
                    "\n            使用以下 \u0001 和 \u0001 API 时，对参数索引、标志、宽度和精度的验证现已更加严格：\n            \u0001\n            例如，当参数索引使用 0（格式字符串中的 \u0001）时，会抛出以下异常：\n          "
                ),
                Map.entry(
                    "In this case, the issue can be fixed by using an argument index of 1 (\u0001 in the format string).",
                    "在这种情况下，将参数索引改为 1（格式字符串中的 \u0001）即可修复此问题。"
                ),
                Map.entry(
                    "\n            When using \u0001,\n            the component type of the resulting array is now an \u0001—not the type of the underlying array's elements.\n            So the following code throws a \u0001:\n          ",
                    "\n            使用 \u0001 时，结果数组的组件类型现在是 \u0001，而不再是底层数组元素的类型。因此以下代码会抛出 \u0001：\n          "
                ),
                Map.entry(
                    "For this case, to preserve \u0001 as the component type in the resulting array, you could use \u0001 instead:",
                    "在这种情况下，若需在结果数组中保留 \u0001 作为组件类型，可以改用 \u0001："
                ),
                Map.entry(
                    "\n            When using the \u0001 API, language codes for Hebrew, Yiddish, and Indonesian are no longer converted to their\n            obsolete forms (Hebrew: \u0001, Yiddish: \u0001, and Indonesian: \u0001).\n            When specifying the language code for one of these locales, use the codes from ISO 639-1\n            instead (Hebrew: \u0001, Yiddish: \u0001, and Indonesian: \u0001).\n          ",
                    "\n            使用 \u0001 API 时，希伯来语、意第绪语和印度尼西亚语的语言代码不再转换为已过时的形式（希伯来语：\u0001，意第绪语：\u0001，印度尼西亚语：\u0001）。为这些区域设置指定语言代码时，请改用 ISO 639-1 代码（希伯来语：\u0001，意第绪语：\u0001，印度尼西亚语：\u0001）。\n          "
                ),
                Map.entry(
                    "\n            Following the changes made in \u0001,\n            the following \u0001 methods now return a different sequence of numbers than the \u0001 methods do:\n            \u0001\n            Generally, this change shouldn't result in app-breaking behavior,\n            but your code shouldn't expect the sequence generated from \u0001 methods to match \u0001.\n          ",
                    "\n            继 \u0001 中的变更之后，以下 \u0001 方法现在返回的数字序列与 \u0001 方法不同：\n            \u0001\n            通常此变更不会破坏应用功能，但代码不应期望 \u0001 方法生成的序列与 \u0001 一致。\n          "
                ),
                Map.entry(
                    "update \u0001 in your app's build configuration to use Android 15 (API level 35)",
                    "在应用的构建配置中将 \u0001 更新为 Android 15（API 级别 35）"
                ),
                Map.entry(
                    "Collision with \u0001 and \u0001 extension functions in \u0001",
                    "与 \u0001 和 \u0001（位于 \u0001）扩展函数的冲突"
                ),
                Map.entry(
                    "\n              The new \u0001 API can affect your app's compatibility after you \u0001:\n              \u0001\n              The \u0001 type in Java is mapped to the \u0001 type in Kotlin.\n              Because the \u0001 and \u0001 APIs have been introduced in Android 15 (API level 35),\n              the Kotlin compiler resolves function calls, for example \u0001,\n              statically to the new \u0001 APIs instead of to the extension functions in \u0001.\n              \u0001\n              If an app is re-compiled with \u0001 set to \u0001 and \u0001 set to \u0001 or lower,\n              and then the app is run on Android 14 and lower, a runtime error is thrown:\n            ",
                    "\n              新增的 \u0001 API 可能会在你\u0001后影响应用兼容性：\n              \u0001\n              Java 中的 \u0001 类型映射到 Kotlin 中的 \u0001 类型。由于 Android 15（API 级别 35）引入了 \u0001 和 \u0001 API，Kotlin 编译器会将函数调用（例如 \u0001）静态解析到新的 \u0001 API，而不是 \u0001 中的扩展函数。\n              \u0001\n              如果应用在将 \u0001 设为 \u0001 且 \u0001 设为 \u0001 或更低的情况下重新编译，随后在 Android 14 及更低版本上运行，则会抛出运行时错误：\n            "
                ),
                Map.entry(
                    "The existing \u0001 lint option in Android Gradle Plugin can catch these new API usages.",
                    "Android Gradle Plugin 中现有的 \u0001 Lint 选项可以捕获这些新 API 的用法。"
                ),
                Map.entry(
                    "\n              To fix the runtime exception and lint errors,\n              the \u0001 and \u0001 function calls can be replaced with \u0001 and \u0001 respectively in Kotlin.\n              If you're using Android Studio Ladybug | 2024.1.3 or higher, it also provides a quick fix option for these errors.\n              \u0001\n              Consider removing \u0001 and \u0001 if the lint option has been disabled.\n              \u0001\n              New methods have been added into the existing types, for example, \u0001 and \u0001.\n              These new methods might not be compatible with the methods with\n              the same name and argument types in other interfaces and classes.\n              In the case of a method signature collision with incompatibility, the \u0001 compiler outputs a build-time error. For example:\n              \u0001\n              Example error 1:\n            ",
                    "\n              要修复此运行时异常和 Lint 错误，可在 Kotlin 中将 \u0001 和 \u0001 函数调用分别替换为 \u0001 和 \u0001。如果使用 Android Studio Ladybug | 2024.1.3 或更高版本，IDE 还会提供针对这些错误的快速修复。\n              \u0001\n              如果已停用该 Lint 选项，请考虑移除 \u0001 和 \u0001。\n              \u0001\n              现有类型（例如 \u0001 和 \u0001）中新增了方法，这些新方法可能与其他接口和类中同名同参数的方法不兼容。如果发生不兼容的方法签名冲突，\u0001 编译器会输出构建时错误，例如：\n              \u0001\n              示例错误 1：\n            "
                ),
                Map.entry(
                    "\n              \u0001\n              Malicious apps can launch another app's activity within the same task, then overlay themselves on top,\n              creating the illusion of being that app. This \"task hijacking\" attack bypasses current background launch\n              restrictions because it all occurs within the same visible task. To mitigate this risk, Android 15 adds\n              a flag that blocks apps that don't match the top UID on the stack from launching activities.\n              To opt in for all of your app's activities, update the \u0001 attribute in your app's \u0001 file:\n            ",
                    "\n              \u0001\n              恶意应用可在同一任务中启动其他应用的 Activity，然后叠加在其上方，制造出自己是该应用的假象。由于这一切都在同一个可见任务内发生，这种“任务劫持”攻击会绕过现有的后台启动限制。为降低此风险，Android 15 新增了一个标志，用于阻止与任务栈顶部 UID 不匹配的应用启动 Activity。如需为应用中的所有 Activity 启用此保护，请更新 \u0001 属性（位于应用的 \u0001 文件中）：\n            "
                ),
                Map.entry(
                    "\n                The new security measures are active if all of the following are true:\n                \u0001\n                If the security measures are enabled, apps might return home,\n                rather than the last visible app, if they finish their own task.\n              ",
                    "\n                当以下所有条件均满足时，新的安全措施将会生效：\n                \u0001\n                启用安全措施后，如果应用结束自己的任务，系统可能会返回主屏幕而非上一个可见应用。\n              "
                ),
                Map.entry(
                    "Change \u0001 creators to \u0001 by default",
                    "将 \u0001 创建者默认更改为\u0001"
                ),
                Map.entry(
                    "\n                \u0001.\n                This helps prevent apps from accidentally creating a \u0001 that could be abused by malicious actors.\n              ",
                    "\n                \u0001。\n                这有助于防止应用意外创建可能被恶意行为者滥用的 \u0001。\n              "
                ),
                Map.entry(
                    "Don't bring an app to the foreground unless the \u0001 sender allows it",
                    "除非 \u0001 发送方明确允许，否则不要将应用带到前台"
                ),
                Map.entry(
                    "\n                \u0001.\n                This change aims to prevent malicious apps from abusing the ability to start activities in the background.\n                By default, apps are not allowed to bring the task stack to the foreground unless the creator allows backgrounds\n                 activity launch privileges or the sender has background activity launch privileges.\n              ",
                    "\n                \u0001。\n                此变更旨在防止恶意应用滥用后台启动 Activity 的能力。默认情况下，除非创建者授予后台启动 Activity 权限或发送方本身具备该权限，否则应用不得将任务栈带到前台。\n              "
                ),
                Map.entry(
                    "\n                \u0001.\n                If the top activity finishes a task, Android will go back to whichever task was last active.\n                Moreover, if a non-top activity finishes its task, Android will go back to the home screen;\n                it won't block the finish of this non-top activity.\n              ",
                    "\n                \u0001。\n                如果顶部 Activity 结束任务，Android 将返回到上一个活动任务；此外，如果非顶部 Activity 结束其任务，Android 将返回主屏幕，而不会阻止该非顶部 Activity 结束。\n              "
                ),
                Map.entry(
                    "\n                \u0001.\n                This change prevents malicious apps from phishing users by creating activities that appear to be from other apps.\n              ",
                    "\n                \u0001。\n                此变更可防止恶意应用通过创建看似来自其他应用的 Activity 对用户实施钓鱼攻击。\n              "
                ),
                Map.entry(
                    "\n                \u0001.\n                This helps prevent malicious apps from abusing background activity\n                launches to display unwanted or malicious content to users.\n              ",
                    "\n                \u0001。\n                这有助于防止恶意应用滥用后台启动 Activity 来向用户展示不需要的或恶意的内容。\n              "
                ),
                Map.entry(
                    "\n            Android 15 introduces \u0001 for intents.\n            \u0001\n            In order to see detailed logs about \u0001 usage violations, use the following method:\n          ",
                    "\n            Android 15 为 Intent 引入了\u0001。\n            \u0001\n            如需查看有关 \u0001 违规用法的详细日志，请使用以下方法：\n          "
                ),
                Map.entry(
                    "\n           For apps targeting Android 15 (API level 35), the \u0001\n           \u0001 attribute becomes \u0001 by default,\n           replacing the compact font used by default with some scripts that have large vertical metrics with one\n           that is much more readable. The compact font was introduced to prevent breaking layouts; Android 13 (API level 33)\n           prevents many of these breakages by allowing the text layout to stretch the vertical height utilizing\n           the \u0001 attribute.\n           \u0001\n           In Android 15, the compact font still remains in the system, so your app can set \u0001\n           to false to get the same behavior as before, but it is unlikely to be supported in upcoming releases.\n           So, if your app supports the following scripts: Arabic, Lao, Myanmar, Tamil, Gujarati, Kannada,\n           Malayalam, Odia, Telugu or Thai, test your app by setting \u0001 to \u0001.\n          ",
                    "\n           对于以 Android 15（API 级别 35）为目标平台的应用，\u0001（\u0001）属性默认变为 \u0001，以可读性更高的字体替代某些垂直度量较大的文字默认使用的紧凑字体。紧凑字体最初用于避免破坏布局，而 Android 13（API 级别 33）已通过 \u0001 属性允许文本布局纵向拉伸来避免大多数布局破坏。\n           \u0001\n           在 Android 15 中，系统中仍保留紧凑字体，应用可将 \u0001 设为 false 以维持旧行为，但后续版本很可能不再支持。因此，如果你的应用支持阿拉伯语、老挝语、缅甸语、泰米尔语、古吉拉特语、卡纳达语、马拉雅拉姆语、奥里亚语、泰卢固语或泰语，请将 \u0001 设为 \u0001 进行测试。\n          "
                ),
                Map.entry(
                    "\u0001 behavior for apps targeting Android 14 (API level 34) and lower",
                    "以 Android 14（API 级别 34）及更低版本为目标平台的应用的 \u0001 效果"
                ),
                Map.entry(
                    "\u0001 behavior for apps targeting Android 15 (API level 35)",
                    "以 Android 15（API 级别 35）为目标平台的应用的 \u0001 效果"
                ),
                Map.entry(
                    "\n           \u0001\n           For more information, see \u0001.\n          ",
                    "\n           \u0001\n           有关详细信息，请参阅\u0001。\n          "
                ),
                Map.entry(
                    "\n            In previous versions of Android,\n            some cursive fonts or languages that have complex shaping might draw the letters in the previous or next character's area.\n            In some cases, such letters were clipped at the beginning or ending position.\n            Starting in Android 15, a \u0001 allocates width for drawing enough space for such letters\n            and allows apps to request extra paddings to the left to prevent clipping.\n            \u0001\n            Because this change affects how a \u0001 decides the width,\n            \u0001 allocates more width by default if the app targets Android 15 (API level 35) or higher.\n            You can enable or disable this behavior by calling the \u0001 API on \u0001.\n            \u0001\n            Because adding left padding might cause a misalignment for existing layouts,\n            the padding is not added by default even for apps that target Android 15 or higher.\n            However, you can add extra padding to preventing clipping by calling \u0001.\n            \u0001\n            The following examples show how these changes can improve text layout for some fonts and languages.\n          ",
                    "\n            在早期版本的 Android 中，某些手写体字体或具有复杂字形塑造的语言可能会将字母绘制到前一个或后一个字符的区域中，导致首尾字符被裁剪。自 Android 15 起，\u0001 会为这类字母分配足够宽的绘制空间，并允许应用在左侧请求额外内边距以防裁剪。\n            \u0001\n            由于此变更会影响 \u0001 计算宽度的方式，当应用以 Android 15（API 级别 35）或更高版本为目标平台时，\u0001 默认会分配更大宽度。可以通过调用 \u0001 API（位于 \u0001 上）启用或停用此行为。\n            \u0001\n            由于添加左侧内边距可能导致现有布局错位，即使应用以 Android 15 或更高版本为目标平台，默认也不会添加该内边距；但可以调用 \u0001 添加额外内边距以防裁剪。\n            \u0001\n            以下示例展示了这些变更如何改善部分字体和语言的文本布局。\n          "
                ),
                Map.entry(
                    "\n            In previous versions of Android,\n            the text layout stretched the height of the text to meet the line height of the font that matched the current locale.\n            For example, if the content was in Japanese,\n            because the line height of the Japanese font is slightly larger than the one of a Latin font,\n            the height of the text became slightly larger.\n            However, despite these differences in line heights,\n            the \u0001 element was sized uniformly,\n            regardless of the locale being used, as illustrated in the following image:\n          ",
                    "\n            在早期版本的 Android 中，文本布局会拉伸文本高度以适应当前区域设置对应的字体行高。例如，如果内容为日语，由于日语字体行高略大于拉丁字体，文本高度也会略微增大。然而，尽管存在这些行高差异，无论使用何种区域设置，\u0001 元素的尺寸始终保持统一，如下图所示：\n          "
                ),
                Map.entry(
                    "\n              Three boxes representing \u0001 elements that can contain text from English (en), Japanese (ja), and Burmese (my).\n              The height of the \u0001 is the same, even though these languages have different line heights from each other.\n            ",
                    "\n              三个表示 \u0001 元素的方框，分别包含英语（en）、日语（ja）和缅甸语（my）文本。尽管这些语言的行高不同，但 \u0001 的高度相同。\n            "
                ),
                Map.entry(
                    "\n            For apps targeting Android 15 (API level 35),\n            a minimum line height is now reserved for \u0001 to match the reference font for the specified Locale,\n            as shown in the following image:\n          ",
                    "\n            对于以 Android 15（API 级别 35）为目标平台的应用，现已为 \u0001 预留最小行高，以匹配指定区域设置的参考字体，如下图所示：\n          "
                ),
                Map.entry(
                    "\n              Three boxes representing \u0001 elements that can contain text from English (en), Japanese (ja), and Burmese (my).\n              The height of the \u0001 now includes space to accommodate the default line height for these languages' fonts.\n            ",
                    "\n              三个表示 \u0001 元素的方框，分别包含英语（en）、日语（ja）和缅甸语（my）文本。现在 \u0001 的高度已包含容纳这些语言字体默认行高的空间。\n            "
                ),
                Map.entry(
                    "\n            If needed,\n            your app can restore the previous behavior by specifying the \u0001 attribute to \u0001,\n            and your app can set custom minimum vertical metrics using the \u0001 API in Kotlin and Java.\n          ",
                    "\n            如有需要，可将 \u0001 属性设为 \u0001 以恢复旧行为，还可以在 Kotlin 和 Java 中使用 \u0001 API 设置自定义最小垂直度量。\n          "
                ),
                Map.entry(
                    "\n            Apps that target Android 15 (API level 35) must be the top app or\n            running a foreground service in order to\n            \u0001.\n            If an app attempts to request focus when it does not meet one of these requirements,\n            the call returns \u0001.\n            \u0001\n            You can learn more about audio focus at \u0001.\n          ",
                    "\n            以 Android 15（API 级别 35）为目标平台的应用必须位于前台顶部或正在运行前台服务，才能\u0001。如果应用在未满足任一条件时尝试请求音频焦点，调用将返回 \u0001。\n            \u0001\n            有关音频焦点的更多信息，请参阅\u0001。\n          "
                ),
                Map.entry(
                    "Make sure to review the \u0001.",
                    "请务必查看\u0001。"
                ),
                Map.entry(
                    "\n          Once you've finished migrating your code, update \u0001 to 35.\n        ",
                    "\n          完成代码迁移后，请将 \u0001 更新为 35。\n        "
                ),
                Map.entry(
                    "\n    Here are the major steps required to migrate from Android 14 (API level 34) to Android 15 (API level 35).\n    \u0001\n    For the complete list of changes introduced in Android 15 (API level 35), see the \u0001.\n  ",
                    "\n    以下是从 Android 14（API 级别 34）迁移到 Android 15（API 级别 35）所需的主要步骤。\n    \u0001\n    如需查看 Android 15（API 级别 35）引入的完整变更列表，请参阅\u0001。\n  "
                )
            ),
            79, 74
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.targetsdkversionassistant.plan.Api36",
            "bc68d4f527d6727168c060f22acfe76467bb3ef8e4d920c48b6c616e562566e2",
            Map.ofEntries(
                Map.entry("Android 15 enforced edge-to-edge", "Android 15 强制启用了全屏无边框显示（Edge-to-Edge）"),
                Map.entry("Edge to edge opt-out going away", "不再支持停用全屏无边框显示（Edge-to-Edge）"),
                Map.entry("update your app to use supported back navigation APIs", "将应用更新为使用受支持的返回导航 API"),
                Map.entry("Migration or opt-out required for predictive back", "预测性返回手势需要迁移或停用"),
                Map.entry("Elegant font APIs deprecated and disabled", "Elegant 字体 API 已弃用并停用"),
                Map.entry("process lifecycle", "进程生命周期"),
                Map.entry("app compatibility framework", "应用兼容性框架"),
                Map.entry("Fixed rate work scheduling optimization", "固定速率任务调度优化"),
                Map.entry(
                    "With Android apps now running on a variety of devices (such as phones, tablets, foldables,\ndesktops, cars, and TVs) and windowing modes on large screens (such as split screen and\ndesktop windowing), developers should build Android apps that adapt to any screen and\nwindow size, regardless of device orientation. Paradigms like restricting orientation and\nresizability are too restrictive in today's multidevice world.",
                    "如今 Android 应用运行在各种设备上（如手机、平板电脑、折叠屏设备、桌面设备、汽车和电视）以及大屏上的多种窗口模式（如分屏和桌面窗口）中，开发者应构建可适应任意屏幕和窗口大小且不限设备方向的 Android 应用。在当今的多设备时代，限制屏幕方向和窗口可调整大小的做法已过于僵化。"
                ),
                Map.entry("Android is moving toward a model", "Android 正在转向一种新模式"),
                Map.entry("Make your app adaptive", "让你的应用具备自适应能力"),
                Map.entry("Ignore orientation, resizability, and aspect ratio restrictions", "忽略方向、可调整大小及宽高比限制"),
                Map.entry("Learn more", "了解详情"),
                Map.entry("Save UI states", "保存界面状态"),
                Map.entry("Common breaking changes", "常见破坏性变更"),
                Map.entry("Implementation details", "实现细节"),
                Map.entry("Exceptions", "例外情况"),
                Map.entry(
                    "Users explicitly opting in to the app's default behavior in aspect ratio settings of the device",
                    "用户在设备的宽高比设置中明确选择启用应用的默认行为"
                ),
                Map.entry("Opt out temporarily", "临时停用"),
                Map.entry(
                    "If too many parts of your app aren't ready for Android 16, you can opt out completely by\napplying the same property at the application level:",
                    "如果应用中有太多部分尚未适配 Android 16，可以在 application 级别应用相同属性以完全临时停用："
                ),
                Map.entry("Important:", "重要提示："),
                Map.entry("Adaptive layouts", "自适应布局"),
                Map.entry("declare an activity", "声明一个 Activity"),
                Map.entry("Mobile apps", "移动应用"),
                Map.entry("Health and fitness permissions", "健康与健身权限"),
                Map.entry("Improved bond loss handling", "改进的配对丢失处理"),
                Map.entry("here", "此处"),
                Map.entry("Adapting to varying OEM implementations", "适配不同 OEM 的实现差异"),
                Map.entry("New intents to handle bond loss and encryption changes", "用于处理配对丢失和加密变更的新 Intent"),
                Map.entry("New way to remove bluetooth bond", "解除蓝牙配对的新方式"),
                Map.entry("MediaStore version lockdown", "MediaStore 版本锁定"),
                Map.entry(
                    "Explicit Intents Must Match the Target Component's Intent Filter: If an intent\nexplicitly targets a component, it should match that component's intent filter.",
                    "显式 Intent 必须匹配目标组件的 Intent 过滤器：如果 Intent 显式指向某个组件，则必须与该组件的 Intent 过滤器匹配。"
                ),
                Map.entry(
                    "Intents Without an Action Cannot Match any Intent Filter: Intents that don't have an\naction specified shouldn't be resolved to any intent filter.",
                    "没有 Action 的 Intent 无法匹配任何 Intent 过滤器：未指定 Action 的 Intent 不应解析到任何 Intent 过滤器。"
                ),
                Map.entry("Impact", "影响"),
                Map.entry("Are aware of the Safer Intents feature and its benefits.", "了解“更安全的 Intent”功能及其优势。"),
                Map.entry("Actively choose to incorporate stricter intent handling practices into their apps.", "主动选择在应用中采用更严格的 Intent 处理规范。"),
                Map.entry("Implementation", "实现方式"),
                Map.entry("Note:", "注意："),
                Map.entry("Testing and Debugging", "测试与调试"),
                Map.entry("Safer Intents", "更安全的 Intent"),
                Map.entry("Testing", "测试"),
                Map.entry(
                    "If your application needs to use blocked IOCTLs, please file a bug and assign it\nto android-partner-security@google.com.",
                    "如果你的应用需要使用已被阻止的 IOCTL，请提交缺陷报告并将其分配给 android-partner-security@google.com。"
                ),
                Map.entry("FAQ", "常见问题"),
                Map.entry("Does this policy change apply to all OEMs?", "此策略变更是否适用于所有 OEM？"),
                Map.entry(
                    "Is it mandatory to make changes in the OEM codebase to implement this, or does it come with a new AOSP release by default?",
                    "是否必须在 OEM 代码库中进行更改才能实现此功能，还是随新版 AOSP 默认提供？"
                ),
                Map.entry(
                    "Are SoCs responsible for keeping the IOCTL list up to date? For example, if my device uses an ARM Mali GPU, would I need to reach out to ARM for any of the changes?",
                    "SoC 厂商是否负责保持 IOCTL 列表最新？例如，如果设备使用 ARM Mali GPU，是否需要联系 ARM 获取变更？"
                ),
                Map.entry(
                    "Does this change apply to all Pixel in-market devices automatically, or is a user action required to toggle something to apply this change?",
                    "此变更是否会自动应用于所有在售 Pixel 设备，还是需要用户手动切换设置？"
                ),
                Map.entry("Will use of this policy impact the performance of the kernel driver?", "使用此策略是否会影响内核驱动程序的性能？"),
                Map.entry(
                    "Is it necessary for the IOCTL list to align with the current userspace and kernel driver versions?",
                    "IOCTL 列表是否必须与当前用户空间和内核驱动程序版本保持一致？"
                ),
                Map.entry(
                    "ARM has categorized IOCTLs as 'restricted' / 'instrumentation', but we want to use some of them in production use-cases, and/or deny others.",
                    "ARM 已将部分 IOCTL 归类为“restricted”/“instrumentation”，但我们希望在生产场景中使用其中部分或禁用其他项。"
                ),
                Map.entry("GPU syscall filtering", "GPU 系统调用过滤"),
                Map.entry("Release plan", "发布计划"),
                Map.entry("will be enforced at a later Android release", "将在后续 Android 版本中强制执行"),
                Map.entry("Developer Guidance (Opt-in)", "开发者指南（主动启用）"),
                Map.entry("Flash the device to a build with 25Q2 Beta 3 or later.", "将设备刷写为 25Q2 Beta 3 或更高版本。"),
                Map.entry("Install the app to be tested.", "安装待测试的应用。"),
                Map.entry("Toggle the Appcompat flag in adb:", "在 adb 中切换 Appcompat 标志："),
                Map.entry("Reboot The device", "重启设备"),
                Map.entry("Errors", "错误"),
                Map.entry("Local Network Definition", "本地网络定义"),
                Map.entry("Local Network Permission", "本地网络权限"),
                Map.entry("App-owned photos", "应用自有照片"),
                Map.entry("Update the SDK version", "更新 SDK 版本"),
                Map.entry("Android 15 / API level 35", "Android 15 / API 级别 35"),
                Map.entry("Android 16 / API level 36", "Android 16 / API 级别 36"),
                Map.entry("Android 16 behavior changes", "Android 16 行为变更"),
                Map.entry(
                    "When prompted for photo and video permissions by an app targeting SDK 36 or higher on\ndevices running Android 16 or higher, users who choose to limit access to selected media\nwill see any photos owned by the app pre-selected in the photo picker. Users can deselect\nany of these pre-selected items, which will revoke the app's access to those photos and\nvideos.",
                    "在运行 Android 16 或更高版本的设备上，当以 SDK 36 或更高版本为目标平台的应用请求照片和视频权限时，选择“限制访问所选媒体”的用户会在照片选择器中看到该应用拥有的所有照片已被预先选中。用户可以取消选中其中任意项，从而撤销应用对这些照片和视频的访问权限。"
                )
            ),
            Map.ofEntries(
                Map.entry(
                    "\n              If your app targets Android 16 (API level 36) and is running on an Android 15 device,\n              \u0001 continues to work.\n              ",
                    "\n              如果你的应用以 Android 16（API 级别 36）为目标平台且运行在 Android 15 设备上，\u0001 仍会继续生效。\n              "
                ),
                Map.entry(
                    "\n              If your app targets Android 16 (API level 36) and is running on an Android 16 device,\n              \u0001 is disabled.\n              ",
                    "\n              如果你的应用以 Android 16（API 级别 36）为目标平台且运行在 Android 16 设备上，\u0001 将被停用。\n              "
                ),
                Map.entry(
                    "\n          \u0001 for apps targeting Android 15 (API level 35),\n          but your app could opt-out by setting \u0001 to \u0001.\n          For apps targeting Android 16 (API level 36), \u0001\n          is deprecated and disabled, and your app can't opt-out of going edge-to-edge.\n          \u0001\n          For testing in Android 16, ensure your app supports edge-to-edge and remove any\n          use of \u0001 so that your app also supports edge-to-edge on an Android 15 device.\n          To support edge-to-edge, see the \u0001 and \u0001 guidance.\n          ",
                    "\n          对于以 Android 15（API 级别 35）为目标平台的应用，\u0001，但此前应用可通过将 \u0001 设为 \u0001 来选择停用。\n          对于以 Android 16（API 级别 36）为目标平台的应用，\u0001 已弃用并停用，应用无法再停用全屏无边框显示。\n          \u0001\n          在 Android 16 中测试时，请确保应用支持全屏无边框显示，并移除对 \u0001 的所有使用，以确保在 Android 15 设备上同样正常。\n          如需了解适配方法，请参阅 \u0001 和 \u0001 指南。\n          "
                ),
                Map.entry(
                    "\n          For apps targeting Android 16 (API level 36) or higher and running on an Android 16 or\n          higher device, the predictive back system animations (back-to-home, cross-task, and\n          cross-activity) are enabled by default. Additionally, \u0001 is\n          not called and \u0001 is not dispatched anymore.\n          \u0001\n          If your app intercepts the back event and you haven't migrated to predictive back yet,\n          \u0001, or temporarily opt out by setting the \u0001 attribute to\n          \u0001 in the \u0001 or \u0001 tag of your app's\n          \u0001 file.\n          ",
                    "\n          对于以 Android 16（API 级别 36）或更高版本为目标平台且运行在 Android 16 或更高版本设备上的应用，预测性返回系统动画（返回主屏幕、跨任务和跨 Activity）将默认启用。此外，系统不再调用 \u0001，也不再分发 \u0001。\n          \u0001\n          如果你的应用拦截返回事件且尚未迁移至预测性返回手势，请\u0001，或通过将 \u0001 属性设为 \u0001（位于 \u0001 或 \u0001 标签内，文件为 \u0001）以临时停用。\n          "
                ),
                Map.entry(
                    "\n          Apps targeting Android 15 (API level 35) have the \u0001 \u0001 attribute set to\n          \u0001 by default, replacing the compact font with one that is much more\n          readable. You could override this by setting the \u0001 attribute to \u0001.\n          \u0001\n          Android 16 deprecates the \u0001 attribute, and the attribute will be ignored once your\n          app targets Android 16. The \"UI fonts\" controlled by these APIs are being discontinued,\n          so you should adapt any layouts to ensure consistent and future proof text rendering in\n          Arabic, Lao, Myanmar, Tamil, Gujarati, Kannada, Malayalam, Odia, Telugu or Thai.\n          ",
                    "\n          以 Android 15（API 级别 35）为目标平台的应用默认将 \u0001（\u0001）属性设为 \u0001，以可读性更高的字体替代紧凑字体；此前可将 \u0001 属性设为 \u0001 进行覆盖。\n          \u0001\n          Android 16 已弃用 \u0001 属性，一旦应用以 Android 16 为目标平台，该属性将被忽略。由这些 API 控制的“UI 字体”正在逐步淘汰，请调整相关布局以确保阿拉伯语、老挝语、缅甸语、泰米尔语、古吉拉特语、卡纳达语、马拉雅拉姆语、奥里亚语、泰卢固语和泰语文本渲染一致可靠。\n          "
                ),
                Map.entry(
                    "\n            \u0001 behavior for apps targeting Android 14 (API level 34) and lower, or for apps\n            targeting Android 15 (API level 35) that overrode the default by setting the \u0001\n            attribute to \u0001.\n            ",
                    "\n            以 Android 14（API 级别 34）及更低版本为目标平台的应用，或以 Android 15（API 级别 35）为目标平台但通过将 \u0001 设为 \u0001 覆盖默认值时的 \u0001 效果。\n            "
                ),
                Map.entry(
                    "\n            \u0001 behavior for apps targeting Android 16 (API level 36), or for apps targeting\n            Android 15 (API level 35) that didn't override the default by setting the \u0001\n            attribute to \u0001.\n            ",
                    "\n            以 Android 16（API 级别 36）为目标平台的应用，或以 Android 15（API 级别 35）为目标平台且未将 \u0001 设为 \u0001 时的 \u0001 效果。\n            "
                ),
                Map.entry(
                    "\n          Prior to targeting Android 16, when \u0001 missed a task execution due to being outside a\n          valid \u0001, \u0001 missed executions immediately execute when the app returns to a\n          valid lifecycle.\n          \u0001\n          When targeting Android 16, at most \u0001 missed execution of \u0001 is immediately\n          executed when the app returns to a valid lifecycle. This behavior change is expected to\n          improve app performance. Test this behavior in your app to check if your app is impacted.\n          You can also test by using the \u0001 and enabling the \u0001 compat flag.\n          ",
                    "\n          在以 Android 16 为目标平台之前，当 \u0001 因处于无效\u0001之外而错过任务执行时，应用恢复到有效生命周期后会立即执行 \u0001 错过的任务。\n          \u0001\n          以 Android 16 为目标平台时，应用恢复到有效生命周期后最多立即执行 \u0001 次错过的 \u0001。此行为变更预计可提升应用性能。请测试应用是否受此影响，也可以通过\u0001启用 \u0001 兼容性标志进行测试。\n          "
                ),
                Map.entry(
                    "\n          \u0001\n          For apps targeting Android 16 (API level 36), orientation, resizability, and aspect ratio\n          restrictions no longer apply on displays with smallest width >= 600dp. Apps fill the\n          entire display window, regardless of aspect ratio or a user's preferred orientation, and\n          pillarboxing isn't used.\n          \u0001\n          This change introduces a new standard platform behavior. \u0001 where apps are expected\n          to adapt to various orientations, display sizes, and aspect ratios. Restrictions like\n          fixed orientation or limited resizability hinder app adaptability. \u0001 to deliver the\n          best possible user experience.\n          \u0001\n          You can also test this behavior by using the \u0001 and enabling the \u0001 compat flag.\n          ",
                    "\n          \u0001\n          对于以 Android 16（API 级别 36）为目标平台的应用，在最小宽度 >= 600dp 的屏幕上，方向、可调整大小和宽高比限制将不再生效。无论宽高比或用户偏好的方向如何，应用都将填满整个显示窗口，不再使用两侧黑边。\n          \u0001\n          此变更引入了新的平台标准行为：\u0001，应用应当适应各种方向、屏幕尺寸和宽高比。固定方向或限制调整大小会妨碍应用自适应能力。\u0001，以提供最佳用户体验。\n          \u0001\n          你也可以使用\u0001并启用 \u0001 兼容性标志来测试此行为。\n          "
                ),
                Map.entry(
                    "\n          \u0001\n          Ignoring orientation, resizability, and aspect ratio restrictions might impact your app's\n          UI on some devices, especially elements that were designed for small layouts locked in\n          portrait orientation: for example, issues like stretched layouts and off-screen animations\n          and components. Any assumptions about aspect ratio or orientation can cause visual issues\n          with your app. \u0001 about how to avoid them and improve your app's adaptive behaviour.\n          \u0001\n          Allowing device rotation results in more activity re-creation, which can result in losing\n          user state if not properly preserved. Learn how to correctly save UI state in \u0001.\n          ",
                    "\n          \u0001\n          忽略方向、可调整大小和宽高比限制可能会在部分设备上影响应用界面，尤其是专为锁定竖屏小布局设计的元素（例如布局拉伸、动画或组件超出屏幕等问题）。任何针对固定宽高比或方向的假设都可能导致视觉异常。请参阅\u0001以了解如何避免这些问题并改进应用自适应表现。\n          \u0001\n          允许设备旋转会导致更多 Activity 重建，如未妥善保存可能会丢失用户状态。请参阅\u0001了解如何正确保存界面状态。\n          "
                ),
                Map.entry(
                    "\n          \u0001\n          The following manifest attributes and runtime APIs are ignored across large screen devices\n          in full-screen and multi-window modes:\n          \u0001\n          The following values for \u0001, \u0001, and \u0001 are ignored:\n          \u0001\n          Regarding display resizability, \u0001, \u0001, and \u0001 have no effect.\n          \u0001\n          For apps targeting Android 16 (API level 36), app orientation, resizability, and aspect\n          ratio constraints are ignored on large screens by default. Every app that isn't fully\n          ready can temporarily override this behavior by opting out, which results in the previous\n          behavior of being placed in compatibility mode.\n          ",
                    "\n          \u0001\n          在大屏设备的全屏和多窗口模式下，以下清单属性和运行时 API 将被忽略：\n          \u0001\n          \u0001、\u0001 和 \u0001 的以下取值将被忽略：\n          \u0001\n          在屏幕可调整大小方面，\u0001、\u0001 和 \u0001 将不再生效。\n          \u0001\n          对于以 Android 16（API 级别 36）为目标平台的应用，大屏设备默认忽略方向、可调整大小和宽高比约束。尚未完全准备好的应用可临时选择停用此行为，从而沿用先前的兼容模式。\n          "
                ),
                Map.entry("Games (based on the \u0001 flag)", "游戏类应用（基于 \u0001 标志）"),
                Map.entry("Screens that are smaller than \u0001", "小于 \u0001 的屏幕"),
                Map.entry(
                    "\n          \u0001\n          The Android 16 orientation, resizability, and aspect ratio restrictions don't apply in the\n          following situations:\n          \u0001\n          ",
                    "\n          \u0001\n          Android 16 的方向、可调整大小和宽高比变更不适用于以下情况：\n          \u0001\n          "
                ),
                Map.entry(
                    "\n          \u0001\n          To opt out a specific activity, declare the \u0001 manifest property:\n          ",
                    "\n          \u0001\n          要为特定 Activity 临时停用，请声明 \u0001 清单属性：\n          "
                ),
                Map.entry(
                    "\n          \u0001 The opt-out is temporary and won't apply when targeting API level 37\n          in a future Android release. That is, for apps targeting API level 37, orientation,\n          resizability, and aspect ratio restrictions are ignored on displays that are at least\n          \u0001.\n          ",
                    "\n          \u0001 此停用机制仅为临时措施，未来以 API 级别 37 为目标平台时将不再适用。也就是说，对于目标平台为 API 级别 37 的应用，在至少 \u0001 的屏幕上将强制忽略方向、可调整大小和宽高比限制。\n          "
                ),
                Map.entry(
                    "\n        To harden the Mali GPU surface, Mali GPU IOCTLs that have been deprecated or are\n        intended solely for GPU development have been blocked in production builds.\n        Additionally, IOCTLs used for GPU profiling have been restricted to the shell\n        process or debuggable applications. Refer to the SAC update for more details on\n        the platform-level policy.\n        \u0001\n        This change takes place on Pixel devices using the Mali GPU (Pixel 6-9). Arm\n        has provided official categorization of their IOCTLs in\n        \u0001 of their \u0001. This\n        list will continue to be maintained in future driver releases.\n        \u0001\n        This change does not impact supported graphics APIs (including Vulkan and\n        OpenGL), and is not expected to impact developers or existing applications.\n        GPU profiling tools such as the Streamline Performance Analyzer and the Android\n        GPU Inspector won't be affected.\n        ",
                    "\n        为加固 Mali GPU 攻击面，已在正式版本中拦截已弃用或仅限 GPU 开发用途的 Mali GPU IOCTL；用于 GPU 性能分析的 IOCTL 仅限于 shell 进程或可调试应用使用。平台级策略详情请参阅 SAC 更新说明。\n        \u0001\n        此变更适用于搭载 Mali GPU 的 Pixel 设备（Pixel 6–9）。Arm 已在 \u0001（\u0001）中提供了官方 IOCTL 分类，并将在后续驱动版本中持续维护。\n        \u0001\n        此变更不影响受支持的图形 API（包括 Vulkan 和 OpenGL），预计不会影响开发者或现有应用。Streamline 性能分析器和 Android GPU 检查器等工具亦不受影响。\n        "
                ),
                Map.entry(
                    "\n        \u0001\n        If you see a SELinux denial similar to the following, it is likely your\n        application has been impacted by this change:\n        ",
                    "\n        \u0001\n        如果看到类似以下的 SELinux 拒绝日志，则表明你的应用可能受到此变更影响：\n        "
                ),
                Map.entry(
                    "\n          \u0001\n          This change will be opt-in, but available to any OEMs who would like to use this hardening method.\n          Instructions for implementing the change can be found in the implementation documentation.\n          ",
                    "\n          \u0001\n          此变更采用自愿启用方式，所有希望采用此加固方案的 OEM 均可启用。实施指南请参阅实现文档。\n          "
                ),
                Map.entry(
                    "\n          \u0001\n          The platform-level change will come with a new AOSP release by default.\n          Vendors may opt-in to this change in their codebase if they would like to apply it.\n          ",
                    "\n          \u0001\n          此平台级变更将随新版 AOSP 默认提供，厂商可根据需要在自身代码库中选择启用。\n          "
                ),
                Map.entry(
                    "\n          \u0001\n          Individual SoCs must update their IOCTL lists per device upon driver release.\n          For example, ARM will update their published IOCTL list upon driver updates.\n          However, OEMs should make sure that they incorporate the updates in their SEPolicy,\n          and add any selected custom IOCTLs to the lists as needed.\n          ",
                    "\n          \u0001\n          各 SoC 厂商需在驱动发布时按设备更新 IOCTL 列表（例如 ARM 会在驱动更新时更新其公开的 IOCTL 列表）。OEM 应确保将这些更新合入 SEPolicy，并按需添加自定义 IOCTL。\n          "
                ),
                Map.entry(
                    "\n          \u0001\n          This change applies to all Pixel in-market devices using the Mali GPU (Pixel 6-9).\n          No user action is required to apply this change.\n          ",
                    "\n          \u0001\n          此变更自动适用于所有搭载 Mali GPU 的在售 Pixel 设备（Pixel 6–9），无需用户操作。\n          "
                ),
                Map.entry(
                    "\n          \u0001\n          This policy was tested on the Mali GPU using GFXBench, and no measurable change to GPU performance was observed.\n          ",
                    "\n          \u0001\n          该策略已在 Mali GPU 上通过 GFXBench 测试，未观察到可测量的 GPU 性能变化。\n          "
                ),
                Map.entry(
                    "\n          \u0001\n          Yes, the list of allowed IOCTLs must be synchronized with the IOCTLs supported by both the userspace and kernel drivers.\n          If the IOCTLs in the user space or kernel driver are updated, the SEPolicy IOCTL list must be updated to match.\n          ",
                    "\n          \u0001\n          是的，允许的 IOCTL 列表必须与用户空间和内核驱动支持的 IOCTL 保持同步；一旦用户空间或内核驱动更新，SEPolicy IOCTL 列表也需同步更新。\n          "
                ),
                Map.entry(
                    "\n          \u0001\n          Individual OEMs/SoCs are responsible for deciding on how to categorize the IOCTLs they use,\n          based on the configuration of their userspace Mali libraries.\n          ARM's list can be used to help decide on these, but each OEM/SoC's use-case may be different.\n          ",
                    "\n          \u0001\n          各 OEM/SoC 需根据其用户空间 Mali 库配置自行决定如何分类所使用的 IOCTL。ARM 列表可作参考，但不同 OEM/SoC 的使用场景可能有所不同。\n          "
                ),
                Map.entry(
                    "\n          Once you've finished migrating your code, update \u0001 to 36.\n          ",
                    "\n          完成代码迁移后，请将 \u0001 更新为 36。\n          "
                ),
                Map.entry(
                    "\n    Here are the major steps required to migrate from Android 15 (API level 35) to Android 16 (API level 36).\n    \u0001\n    For the complete list of changes introduced in Android 16 (API level 36), see the \u0001.\n    ",
                    "\n    以下是从 Android 15（API 级别 35）迁移到 Android 16（API 级别 36）所需的主要步骤。\n    \u0001\n    如需查看 Android 16（API 级别 36）引入的完整变更列表，请参阅\u0001。\n    "
                )
            ),
            73, 27
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.targetsdkversionassistant.plan.Api37",
            "2d6392ff2886d24c00259fde6b8879a18c615f9ccc02b8a2eccf7e1f509fbd75",
            Map.of(
                "Update the SDK version", "更新 SDK 版本",
                "Android 16 / API level 36", "Android 16 / API 级别 36",
                "Android 17 / API level 37", "Android 17 / API 级别 37",
                "Android 17 behavior changes", "Android 17 行为变更"
            ),
            Map.of(
                "\n          Once you've finished migrating your code, update \u0001 to 37.\n          ",
                "\n          完成代码迁移后，请将 \u0001 更新为 37。\n          ",
                "\n    Here are the major steps required to migrate from Android 16 (API level 36) to Android 17 (API level 37).\n    \u0001\n    For the complete list of changes introduced in Android 17 (API level 37), see the \u0001.\n    ",
                "\n    以下是从 Android 16（API 级别 36）迁移到 Android 17（API 级别 37）所需的主要步骤。\n    \u0001\n    如需查看 Android 17（API 级别 37）引入的完整变更列表，请参阅\u0001。\n    "
            ),
            4, 2
        );
        BytecodePatcher.report(LOG, "Android SDK Upgrade Assistant UI", count, 14);
    }
}
