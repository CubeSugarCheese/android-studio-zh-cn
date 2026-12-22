package local.studio.zh.patch;

import com.intellij.openapi.diagnostic.Logger;
import com.intellij.util.lang.UrlClassLoader;
import java.util.Map;

/** Localizes Android Studio dialogs, AVD, and Asset Studio UI. */
public final class AndroidDialogsPatch {
    private static final Logger LOG = Logger.getInstance(AndroidDialogsPatch.class);

    private AndroidDialogsPatch() {}

    public static void install(UrlClassLoader loader) {
        int count = 0;
        count += BytecodePatcher.patch(
            loader,
            "com.android.declarative.intellij.focus.ui.ProjectFocusDialog",
            "ebf42bb2697ccef169ea9b52c94166d2fa127fe8dcdb48a1becab4b9afd65c6e",
            Map.of(
                "Name", "名称",
                "Select modules", "选择模块",
                "All modules", "所有模块",
                "Select Modules", "选择模块"
            ),
            Map.of(),
            5, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.adddevicedialog.DeviceDetailsKt",
            "bc91dadc688812dd0237ac82d065cfcc10c9877b5e9033573de46ac23b4cf0b8",
            Map.ofEntries(
                Map.entry("Android Open Source", "Android 开源项目"),
                Map.entry("Download", "下载"),
                Map.entry("Device", "设备"),
                Map.entry("API Level", "API 级别"),
                Map.entry("Supported API Levels", "支持的 API 级别"),
                Map.entry("System Image", "系统映像"),
                Map.entry("Services", "服务"),
                Map.entry("Translated ABI", "转译 ABI"),
                Map.entry("Screen", "屏幕"),
                Map.entry("Resolution", "分辨率"),
                Map.entry("Density", "像素密度"),
                Map.entry("None", "无")
            ),
            Map.of("\u0001 will be downloaded", "将下载 \u0001"),
            13, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.avd.AdditionalSettingsPanelKt",
            "04be19173bafdd0828c03aeaadcb02a703355e7fd4a4d89cd36d9d6e52f6426a",
            Map.ofEntries(
                Map.entry("Device skin", "设备外观"),
                Map.entry("Camera", "相机"),
                Map.entry("Network", "网络"),
                Map.entry("Startup", "启动"),
                Map.entry("Emulated Performance", "模拟性能"),
                Map.entry("Specify a RAM value", "请指定 RAM 大小"),
                Map.entry("RAM value is too large", "RAM 值过大"),
                Map.entry("Specify a VM heap size", "请指定 VM 堆大小"),
                Map.entry("VM heap size is too large", "VM 堆大小过大"),
                Map.entry("Optimal", "最佳"),
                Map.entry("Preferred ABI", "首选 ABI"),
                Map.entry("Front", "前置"),
                Map.entry("Rear", "后置"),
                Map.entry("Speed", "速度"),
                Map.entry("Sets the initial state of the simulated network transfer rate used by the AVD. The network speed can also be adjusted in the emulator.", "设置 AVD 使用的模拟网络传输速率初始状态，也可以在模拟器中随时调整网络速度。"),
                Map.entry("Latency", "延迟"),
                Map.entry("Sets the initial state of the simulated network transfer latency used by the AVD. Latency is the delay in processing data across the network. The network latency can also be adjusted in the emulator.", "设置 AVD 使用的模拟网络传输延迟初始状态，也可以在模拟器中随时调整网络延迟。"),
                Map.entry("Orientation", "方向"),
                Map.entry("Default boot", "默认启动方式"),
                Map.entry("CPU cores", "CPU 核心数"),
                Map.entry("Graphics acceleration", "图形加速"),
                Map.entry("The amount of RAM on the AVD. This RAM is allocated from the host system while the AVD is running. Larger amounts of RAM will allow the AVD to run more applications, but have a greater impact on the host system.", "AVD 可用的 RAM 大小。AVD 运行时会从宿主机分配此内存；更大的 RAM 可运行更多应用，但对宿主机资源的占用也会增加。"),
                Map.entry("VM heap size", "VM 堆大小"),
                Map.entry("The amount of RAM available to the Java virtual machine (VM) to allocate to running apps on the AVD. A larger VM heap allows applications to run longer between garbage collection events.", "可供 Java 虚拟机（VM）分配给 AVD 中运行应用的 RAM 大小。更大的 VM 堆可延长应用在垃圾回收之间的运行时间。")
            ),
            Map.of(
                "RAM must be at least \u0001. Recommendation is \u0001.", "RAM 至少需要 \u0001，建议为 \u0001。",
                "VM heap must be at least \u0001", "VM 堆至少需要 \u0001"
            ),
            26, 2
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.avd.StorageGroupKt",
            "9783432b527420e88306a7782319fd99b3a532c5e72d2e2912d6978f7e09699e",
            Map.of(
                "Storage", "存储",
                "Internal storage", "内部存储",
                "The amount of non-removable space available to store data on the AVD", "AVD 上可用于存储数据的不可移除空间大小",
                "Expanded storage", "扩展存储",
                "Warning", "警告",
                "Modifying storage size erases existing content", "修改存储大小会清除现有内容",
                "Specify an internal storage value", "请指定内部存储大小",
                "Internal storage is too large", "内部存储空间过大",
                "Specify an SD card size", "请指定 SD 卡大小",
                "SD card size is too large", "SD 卡大小过大"
            ),
            Map.of(
                "Internal storage must be at least \u0001", "内部存储至少需要 \u0001",
                "The SD card must be at least \u0001", "SD 卡至少需要 \u0001"
            ),
            10, 2
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.ui.CreateDiagnosticReportDialog",
            "f7d29430c22bfe25df04d646aeb197ac39864c4b0d9322e2ab85fd9a53838850",
            Map.ofEntries(
                Map.entry("Collect Logs and Diagnostics Data", "收集日志和诊断数据"),
                Map.entry("Files to include:", "要包含的文件："),
                Map.entry("Some account and system information may be sent to Google. We will use the information you give us to help address technical issues and to improve our services,", "部分账号和系统信息可能会发送给 Google。我们将使用你提供的信息来帮助解决技术问题并改进我们的服务，"),
                Map.entry("subject to our privacy policy and terms of service.", "具体受我们的隐私权政策和服务条款约束。"),
                Map.entry("Privacy Policy", "隐私权政策"),
                Map.entry("Terms of Service", "服务条款"),
                Map.entry("I agree to the terms above.", "我同意上述条款。"),
                Map.entry("No files are currently selected.", "当前未选择任何文件。"),
                Map.entry("Creating Diagnostics Report...", "正在创建诊断报告…"),
                Map.entry("Attached Files", "附加文件"),
                Map.entry("Save Diagnostic Report As", "将诊断报告另存为"),
                Map.entry("Choose a location for saving the diagnostic report", "选择保存诊断报告的位置"),
                Map.entry("Unable to load file contents", "无法加载文件内容"),
                Map.entry("Select a file to preview its contents", "选择文件以预览其内容")
            ),
            Map.of(),
            15, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "org.jetbrains.android.refactoring.UnusedResourcesDialog",
            "7e5837647a0d37e00662908d4435638fccc9f419faca8fb687ea907db3e6fc9c",
            Map.of(
                "Remove Unused Resources", "移除未使用的资源",
                "Search entire project", "搜索整个项目",
                "To restrict the scope, open a resource file or select some files/directories in the Project tool window, and then invoke the refactoring.",
                "要限制范围，请打开资源文件或在“项目”工具窗口中选择部分文件/目录后再调用此重构。",
                "Delete unused @id declarations too", "同时删除未使用的 @id 声明"
            ),
            Map.of("When unchecked, \u0001.", "取消勾选时，\u0001。"),
            5, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.refactoring.modularize.AndroidModularizeDialog",
            "608832d2d583d72cf0cbfcdd186a232dbfb772876b33000c375892ac4800fa30",
            Map.of(
                "Modularize", "模块化",
                "%2$d top-level declarations, ", "%2$d 个顶层声明，"
            ),
            Map.of("Move %1$d classes, \u0001and %3$d resources to:", "将 %1$d 个类、\u0001及 %3$d 个资源移动到："),
            2, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.refactoring.modularize.PreviewDialog",
            "768f088ff9449de079003b445a4c9d9d979d9d82679f94ed3b9bfdaefee184b7",
            Map.of("Modularize: Preview Classes and Resources to Be Moved", "模块化：预览将要移动的类和资源"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.util.DependencyConfirmationDialog",
            "00c502317f32ddbb88b47fc8d770d91e7567ce466eae3c7f01c39fa81ac410e1",
            Map.of(
                "Accept Changes", "接受更改",
                "Performing this action will make the following changes to your project:", "执行此操作将对你的项目进行以下更改："
            ),
            Map.of("Add \u0001 Dependency", "添加 \u0001 依赖项"),
            2, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.stats.BenchmarkSurveyDialog",
            "4d090fca6f10b85afb935333c6e6f56753eafaeac7a7869caed94a50d4072350",
            Map.of(
                "Take the Android Studio Survey", "参与 Android Studio 问卷调查",
                "Help us improve Android Studio by taking a survey.", "参与调查，帮助我们改进 Android Studio。",
                "You will be directed to a Qualtrics survey in your default browser. You may", "系统将在默认浏览器中打开 Qualtrics 调查页面，你可以",
                "complete the survey at your convenience.", "在方便时填写完成。",
                "Open survey", "打开问卷",
                "Ask again later", "稍后再询问"
            ),
            Map.of(),
            6, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.execution.common.debug.impl.java.AndroidJavaDebugger",
            "c05962db0bc41c1da940a11e9a8b5e1ef8603414d58b8b0e32dc39f60fe57db1",
            Map.of("Java Only", "仅 Java"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.gct.login2.ui.GoogleLoginUsersPanel",
            "6557e016f9e75dd7442f5662ecdc7e662ab8b00f1382816dc2c51a6c51aacd28",
            Map.of(
                "Sign Out All", "全部退出登录",
                "Sign Out", "退出登录",
                "Manage Accounts...", "管理账号…",
                "Integrations", "集成服务",
                "Enable integrations...", "启用集成服务…",
                "Other accounts", "其他账号",
                "Sign in to access Google services that\naccelerate your daily developer workflow.", "登录以访问可加速你日常开发\n工作流的 Google 服务。",
                "Learn more", "了解更多",
                "Sign In", "登录",
                "Google Accounts", "Google 账号"
            ),
            Map.of(),
            10, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.gct.login2.ui.UsersListCellRenderer",
            "97d498c100f1b26f563a13db8fe9d2083271ddd2897eb4495ab1b56ebd0cfa88",
            Map.of("Currently active", "当前活动账号"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.updater.configure.EditSourceDialog",
            "931e685d0e2c36ce1e2e6630160d8d6f4daa6517deecdbe0e757f8db1e28b59d",
            Map.of(
                "An update site with this URL already exists", "使用此 URL 的更新站点已存在",
                "Custom Update Site", "自定义更新站点",
                "Login:", "登录名：",
                "Name:", "名称：",
                "Password:", "密码：",
                "Please enter the Name and URL of the addon.xml for the update site", "请输入更新站点的名称以及 addon.xml 的 URL",
                "URL is invalid", "URL 无效",
                "URL:", "URL：",
                "Use Authentication", "使用身份验证"
            ),
            Map.of(),
            9, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "org.jetbrains.android.actions.AndroidProcessChooserDialog",
            "9edf4fd660903312574fc08801eba2803cc86c7fa9ca714b6c503e48b34c2624",
            Map.of(
                "Choose Process", "选择进程",
                "Debug Type:", "调试类型：",
                "Select a process to attach to:", "选择要附加到的进程：",
                "Show all processes", "显示所有进程",
                "Use Android Debugger Settings from:", "使用以下配置中的 Android 调试器设置：",
                "[Use default settings]", "[使用默认设置]"
            ),
            Map.of(),
            6, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "org.jetbrains.android.actions.AndroidProcessChooserDialog$MyProcessTreeCellRenderer",
            "dfda60a914083412e227b9f26b4e4863370bb98bf99cf5079f67ceb4f3797558",
            Map.of(),
            Map.of(" (user \u0001)", "（用户 \u0001）"),
            0, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "org.jetbrains.android.actions.CreateResourceFileDialog",
            "c6c5da7129237e7e2b69afc8c0c25b67eef2b7908a7d2b071417dc98ca6fa0f4",
            Map.of(
                "Directory name:", "目录名称：",
                "File name:", "文件名称：",
                "Module:", "模块：",
                "Pressing Up or Down arrows while in editor changes the kind", "在输入框中按向上或向下方向键可更改类型",
                "Resource type:", "资源类型：",
                "Root element:", "根元素：",
                "Source set:", "源代码集："
            ),
            Map.of(),
            7, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "org.jetbrains.android.actions.CreateXmlResourceDialog",
            "fd5d5c1a0ca3514f78c37d1dee8d6360667290567dadb42609fe8103c0bca059",
            Map.of(
                "Resource name is not specified", "未指定资源名称",
                "File name is not specified", "未指定文件名称",
                "Directories are not selected", "未选择目录",
                "Module is not specified", "未指定模块"
            ),
            Map.of(
                "\u0001 is not correct resource name", "\u0001 不是有效的资源名称",
                "File \u0001 is not XML file", "文件 \u0001 不是 XML 文件",
                "resource '\u0001' already exists in \u0001with a different value.", "资源“\u0001”已存在于 \u0001 中且具有不同的值。"
            ),
            4, 3
        );
        count += BytecodePatcher.patch(
            loader,
            "org.jetbrains.android.actions.NewAndroidComponentDialog",
            "2399f6217f344dc4a45fd71a9f3fa90e8502824c125bfc995cdeb2dbc22639f3",
            Map.of(
                "Create layout file", "创建布局文件",
                "Kind:", "类型：",
                "Label:", "标签：",
                "Mark as startup Activity", "标记为启动 Activity",
                "Name:", "名称：",
                "Pressing Up or Down arrows while in editor changes the kind", "在输入框中按向上或向下方向键可更改类型"
            ),
            Map.of(),
            6, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.editors.strings.MultilineStringEditorDialog",
            "f281f1cb4c6a96b74a3a575a8f057ec5cc7db636d0293ff729e22d18c102e531",
            Map.of(
                "Default Value:", "默认值：",
                "Translation:", "译文："
            ),
            Map.of(
                "Key: \u0001", "键：\u0001",
                "Translation for \u0001", "\u0001 的译文"
            ),
            2, 2
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.editors.strings.action.NewStringKeyDialog",
            "75c88b09772fac6775b4a3cc17db7b5e345e40e89050aaea4f952d1f8947d1ca",
            Map.of(
                "Add Key", "添加键",
                "Default Value cannot be empty", "默认值不能为空",
                "Default Value:", "默认值：",
                "Key cannot be empty", "键不能为空",
                "Key:", "键：",
                "Resource Folder:", "资源文件夹："
            ),
            Map.of(
                "\u0001 already exists in \u0001", "\u0001 已存在于 \u0001 中"
            ),
            6, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.ui.resourcemanager.importer.ResourceImportDialog",
            "6d13e4631663c5af42c1151067902b56f0fa8dd8b32c00293d07778c92f8d4c0",
            Map.of(
                "Import", "导入",
                "Import drawables", "导入可绘制对象",
                "Import more files", "导入更多文件",
                "Resource Explorer", "资源管理器"
            ),
            Map.of(),
            4, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.backup.BackupDialog",
            "7ab4c119c74d0294f5cb4b53a73c0c847acd83ab2290bfd9eda2e1cd868471be",
            Map.of(
                "App-data won't be backed up as allowBackup property is false.<br>\nBackup may contain Restore Keys, if present for the app.<br>\n(<a href='learn-more'>Learn more</a>, <a href='enable-backup'>Enable in manifest</a>)",
                "由于 allowBackup 属性为 false，因此不会备份应用数据。<br>\n如果应用存在恢复密钥，备份中可能仍包含这些密钥。<br>\n（<a href='learn-more'>了解详情</a>，<a href='enable-backup'>在清单中启用</a>）",
                "App-data won't be backed up as allowBackup property is false.<br>\nRestore Keys backup is not supported via this tool for Cloud.<br>\nbackup type. (<a href='learn-more'>Learn more</a>, <a href='enable-backup'>Enable in manifest</a>)",
                "由于 allowBackup 属性为 false，因此不会备份应用数据。<br>\n此工具不支持为云端备份类型备份恢复密钥。<br>\n（<a href='learn-more'>了解详情</a>，<a href='enable-backup'>在清单中启用</a>）",
                "Application ID:", "应用 ID：",
                "Backup App Data", "备份应用数据",
                "Backup file:", "备份文件：",
                "Backup type:", "备份类型："
            ),
            Map.of(),
            6, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.backup.PostBackupDialog",
            "6090994529d41a1bd0637564b39638d23fbb0b0c349176c0f468d452c9ff67dc",
            Map.of(
                "Add To Run Configuration", "添加到运行配置",
                "Add to a new run configuration", "添加到新的运行配置",
                "Add to existing run configuration", "添加到现有运行配置",
                "Edit Configuration", "编辑配置",
                "Open run configuration when done", "完成后打开运行配置",
                "Set as current run configuration", "设为当前运行配置"
            ),
            Map.of(),
            6, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "org.jetbrains.android.refactoring.ExtractStyleDialog",
            "63b6d46ef44ff7e417785f564bfd1b5fffc6e3b1f9ae8f3f43bbacae07cc9909",
            Map.of(
                "Attributes:", "属性：",
                "Launch 'Use Style Where Possible' refactoring after the style is extracted", "提取样式后启动“尽可能使用样式”重构",
                "Module:", "模块：",
                "Select All", "全选",
                "Style name:", "样式名称：",
                "Unselect All", "取消全选",
                "incorrect style name", "样式名称不正确",
                "specify a module with resources", "请指定包含资源的模块",
                "specify module", "请指定模块",
                "specify style name", "请指定样式名称"
            ),
            Map.of(),
            10, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "org.jetbrains.android.refactoring.AndroidFindStyleApplicationsDialog",
            "1dc7054a04201c2f5bc20baec6894fabcddb4286bfe8d49a195e09a8f7d0037f",
            Map.of(
                "Current file", "当前文件",
                "Whole project", "整个项目"
            ),
            Map.of(
                "File '\u0001'", "文件“\u0001”",
                "Choose a scope where to search possible applications of style '\u0001'", "选择要搜索样式“\u0001”可能应用位置的范围"
            ),
            2, 2
        );
        count += BytecodePatcher.patch(
            loader,
            "org.jetbrains.android.AndroidResourceFileSafeDeleteProcessor",
            "a6fdea2fbfbf5323a12f5c9a4a2f7195b5bfae44bcbe30069178808550ca45b3",
            Map.of(
                "Delete alternative resource files for other configurations?", "是否删除其他配置对应的备用资源文件？",
                "Delete", "删除"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "org.jetbrains.android.uipreview.ChooseClassDialog",
            "0e9e8ead5d200083e00221cb5d6beff4145dc41ea00b520c28dbeb6235edbdb8",
            Map.of(
                "Show library classes", "显示库类",
                "%1$s are not available while indices are updating.", "正在更新索引，%1$s 暂不可用。"
            ),
            Map.of(
                "No \u0001 Found", "未找到 \u0001",
                "You must first create one or more \u0001 in code", "你必须先在代码中创建一个或多个 \u0001"
            ),
            2, 2
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.sdk.SelectSdkDialog",
            "9ed869426a12f59c1e8348ad22f2774f166a0c57bd0d88320e7d023d0f089f63",
            Map.ofEntries(
                Map.entry("Android SDK path not specified.", "未指定 Android SDK 路径。"),
                Map.entry("If you do not have a JDK installed, you can obtain one ", "如果尚未安装 JDK，可在此处获取："),
                Map.entry("If you do not have the Android SDK, you can obtain it from ", "如果尚未安装 Android SDK，可从以下地址获取："),
                Map.entry("Invalid Android SDK path:<br>%1$s", "无效的 Android SDK 路径：<br>%1$s"),
                Map.entry("Invalid JDK path.", "无效的 JDK 路径。"),
                Map.entry("Please provide the path to a Java Development Kit (JDK) installation.", "请提供 Java 开发工具包 (JDK) 的安装路径。"),
                Map.entry("Please provide the path to the Android SDK.", "请提供 Android SDK 的路径。"),
                Map.entry("Select Android SDK Home", "选择 Android SDK 主目录"),
                Map.entry("Select Android SDK:", "选择 Android SDK："),
                Map.entry("Select JDK Home", "选择 JDK 主目录"),
                Map.entry("Select Java JDK:", "选择 Java JDK："),
                Map.entry("Select SDKs", "选择 SDK"),
                Map.entry("here", "这里")
            ),
            Map.of(),
            13, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "org.jetbrains.android.compiler.artifact.NewKeyStoreDialog",
            "81c16abae1b785be4a05b681a6870f40a7b8196318112aca0100a45ceb1d6aa6",
            Map.of(
                "Confirm:", "确认：",
                "Key", "密钥",
                "Key store path:", "密钥库路径：",
                "New Key Store", "新建密钥库",
                "Password:", "密码：",
                "Specify key store path", "指定密钥库路径"
            ),
            Map.of(),
            6, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.appinspection.inspectors.network.view.details.HeaderRuleDialog",
            "751e1701dcab1bcf016c1e94a218c9ad6349ed9b63488800d728f1e2a34cb0ca",
            Map.ofEntries(
                Map.entry("Header name:", "标头名称："),
                Map.entry("Header value:", "标头值："),
                Map.entry("New header name:", "新标头名称："),
                Map.entry("Value:", "值："),
                Map.entry("Find by", "查找条件"),
                Map.entry("Header name matching is case insensitive. Regex that selects for case will have the case selection ignored", "标头名称匹配不区分大小写。选择区分大小写的正则表达式将忽略大小写设置"),
                Map.entry("Header value match is case sensitive", "标头值匹配区分大小写"),
                Map.entry("Replace with", "替换为"),
                Map.entry("Add new header", "添加新标头"),
                Map.entry("Edit existing header", "编辑现有标头"),
                Map.entry("Header Rule", "标头规则"),
                Map.entry("Please provide a non-empty header name", "请提供非空的标头名称"),
                Map.entry("Please select a header name or value to replace", "请选择要替换的标头名称或值")
            ),
            Map.of(),
            15, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.run.editor.ApplicationRunParameters",
            "b2963fade8296335b22e02853043b6945452c4e058ebdd805e326e881762297d",
            Map.ofEntries(
                Map.entry("Options to 'pm install' command", "传递给 'pm install' 命令的选项"),
                Map.entry("Options to 'am start' command", "传递给 'am start' 命令的选项"),
                Map.entry("Installation Options", "安装选项"),
                Map.entry("Deploy:", "部署："),
                Map.entry("&Artifact", "构件(&A)"),
                Map.entry("Install for all users (if already installed, will only update for existing users)", "为所有用户安装（如果已安装，则仅针对现有用户更新）"),
                Map.entry("&Install Flags", "安装标志(&I)"),
                Map.entry("Launch Options", "启动选项"),
                Map.entry("Launch:", "启动："),
                Map.entry("Launch &Flags", "启动标志(&F)"),
                Map.entry("Always install with package manager (disables deploy optimizations on Android 11 and later)", "始终使用软件包管理器安装（在 Android 11 及更高版本上停用部署优化）"),
                Map.entry("Skip bytecode verification for debuggable apps on Android 15 (SDK 35) and higher", "在 Android 15 (SDK 35) 及更高版本上跳过可调试应用的字节码验证"),
                Map.entry("Clear app storage before deployment", "部署前清除应用存储空间")
            ),
            Map.of(),
            13, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.run.SigningConfigSelectorDialog",
            "13594108ba0a9af8ad3571921262e59cbc2cbf5156424bf4cfadde2c7aae6faf",
            Map.of(
                "Select Signing Config", "选择签名配置",
                "<unnamed>", "<未命名>",
                "Debug keys should be strictly used for development purposes only.", "调试密钥应严格仅用于开发目的。",
                "Learn more", "了解详情"
            ),
            Map.of(),
            4, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.AndroidSdkCompatibilityDialog",
            "ce97cd0636edf3e407e411cf3bc58c0fe3df0cb5dc6d0d54662cd21053d79714",
            Map.of(
                "For more details, please refer to the ", "如需更多详情，请参阅",
                "Android Studio documentation", "Android Studio 文档"
            ),
            Map.of(
                "Affected modules: \u0001", "受影响的模块：\u0001",
                " (and \u0001 more)", "（以及其他 \u0001 个）"
            ),
            2, 2
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.npw.assetstudio.ui.IconPickerDialog",
            "94c8002a491a77e2d3be561da9252e87ed4890098d7b79bf5010e915bf628581",
            Map.of(
                "Select Icon", "选择图标",
                "These icons are available under the ", "这些图标基于以下许可提供：",
                "Find", "查找",
                "Loading icons...", "正在加载图标…",
                "Styles", "样式",
                "Categories", "分类"
            ),
            Map.of(),
            8, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.npw.assetstudio.ui.ConfigureAdaptiveIconPanel",
            "f5be8d75a10c929a1da8fa0f2806e5b2f1fa43f20371033cf4cf317dd8346c5c",
            Map.ofEntries(
                Map.entry("Project must be built with SDK 26 or later to use adaptive icons", "项目必须使用 SDK 26 或更高版本构建才能使用自适应图标"),
                Map.entry("Foreground layer name must be set", "必须设置前景层名称"),
                Map.entry("Background layer name must be set", "必须设置背景层名称"),
                Map.entry("Foreground layer must have a name distinct from the icon name", "前景层名称必须与图标名称不同"),
                Map.entry("Background layer must have a name distinct from the icon name", "背景层名称必须与图标名称不同"),
                Map.entry("Background and foreground layers must have distinct names", "背景层和前景层必须使用不同的名称"),
                Map.entry("Monochrome layer name must be set", "必须设置单色层名称"),
                Map.entry("Monochrome layer must have a name distinct from the icon name", "单色层名称必须与图标名称不同"),
                Map.entry("Monochrome and foreground layers must have distinct names", "单色层和前景层必须使用不同的名称"),
                Map.entry("Monochrome and background layers must have distinct names", "单色层和背景层必须使用不同的名称"),
                Map.entry("Monochrome scale", "单色缩放"),
                Map.entry("Foreground scale", "前景缩放"),
                Map.entry("Background scale", "背景缩放"),
                Map.entry("Name:", "名称："),
                Map.entry("The filename which will be used for these icons.", "用于这些图标的文件名。"),
                Map.entry("Options", "选项"),
                Map.entry("Legacy Icon (API ≤ 25)", "旧版图标 (API ≤ 25)"),
                Map.entry("Generate:", "生成："),
                Map.entry("Yes", "是"),
                Map.entry("Generate legacy icon (API ≤ 25)", "生成旧版图标 (API ≤ 25)"),
                Map.entry("No", "否"),
                Map.entry("Shape:", "形状："),
                Map.entry("The shape of the launcher icon's backdrop.", "启动器图标背景的形状。"),
                Map.entry("Round Icon (API = 25)", "圆形图标 (API = 25)"),
                Map.entry("Generate round icon (API 25)", "生成圆形图标 (API 25)"),
                Map.entry("Google Play Store Icon", "Google Play 商店图标"),
                Map.entry("Generate icon for Google Play Store (512x512)", "生成 Google Play 商店图标 (512x512)"),
                Map.entry("Icon Format", "图标格式"),
                Map.entry("Format:", "格式："),
                Map.entry("Generate WebP icons", "生成 WebP 图标"),
                Map.entry("Generate PNG icons", "生成 PNG 图标"),
                Map.entry("Background Layer", "背景层"),
                Map.entry("Layer name:", "图层名称："),
                Map.entry("Source Asset", "源资源"),
                Map.entry("Asset type:", "资源类型："),
                Map.entry("Image", "图像"),
                Map.entry("Select an image, e.g. PNG, SVG, PSD, or a drawable from disk to generate Android icons for your app.", "从磁盘选择图像（例如 PNG、SVG、PSD 或可绘制对象）以生成应用图标。"),
                Map.entry("Color", "颜色"),
                Map.entry("Select from a background color for the Android icons for your app.", "为应用图标选择背景颜色。"),
                Map.entry("Path:", "路径："),
                Map.entry("Color:", "颜色："),
                Map.entry("Scaling", "缩放"),
                Map.entry("Trim:", "裁剪："),
                Map.entry("Remove any transparent space from around your source asset before rendering to icon.", "在渲染为图标前移除源资源周围的透明空白。"),
                Map.entry("Leave the original asset unmodified.", "保持原始资源不变。"),
                Map.entry("Resize:", "调整大小："),
                Map.entry("Resize the original asset using the specified scaling factor (in percent). This happens after any trimming.", "使用指定的缩放比例（百分比）调整原始资源大小（在裁剪之后执行）。"),
                Map.entry("Foreground Layer", "前景层"),
                Map.entry("Clip art", "剪贴画"),
                Map.entry("Select from a list of clipart choices to generate Android icons for your app.", "从剪贴画列表中选择以生成应用图标。"),
                Map.entry("Text", "文本"),
                Map.entry("Enter text which will be rendered into Android icons for your app.", "输入将渲染到应用图标中的文本。"),
                Map.entry("Clip art:", "剪贴画："),
                Map.entry("Text:", "文本："),
                Map.entry("Monochrome", "单色"),
                Map.entry("None", "无"),
                Map.entry("Circle", "圆形"),
                Map.entry("Square", "方形"),
                Map.entry("Vertical", "垂直"),
                Map.entry("Horizontal", "水平")
            ),
            Map.of(),
            107, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.fonts.MoreFontsDialog",
            "3b89d74cf53f00f48fbdbaf74941b81b739cfd8d6521259ee7d252ef02a3b58e",
            Map.ofEntries(
                Map.entry("Resources", "资源"),
                Map.entry("Font list", "字体列表"),
                Map.entry("These fonts are available under the ", "这些字体基于以下许可提供："),
                Map.entry("Loading fonts...", "正在加载字体…"),
                Map.entry("Please select a font family on the left", "请在左侧选择一个字体系列"),
                Map.entry("Please select a specific font among the previewed fonts on the right", "请在右侧预览的字体中选择一个具体字体"),
                Map.entry("Could not create font resource file", "无法创建字体资源文件"),
                Map.entry("Source", "来源"),
                Map.entry("Fonts", "字体"),
                Map.entry("Preview", "预览"),
                Map.entry("Font Name:", "字体名称："),
                Map.entry("Create downloadable font", "创建可下载字体"),
                Map.entry("Add font to project", "将字体添加到项目"),
                Map.entry("A font name must be specified", "必须指定字体名称"),
                Map.entry("No fonts available", "没有可用字体")
            ),
            Map.of(
                "A font named: \"\u0001\" already exists", "名为“\u0001”的字体已存在",
                "Font Name: \u0001", "字体名称：\u0001"
            ),
            17, 2
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.flags.StudioFlagsDialog",
            "7d4ecfaa45ed43d40f3fe9861e4d7ef2e3f1d87f7f15914b291d8b1a29d3311f",
            Map.of(
                "Edit Studio Flags", "编辑 Studio 标志",
                "Reset to default", "重置为默认"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.avdmanager.ui.DeviceDefinitionPreview",
            "319f50009e2eaaa576f398b3b5fc4e673d5a5dfbe57a3c22be771ca58f86e43d",
            Map.of(
                "No Device Selected", "未选择设备",
                "Density:", "像素密度：",
                "Size:", "尺寸：",
                "Ratio:", "宽高比：",
                "This device resizes to:", "此设备可调整为：",
                "Phone (1080 x 2400 @ 420dpi)", "手机 (1080 x 2400 @ 420dpi)",
                "Foldable (2208 x 1840 @ 420dpi)", "折叠屏 (2208 x 1840 @ 420dpi)",
                "Tablet (1920 x 1200 @ 240dpi)", "平板电脑 (1920 x 1200 @ 240dpi)"
            ),
            Map.of(
                "Folded: \u0001x\u0001", "折叠：\u0001x\u0001",
                "Rolled in: \u0001x\u0001", "卷起：\u0001x\u0001",
                "Rolled out: \u0001x\u0001", "展开：\u0001x\u0001"
            ),
            10, 3
        );
        BytecodePatcher.report(LOG, "Android Studio dialogs, AVD, and Asset Studio UI", count, 39);
    }
}
