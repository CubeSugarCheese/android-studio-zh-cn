package local.studio.zh.patch;

import com.intellij.openapi.diagnostic.Logger;
import com.intellij.util.lang.UrlClassLoader;
import java.util.Map;

/** Localizes Android Studio settings and onboarding pages. */
public final class AndroidSettingsPatch {
    private static final Logger LOG = Logger.getInstance(AndroidSettingsPatch.class);

    private AndroidSettingsPatch() {}

    public static void install(UrlClassLoader loader) {
        int count = 0;
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.streaming.emulator.settings.EmulatorSettingsPage",
            "ba740a7230aa7147d8801956ac7613716190cf27cc1efabb8a4c1b95d30ecb0d",
            Map.of(
                "Launch in the Running Devices tool window", "在“正在运行的设备”工具窗口中启动",
                "When this setting is enabled, virtual devices launched from Device Manager or when running an app will appear in the Running Devices tool window. Otherwise virtual devices will launch in a standalone Android Emulator application. Virtual devices launched from the Running Devices window will always appear in that window regardless of this setting.",
                "启用此设置后，从设备管理器或在运行应用时启动的虚拟设备将显示在“正在运行的设备”工具窗口中；否则将在独立的 Android 模拟器应用中启动。无论此设置如何，直接从“正在运行的设备”窗口启动的虚拟设备始终显示在该窗口中。",
                "Open the Running Devices tool window when launching an app", "启动应用时打开“正在运行的设备”工具窗口",
                "Open the Running Devices tool window when launching a test", "启动测试时打开“正在运行的设备”工具窗口",
                "Synchronize clipboard", "同步剪贴板",
                "Show camera control prompts", "显示相机控制提示",
                "Velocity control keys for virtual scene camera:", "虚拟场景相机速度控制键：",
                "When encountering snapshots incompatible with the current configuration:", "遇到与当前配置不兼容的快照时："
            ),
            Map.of(),
            8, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.adb.AdbConfigurableUi",
            "fe7f4da89dd9b2f57fd6be78263205e0731d746864a22a51834e0629f4a488ac",
            Map.of(
                "ADB server USB backend (", "ADB 服务器 USB 后端（",
                "Support list", "支持列表",
                "ADB server mDNS backend (", "ADB 服务器 mDNS 后端（",
                "ADB server Burst Mode (", "ADB 服务器突发模式（",
                "ADB server Log Level:", "ADB 服务器日志级别：",
                "Enable ADB server logs", "启用 ADB 服务器日志",
                "Adb Server Lifecycle Management", "ADB 服务器生命周期管理",
                "Automatically start and manage server", "自动启动并管理服务器",
                "Use existing manually managed server", "使用现有的手动管理服务器",
                "Existing ADB server port:", "现有 ADB 服务器端口："
            ),
            Map.of(),
            12, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.deploy.DeploymentConfigurable",
            "01dc255fabfa574ddc51a399fa43f46c48104f7cb85df210ba8798ba400387ef",
            Map.of(
                "Automatically perform \"Run\" when Apply Changes fails", "“应用更改”失败时自动执行“运行”",
                "Automatically perform \"Run\" when Apply Code Changes fails", "“应用代码更改”失败时自动执行“运行”",
                "Enabling these options trigger an automatic rerun of your app only if there is an incompatible change when using Apply Changes.",
                "启用这些选项后，仅当使用“应用更改”遇到不兼容的变更时才会自动重新运行你的应用。",
                "In some cases, when Apply Changes or Apply Code Changes succeeds, you might need to manually restart your app to see your changes.",
                "在某些情况下，即使“应用更改”或“应用代码更改”成功，你可能仍需手动重启应用才能看到更改。",
                "For example, to see changes you made in your Activity's onCreate() method.",
                "例如，查看你在 Activity 的 onCreate() 方法中所做的更改。"
            ),
            Map.of(),
            5, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.build.compiler.GradleCompilerSettingsConfigurable",
            "fd23dd3e836994cdd6d6317eedc7de907e63f249f519abe02f086ba48b0a08a0",
            Map.of(
                "This option is in \"incubation\" and should only be used with ", "此选项处于“孵化”阶段，仅应与",
                "decoupled projects", "解耦项目",
                "Example: --stacktrace --debug (for more information, please read Gradle's ", "示例：--stacktrace --debug（更多信息请阅读 Gradle 的",
                "Command-line Options", "命令行选项",
                "Compile independent modules in parallel (may require larger heap size)", "并行编译独立模块（可能需要更大的堆内存）",
                "<html><b>Note:</b> These settings are used for <b>compiling</b> Gradle-based Android projects.</html>",
                "<html><b>注意：</b>这些设置用于<b>编译</b>基于 Gradle 的 Android 项目。</html>",
                "Command-line Options:", "命令行选项：",
                "Continue the build after failures", "失败后继续构建"
            ),
            Map.of(),
            8, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.gct.login2.settings.GoogleLoginApplicationSettingsConfigurableUi",
            "7ff0b435335077ae5a07534fc338107af31dd31aa13e5d100c34dc018417467d",
            Map.ofEntries(
                Map.entry("Add new account", "添加新账号"),
                Map.entry("Available integrations", "可用集成服务"),
                Map.entry("<html><center>Reauthorization required</center></html>", "<html><center>需要重新授权</center></html>"),
                Map.entry(
                    "<html><center>You need to refresh your authorization to see available services.</center></html>",
                    "<html><center>你需要刷新授权以查看可用服务。</center></html>"
                ),
                Map.entry("Refresh authorization", "刷新授权"),
                Map.entry("More info", "更多信息"),
                Map.entry("Allowed", "已允许"),
                Map.entry("Allow", "允许"),
                Map.entry("No Google accounts added", "尚未添加 Google 账号"),
                Map.entry("Add a Google account to start using features like Gemini, Device", "添加 Google 账号以开始使用 Gemini、设备串流"),
                Map.entry("Streaming, and App Quality Insights with Crashlytics.", "以及基于 Crashlytics 的应用质量洞察等功能。"),
                Map.entry("Add an account...", "添加账号…")
            ),
            Map.of(),
            12, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.memorysettings.MemorySettingsConfigurable",
            "29c2afd3012c7788380048e0b6809d8e6bc5430d009c2356b7e8392ac94afce8",
            Map.of("Memory Settings", "内存设置"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.memorysettings.MemorySettingsConfigurable$MyComponent",
            "b20288c06ed27c33033792af18dc5e91a027bfce98ce7e70ac9f89b4bdbe0c4d",
            Map.of(
                "IDE Heap Size Settings", "IDE 堆大小设置",
                "IDE max heap size:", "IDE 最大堆大小：",
                "Daemon Heap Size Settings", "守护进程堆大小设置"
            ),
            Map.of(),
            3, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.updater.configure.SdkUpdaterConfigPanel",
            "306b6899791da154da8b0c1b902ccc19998c21f238ec339b22ff5c4ba9009fa6",
            Map.ofEntries(
                Map.entry("Manager for the Android SDK and Tools used by the IDE", "管理 IDE 使用的 Android SDK 与工具"),
                Map.entry("Android SDK Location:", "Android SDK 位置："),
                Map.entry("SDK Location must be set", "必须设置 SDK 位置"),
                Map.entry("SDK Platforms", "SDK 平台"),
                Map.entry("SDK Tools", "SDK 工具"),
                Map.entry("SDK Update Sites", "SDK 更新站点"),
                Map.entry("Edit", "编辑"),
                Map.entry("Optimize disk space", "优化磁盘空间"),
                Map.entry("Loading SDK", "正在加载 SDK"),
                Map.entry("Analyzing SDK Disk Space Utilization", "正在分析 SDK 磁盘空间使用情况"),
                Map.entry("The disk space utilized by this SDK is already optimized.", "此 SDK 占用的磁盘空间已处于优化状态。"),
                Map.entry("SDK Disk Space Utilization", "SDK 磁盘空间使用情况"),
                Map.entry("Deleting SDK Temporary Files", "正在删除 SDK 临时文件"),
                Map.entry("The files under the following SDK locations can be safely cleaned up:", "以下 SDK 位置中的文件可以安全清理："),
                Map.entry("Do you want to proceed with deleting the specified files?", "确定要继续删除这些文件吗？")
            ),
            Map.of(),
            15, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.updater.configure.SdkUpdaterConfigurable",
            "33dc14e8e10e9dab39eda603e7206d8bfeb463ccd0460b1b17d9243dd60309f5",
            Map.ofEntries(
                Map.entry("Android SDK Updater", "Android SDK 更新程序"),
                Map.entry("Gathering Package Information", "正在收集软件包信息"),
                Map.entry("Installation was canceled.", "安装已取消。"),
                Map.entry("Dependency Error", "依赖错误"),
                Map.entry(" (Required by ", "（被以下项依赖："),
                Map.entry("Currently available disk space in SDK root (%1$s): %2$s", "SDK 根目录（%1$s）当前可用磁盘空间：%2$s"),
                Map.entry("WARNING: There might be insufficient disk space to perform this operation. ", "警告：可用磁盘空间可能不足以执行此操作。"),
                Map.entry("Estimated disk usage is presented below. ", "预计磁盘占用情况如下。"),
                Map.entry("Consider freeing up more disk space before proceeding. ", "建议先释放更多磁盘空间后再继续。"),
                Map.entry("Confirm Change", "确认更改")
            ),
            Map.of(
                "Unable to resolve dependencies for \u0001: \u0001", "无法解析 \u0001 的依赖项：\u0001",
                "Unable to resolve dependencies for \u0001", "无法解析 \u0001 的依赖项",
                "Disk space that will be freed: \u0001", "将释放的磁盘空间：\u0001",
                "Estimated download size: \u0001", "预计下载大小：\u0001",
                "Estimated disk space to be additionally occupied on SDK partition after installation: \u0001", "安装后 SDK 分区预计额外占用的磁盘空间：\u0001"
            ),
            11, 5
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.debug.AndroidDebuggerSettingsUi",
            "7d0d18a0968e22eff0369e3bba6e0d1a21845183aca0ea34dc8b0a02ec2491bb",
            Map.of("Do not step into Android internal classes", "单步调试时不进入 Android 内部类"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.debuggers.coroutine.CoroutineDebuggerConfigurableUi",
            "5ecdfb4b51ada9414e533c7ee968f2e0bd65904dc4d61e69a9099b245754d9ad",
            Map.of("Enable coroutine debugger", "启用协程调试器"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.memorysettings.GradleComponent",
            "8993c331809adf4c0f214cac7e979b14a985c445baef7e554736c88789ad4db1",
            Map.of(
                "Daemon Heap Size Settings", "守护进程堆大小设置",
                "Gradle daemon max heap size:", "Gradle 守护进程最大堆大小：",
                "Kotlin daemon max heap size:", "Kotlin 守护进程最大堆大小："
            ),
            Map.of(),
            3, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.memorysettings.MemorySettingsConfigurable$MyComponent$2",
            "1801de27c750cd9daf35a0276cd86a62e72fc6702c2b9d69bf0500f3d278ca33",
            Map.of("%s - current", "%s - 当前"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.memorysettings.MemorySettingsConfigurable$MyComponent$3",
            "b3e6223adea8ba7c823ef23e58dc328fe725281cbe49c71e775cda9ae01f20f1",
            Map.of(
                "%s - current", "%s - 当前",
                "%s - default", "%s - 默认",
                "%s - recommended", "%s - 推荐"
            ),
            Map.of(),
            3, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.marketing.configurable.MarketingConfigurable",
            "ec00a9830a151838f72b6be241506d51364dda0a783111a45bddc2933144de38",
            Map.ofEntries(
                Map.entry("Communications", "消息与通知"),
                Map.entry("Fetching", "正在获取"),
                Map.entry("Receive relevant emails and notifications regarding Android Studio news and updates", "接收有关 Android Studio 新闻和更新的相关电子邮件与通知"),
                Map.entry("Applying", "正在应用"),
                Map.entry("This page requires a signed in Google account. ", "此页面需要登录 Google 账号。"),
                Map.entry("Sign in", "登录"),
                Map.entry("Authorize", "授权"),
                Map.entry("If you are currently opted into sharing usage statistics, that data will be linked to ", "如果你目前已选择共享使用情况统计信息，这些数据将关联到"),
                Map.entry("your Google Account and used to personalize communications in accordance with ", "你的 Google 账号，并用于根据以下政策提供个性化消息与通知："),
                Map.entry("Google's Privacy Policy", "Google 隐私权政策"),
                Map.entry("Error", "错误"),
                Map.entry("Retry", "重试"),
                Map.entry("Preferences for sharing usage statistics is available in ", "有关共享使用情况统计信息的偏好设置位于"),
                Map.entry("Data Sharing", "数据共享"),
                Map.entry("Android Studio was unable to save your communications preference.", "Android Studio 无法保存你的消息与通知偏好设置。")
            ),
            Map.of(
                "\u0001 communications preferences...", "\u0001消息与通知偏好设置…",
                "Authorized as \u0001", "已授权为 \u0001",
                "Signed in as \u0001, missing authorization. ", "已登录为 \u0001，缺少授权。"
            ),
            15, 3
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.declarative.intellij.focus.services.DeclarativeFocusConfigurable",
            "214dc5c7bdee4336a4c39675ee08ccdbcba03654e2791356600ebb8c8cb7448c",
            Map.of("Declarative Gradle Focus", "Gradle 声明式焦点"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.gct.login2.ui.onboarding.compose.CloudServicesChooserStepKt",
            "6ba05b2e94de3fd4e65ed9041316e77987c38ba18caf9afd031cd837841410d9",
            Map.of(
                "Sign in ", "登录 ",
                " Choose cloud services", " 选择云服务",
                "Enabling these features will grant new permissions to Android Studio.", "启用这些功能将向 Android Studio 授予新权限。",
                "More info", "更多信息",
                "Please choose the services and features you'd like to enable when you sign into Android Studio with your Google account.",
                "请选择使用 Google 账号登录 Android Studio 时要启用的服务和功能。"
            ),
            Map.of(),
            5, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.settingssync.onboarding.ChooseCategoriesStepPageKt",
            "598f0bd257ad54848cefda0d499ed7f39f532c5fa175bfbd6fae329208202ea4",
            Map.of(
                "Configure ", "配置 ",
                " Backup & Sync", " 备份与同步"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.vitals.VitalsLoginFeature$onboardingWizardEntry$1",
            "409af0477bfe555eab3cf299416b8f2bc799f087c66aeb543f4080336f3b6606",
            Map.of(
                "<b>Google Play:</b> Enable viewing Android Vitals crash reports", "<b>Google Play：</b>启用查看 Android Vitals 崩溃报告",
                "Google Play:", "Google Play：",
                " Enable viewing Android Vitals crash reports", " 启用查看 Android Vitals 崩溃报告",
                "Android Vitals is a Google Play service that helps you discover and address top stability issues for your app. Enable this service to access detailed crash reports from Android Vitals directly from the IDE.",
                "Android Vitals 是一项 Google Play 服务，可帮助你发现并解决应用的主要稳定性问题。启用此服务后，可直接从 IDE 中访问来自 Android Vitals 的详细崩溃报告。"
            ),
            Map.of(),
            4, 0
        );
        BytecodePatcher.report(LOG, "Android Studio settings and onboarding pages", count, 19);
    }
}
