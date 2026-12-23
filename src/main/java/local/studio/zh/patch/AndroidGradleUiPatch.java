package local.studio.zh.patch;

import com.intellij.openapi.diagnostic.Logger;
import com.intellij.util.lang.UrlClassLoader;
import java.util.Map;

/** Localizes Build Analyzer, Upgrade Assistant, and Project Structure UI. */
public final class AndroidGradleUiPatch {
    private static final Logger LOG = Logger.getInstance(AndroidGradleUiPatch.class);

    private AndroidGradleUiPatch() {}

    public static void install(UrlClassLoader loader) {
        int count = 0;
        count += BytecodePatcher.patch(
            loader,
            "com.android.build.attribution.ui.view.BuildOverviewPageView",
            "2835628152fefb777dcbd02f91df213cd144f2ec2822fffcd3624042e1e2fcd2",
            Map.ofEntries(
                Map.entry("<b>Common views into this build</b>", "<b>此构建的常用视图</b>"),
                Map.entry("Tasks impacting build duration", "影响构建时长的任务"),
                Map.entry("Plugins with tasks impacting build duration", "包含影响构建时长任务的插件"),
                Map.entry("All warnings", "所有警告"),
                Map.entry("<b>Gradle Daemon Memory Utilization</b>", "<b>Gradle 守护进程内存使用情况</b>"),
                Map.entry("To reduce the amount of time spent on garbage collection, please consider increasing the Gradle daemon heap size.<br/>", "为减少垃圾回收耗费的时间，建议增大 Gradle 守护进程的堆大小。<br/>"),
                Map.entry("You can change the Gradle daemon heap size on the memory settings page.", "你可以在“内存设置”页面修改 Gradle 守护进程的堆大小。"),
                Map.entry("Fine tune your JVM", "微调你的 JVM"),
                Map.entry("Don't show this again", "不再显示"),
                Map.entry("Optimize this", "优化此项"),
                Map.entry("Files download", "文件下载"),
                Map.entry("Click OK to hide this warning in future builds.", "点击“确定”以在后续构建中隐藏此警告。"),
                Map.entry("Confirm Warning Suppression", "确认屏蔽警告")
            ),
            Map.of(
                "\u0001 (\u0001) of your build’s time was dedicated to garbage collection during this build.<br/>",
                "本次构建中共有 \u0001（\u0001）的时间用于垃圾回收。<br/>",
                "\n      |The default garbage collector was used in this build running with JDK \u0001.<br/>\n      |Note that the default GC was changed starting with JDK 9. This could impact your build performance by as much as 10%.<br/>\n      |<b>Recommendation:</b> \u0001.<br/>\n      |\u0001.\n    ",
                "\n      |本次构建在 JDK \u0001 上使用了默认垃圾回收器。<br/>\n      |请注意，默认 GC 自 JDK 9 起已更改，这可能会对构建性能造成最高 10% 的影响。<br/>\n      |<b>建议：</b>\u0001。<br/>\n      |\u0001。\n    ",
                "\n<b>Build finished on \u0001</b><br/>\nTotal build duration was \u0001<br/>\n<br/>\nIncludes:<br/>\nBuild configuration: \u0001\u0001<br/>\nCritical path tasks execution: \u0001<br/>\n\u0001\n    ",
                "\n<b>构建完成时间：\u0001</b><br/>\n总构建时长：\u0001<br/>\n<br/>\n包含：<br/>\n构建配置：\u0001\u0001<br/>\n关键路径任务执行：\u0001<br/>\n\u0001\n    "
            ),
            13, 3
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.build.attribution.ui.view.TasksPageView",
            "8a16eb9cdfa5ed409f6a4e93572c98af3560757b926f1a7e6ee2d881ebb9381a",
            Map.ofEntries(
                Map.entry("Group by plugin", "按插件分组"),
                Map.entry("Android/Java/Kotlin Plugin", "Android/Java/Kotlin 插件"),
                Map.entry("The task belongs to the Android Gradle plugin, Java Gradle plugin, or Kotlin Gradle plugin", "该任务属于 Android Gradle 插件、Java Gradle 插件或 Kotlin Gradle 插件"),
                Map.entry("Other Plugin", "其他插件"),
                Map.entry("The task belongs to a third-party or custom plugin, such as a plugin you applied after creating a new project using Android Studio", "该任务属于第三方或自定义插件，例如在使用 Android Studio 创建项目后应用的插件"),
                Map.entry("Project Customization", "项目自定义"),
                Map.entry("The task does not belong to a plugin. For example, task that you might define within your build.gradle files", "该任务不属于任何插件，例如在 build.gradle 文件中自定义的任务"),
                Map.entry("Build Analyzer only includes tasks that are part of the <b>critical path</b> for this build. These are the tasks you should investigate to optimize your build.", "构建分析器仅包含属于此次构建<b>关键路径</b>的任务。这些是你应当重点排查以优化构建的任务。"),
                Map.entry("This build ran without any tasks to process, or all tasks were already up to date.", "本次构建没有需要处理的任务，或所有任务均已是最新状态。"),
                Map.entry("Learn more about this build's performance:", "进一步了解此构建的性能："),
                Map.entry("All warnings", "所有警告"),
                Map.entry("Group by:", "分组方式：")
            ),
            Map.of(),
            12, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.build.attribution.ui.view.WarningsPageView",
            "a89c4022783d1cee977d8e3cdc1e2852751c505dad386855be9c310870643089",
            Map.of(
                "Group by plugin", "按插件分组",
                "This build has no warnings. To learn more about its performance, check out these views:", "本次构建没有任何警告。要进一步了解构建性能，请查看以下视图：",
                "Tasks impacting build duration", "影响构建时长的任务",
                "Plugins with tasks impacting build duration", "包含影响构建时长任务的插件"
            ),
            Map.of(),
            4, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.build.attribution.ui.panels.BuildAttributionPanelsKt",
            "13eb01ec088da798137225a028b043580649f7324eca2e560b5477edd2e1631f",
            Map.ofEntries(
                Map.entry("Gradle did not provide plugin information for this task due to Configuration cache being enabled and its entry being reused.", "由于启用了配置缓存并复用了缓存条目，Gradle 未提供此任务的插件信息。"),
                Map.entry("This task frequently determines build duration because of dependencies", "由于其输入/输出与其他任务之间的依赖关系，"),
                Map.entry("between its inputs/outputs and other tasks.", "此任务经常决定构建时长。"),
                Map.entry("This task occasionally determines build duration because of parallelism constraints", "由于核心数或同一模块中其他任务的并行限制，"),
                Map.entry("introduced by number of cores or other tasks in the same module.", "此任务有时会决定构建时长。"),
                Map.entry("Duration:", "时长："),
                Map.entry("Warnings", "警告"),
                Map.entry("No warnings found", "未发现警告"),
                Map.entry("Generate report", "生成报告"),
                Map.entry("Learn more", "了解详情"),
                Map.entry("Reason task ran", "任务运行原因"),
                Map.entry("No info", "无信息")
            ),
            Map.of(
                "Sub-project: \u0001", "子项目：\u0001",
                "Plugin: \u0001", "插件：\u0001",
                "Type: \u0001", "类型：\u0001",
                "Task Execution Categories: \u0001", "任务执行类别：\u0001",
                "Consider filing a bug to report this issue to the plugin developer. \u0001", "建议向插件开发者提交缺陷报告以反馈此问题。\u0001",
                "This task is impacted by \u0001 found in the \u0001 category.", "此任务受 \u0001（位于 \u0001 类别）的影响。",
                "<B>Recommendation:</B> \u0001", "<B>建议：</B>\u0001"
            ),
            12, 7
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.build.attribution.ui.view.details.TaskViewDetailPagesFactory",
            "567437411ecd69067d2508e46e0985631b57a0f5c197c2a2581e0bd0127a320b",
            Map.of(
                "Select page for details", "选择页面查看详情",
                "Total duration: ", "总时长：",
                "Warnings", "警告",
                "No warnings detected for this plugin.", "未检测到此插件的警告。",
                "Top 10 warnings shown below, you can find the full list in the tree on the left.", "下方显示前 10 条警告，完整列表可在左侧树中查看。",
                "Learn more", "了解详情"
            ),
            Map.of(
                "Number of tasks: \u0001", "任务数：\u0001",
                "No warnings detected for \u0001 category.", "未检测到 \u0001 类别的警告。",
                "Type: \u0001<BR/>Duration: \u0001", "类型：\u0001<BR/>时长：\u0001"
            ),
            6, 3
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.ui.ContentManagerImpl",
            "2b13a8364faaa76fd597674960ad7d429c929bfa69abf36bf130769f66617a00",
            Map.of(
                "Upgrade Assistant", "升级助手"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.ui.UpgradeAssistantView",
            "1f33025c23dcd0de0e1d3b2808e40dfe2e9902c70401b209fad7697f4f775bb5",
            Map.ofEntries(
                Map.entry("Refresh", "刷新"),
                Map.entry("Run selected steps", "运行所选步骤"),
                Map.entry("Show Usages", "显示用法"),
                Map.entry("<div><b>Caught exception</b></div>", "<div><b>捕获到异常</b></div>"),
                Map.entry("<p>Something went wrong (an internal exception occurred).  ", "<p>出现问题（发生了内部异常）。"),
                Map.entry("You should revert to a known-good state before doing anything else.</p>", "在执行其他操作前，建议先还原到已知的正常状态。</p>"),
                Map.entry("<p>The status message is:<br/>", "<p>状态消息：<br/>"),
                Map.entry("<div><b>Sync Failed</b></div>", "<div><b>同步失败</b></div>"),
                Map.entry("<p>The project failed to sync with the IDE.  You should revert<br/>", "<p>项目未能与 IDE 同步。在继续修改前，建议先还原<br/>"),
                Map.entry("to a known-good state before making further changes.</p>", "到已知的正常状态。</p>"),
                Map.entry("The error message from sync is:", "同步返回的错误消息为："),
                Map.entry("<div><b>Sync succeeded</b></div>", "<div><b>同步成功</b></div>"),
                Map.entry("<p>The upgraded project successfully synced with the IDE.  ", "<p>升级后的项目已成功与 IDE 同步。"),
                Map.entry("You should test that the upgraded project builds and passes its tests successfully before making further changes.</p>", "在进行进一步更改前，建议先测试升级后的项目能否正常构建并通过测试。</p>"),
                Map.entry("<p>The upgrade consisted of the following steps:</p>", "<p>本次升级包含以下步骤：</p>"),
                Map.entry("<br>performed by selecting those versions from the dropdown.</p>", "<br>通过从下拉菜单中选择对应版本来执行。</p>"),
                Map.entry("<br><br><div><b>This step is blocked</b>", "<br><br><div><b>此步骤已受阻</b>"),
                Map.entry("<br>The upgrade assistant is unable to upgrade this project. You can upgrade AGP", "<br>升级助手无法升级此项目。你可以手动完成所需的升级步骤列表来升级 AGP。"),
                Map.entry("<br>by manually completing the list of required upgrade steps.</div>", "</div>"),
                Map.entry("<div><b>Update from deprecated Android Gradle Plugin version</b></div>", "<div><b>从已弃用的 Android Gradle 插件版本更新</b></div>"),
                Map.entry(" (you may wish to do this in multiple steps)", "（你可能需要分多步完成）"),
                Map.entry("<div><b>Recommended project updates</b></div>", "<div><b>推荐的项目更新</b></div>"),
                Map.entry("<p>To prepare your project for future changes in the Android Gradle Plugin, we recommend<br/>executing additional update steps.", "<p>为让项目做好迎接 Android Gradle 插件未来变更的准备，建议<br/>执行以下额外更新步骤。"),
                Map.entry("<div><b>Updates available</b></div>", "<div><b>有可用更新</b></div>"),
                Map.entry("There may be more information about the sync failure in the", "关于同步失败的更多信息可在以下位置查看："),
                Map.entry("'Build' window", "“构建”窗口"),
                Map.entry("Revert Project Files", "还原项目文件"),
                Map.entry("Revert all project files to a state recorded just before running last upgrade.", "将所有项目文件还原到运行上次升级之前记录的状态。"),
                Map.entry("You can review the applied changes in the ", "你可以在以下位置查看已应用的更改："),
                Map.entry("'Local History' dialog", "“本地历史记录”对话框"),
                Map.entry("View the Android Gradle plugin ", "查看 Android Gradle 插件"),
                Map.entry("release notes", "发行说明"),
                Map.entry("preview release notes", "预览版发行说明")
            ),
            Map.of(
                "<div><b>Up-to-date for Android Gradle Plugin version \u0001</b></div>",
                "<div><b>Android Gradle 插件版本 \u0001 已是最新</b></div>",
                "<p>Upgrades to newer versions of Android Gradle Plugin (up to \u0001) can be",
                "<p>可升级至更高版本的 Android Gradle 插件（最高 \u0001），方式为",
                "<a href='\u0001'>Read more</a><icon src='AllIcons.Ide.External_link_arrow'>.",
                "<a href='\u0001'>阅读更多</a><icon src='AllIcons.Ide.External_link_arrow'>。",
                "  <a href='\u0001'>Read more</a><icon src='AllIcons.Ide.External_link_arrow'>.",
                "  <a href='\u0001'>阅读更多</a><icon src='AllIcons.Ide.External_link_arrow'>。",
                "<p>This project currently uses Android Gradle Plugin version \u0001, which<br/>will not be supported in future versions of Android Studio.  Update your project<br/>to version 8.0.0 or later",
                "<p>此项目当前使用 Android Gradle 插件版本 \u0001，未来版本的 Android Studio<br/>将不再支持此版本。请将项目更新至 8.0.0 或更高版本",
                "<p>To take advantage of the latest features, improvements and fixes, we<br/>recommend that you upgrade this project's Android Gradle Plugin from \u0001<br/>to \u0001.</p>",
                "<p>为了体验最新功能、改进和修复，建议将此项目的 Android Gradle 插件<br/>从 \u0001 升级至 \u0001。</p>"
            ),
            34, 6
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.ui.UpgradeAssistantView$hyperlinkLabel$1",
            "5eafb7ec57bb786d13c5e0c51fd9d1358ab0db076dd18d89703e9103a4a060f2",
            Map.of("Read more", "阅读更多"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.ui.UpgradeAssistantContentManagerKt",
            "ea2d98453c00678da057596ca6b8c6d8922d6147fe808d25e809876d3696f164",
            Map.ofEntries(
                Map.entry("Upgrade prerequisites", "升级前提条件"),
                Map.entry("Upgrade", "升级"),
                Map.entry("Recommended post-upgrade steps", "推荐的升级后步骤"),
                Map.entry("Recommended steps", "推荐步骤"),
                Map.entry("Irrelevant steps", "不相关步骤"),
                Map.entry(
                    "These steps are required to perform the upgrade of this project.\nYou can choose to do them in separate steps, in advance of the Android\nGradle Plugin upgrade itself.",
                    "执行此项目升级需要这些步骤。\n你可以选择在升级 Android Gradle 插件之前分步单独完成这些操作。"
                ),
                Map.entry(
                    "These steps are required to perform the upgrade of this project.\nThey must all happen together, at the same time as the Android Gradle Plugin\nupgrade itself.",
                    "执行此项目升级需要这些步骤。\n它们必须与 Android Gradle 插件升级本身同时一并执行。"
                ),
                Map.entry(
                    "These steps are not required to perform the upgrade of this project at this time,\nbut will be required when upgrading to a later version of the Android Gradle\nPlugin.  You can choose to do them in this upgrade to prepare for the future, but\nonly if the Android Gradle Plugin is upgraded to its new version.",
                    "当前升级此项目并非必须执行这些步骤，但在升级到更高版本的 Android Gradle 插件时将需要执行。\n你可以在本次升级中提前完成这些步骤，但前提是将 Android Gradle 插件升级至新版本。"
                ),
                Map.entry(
                    "These steps are not required to perform the upgrade of this project at this time,\nbut will be required when upgrading to a later version of the Android Gradle\nPlugin.  You can choose to do them in this upgrade to prepare for the future,\nwith or without upgrading the Android Gradle Plugin to its new version.",
                    "当前升级此项目并非必须执行这些步骤，但在升级到更高版本的 Android Gradle 插件时将需要执行。\n无论是否同时升级 Android Gradle 插件至新版本，你都可以选择在本次升级中提前完成这些步骤。"
                ),
                Map.entry("These steps are irrelevant to this upgrade (and should not be displayed)", "这些步骤与本次升级无关（不应显示）"),
                Map.entry("Upgrade Android Gradle Plugin from unknown version to", "将 Android Gradle 插件从未知版本升级至"),
                Map.entry("Upgrade project from unknown AGP", "从未知 AGP 版本升级项目"),
                Map.entry("Upgrade Assistant", "升级助手")
            ),
            Map.of(
                "Cannot be deselected while \u0001 is selected", "已选择“\u0001”时无法取消选择",
                "Cannot be selected while \u0001 is unselected", "未选择“\u0001”时无法选择",
                "Upgrade Android Gradle Plugin from version \u0001 to", "将 Android Gradle 插件从版本 \u0001 升级至",
                "Upgrade project from AGP \u0001", "从 AGP \u0001 升级项目"
            ),
            13, 6
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.ui.UpgradeAssistantView$versionTextField$1",
            "f9946481d0bf40c3d7d978e403fc7f4db35e22e1f9f7f547c98c114641aeaf5e",
            Map.of("Select new version", "选择新版本"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.ui.UpgradeAssistantWindowModel",
            "9da65110647d2ecbdb770b04850846625000d126041a5c5d9a9910bb5cc27158",
            Map.ofEntries(
                Map.entry("Unknown current AGP version.", "当前 AGP 版本未知。"),
                Map.entry("Invalid AGP version format.", "无效的 AGP 版本格式。"),
                Map.entry("Cannot downgrade AGP version.", "无法降级 AGP 版本。"),
                Map.entry("Target AGP version is unsupported.", "不支持目标 AGP 版本。"),
                Map.entry("Upgrade to target AGP version is unverified.", "升级到目标 AGP 版本尚未经过验证。"),
                Map.entry("&Back", "返回(&B)"),
                Map.entry("Revert to pre-upgrade state…", "还原到升级前状态…"),
                Map.entry("Unknown error during revert.", "还原期间发生未知错误。"),
                Map.entry("Error during revert.", "还原期间出错。"),
                Map.entry("Upgrade Assistant", "升级助手"),
                Map.entry("Unknown error", "未知错误")
            ),
            Map.of("Before upgrade to \u0001", "升级到 \u0001 之前"),
            11, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.ui.UpgradeAssistantWindowModel$2",
            "e37f8aa7725bec9eac0d5f4407294b04c6ad80f9b1aa842edd6d6123f1a2c88c",
            Map.of("Looking for known versions", "正在查找已知版本"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.ui.UpgradeAssistantWindowModel$UIState$AllDone",
            "bd7506e2129fdc403566801129b903f0b76438d4dfcc3726fe28f43ac40a7e1b",
            Map.of("Nothing to do for this upgrade.", "此升级无需执行任何操作。"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.ui.UpgradeAssistantWindowModel$UIState$Blocked",
            "4308864e718031825a5e728537ea80ee32f892782c9c23229385f03d71833426",
            Map.of("Upgrade Blocked", "升级受阻"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.ui.UpgradeAssistantWindowModel$UIState$NoAGP",
            "06513fa4475af6494da9a06ff4db29fa21363797e63757cba4bceb9323ead516",
            Map.of("Android Gradle Plugin not present", "未检测到 Android Gradle 插件"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.ui.UpgradeAssistantWindowModel$UIState$NoStepsSelected",
            "fdcd9fbc7eb30ff0561301a2b5ac223feb45c10d0e09c2815413a6ffc24a0d37",
            Map.of("No Steps Selected", "未选择任何步骤"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.ui.UpgradeAssistantWindowModel$UIState$ProjectFilesNotCleanWarning",
            "9227f6064508a19411fdcdfede0a6366599911843ef2dfec62d4ec36760a6c6f",
            Map.of(
                "Uncommitted changes in build files.", "构建文件中存在未提交的更改。",
                "There are uncommitted changes in project build files.  Before upgrading, you should commit or revert changes to the build files so that changes from the upgrade process can be handled separately.",
                "项目构建文件中存在未提交的更改。建议在升级前提交或还原这些更改，以便将升级过程产生的变更分开处理。"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.ui.UpgradeAssistantWindowModel$UIState$RunningBuild",
            "d67294ba3c2095c23c8f9b4f106a5c02be7ababb3465bc11a82fc6c8fc049cd0",
            Map.of("Running Gradle Build", "正在运行 Gradle 构建"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.ui.UpgradeAssistantWindowModel$UIState$RunningSync",
            "c0087b415c4678f110d726a571260c4eb415b9e76d1e7d482c3bd5baa7861997",
            Map.of("Running Sync", "正在运行同步"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.ui.UpgradeAssistantWindowModel$UIState$RunningUpgrade",
            "9e2391ec792afe17ecdef61cba7262dbec5b2c5aecc828b6ae26fcb7d7f71d48",
            Map.of("Running Upgrade", "正在运行升级"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.ui.UpgradeAssistantWindowModel$UIState$RunningUpgradeSync",
            "bf486a48dd0b4211fd9900fd8462d2496fad24e52626662ccf939c9a3a654b02",
            Map.of("Running Sync", "正在运行同步"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.ui.UpgradeAssistantWindowModel$UIState$VersionSelectionInProgress",
            "548b562f1fa54652b6584e198d0ce69deab4ef5cc436ca890d054865e0fbe196",
            Map.of("Press enter to commit selected version for upgrade.", "按 Enter 键确认所选升级版本。"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.ui.UpgradeAssistantWindowModel$toStepPresentation$1",
            "d1e487406f6f8b1b5184d98eb8e2100f5f00b9fd8ea9234c478ed4241285b11e",
            Map.of("Action on no android.enableR8.fullMode property: ", "缺少 android.enableR8.fullMode 属性时的操作："),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.ui.UpgradeAssistantWindowModel$toStepPresentation$3",
            "b819fc32f370e1e340b8b673be5b213c19b41b5b379bbd5a6c929568776dfde0",
            Map.of("<p>The following Gradle plugin versions will be updated:</p>\n", "<p>以下 Gradle 插件版本将会更新：</p>\n"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.ProjectUpgradeNotification$1",
            "7866b589bcc3a324b3fbbf99f439056e61c5a27537af87c000bd34a482b539bb",
            Map.of(
                "Start AGP Upgrade Assistant", "启动 AGP 升级助手",
                "Starting AGP Upgrade Assistant", "正在启动 AGP 升级助手"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.ProjectUpgradeNotification$2",
            "68f32b05df5d475e2d12c1306b1c9f4ad6ceee77148aad86a0f5ef7283cc80e2",
            Map.of(
                "Remind me tomorrow", "明天再提醒我",
                "AGP Upgrade notification postponed for 24 hours", "AGP 升级通知已推迟 24 小时"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.ProjectUpgradeNotification$3",
            "0dcda50e5b8ddfec3fe9b3d1690b90d89be8018c6910e0c7d97d1c4088b04a49",
            Map.of(
                "Don't ask for this project", "不再为此项目询问",
                "AGP Upgrade notification disabled for this project", "已为此项目禁用 AGP 升级通知"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.ProjectUpgradeNotification$4",
            "1f595e5e7183ffd6af4fff8bc7008743c73c9d75c6dd88efbf05b08397c5318e",
            Map.of(
                "Don't show again", "不再显示",
                "AGP Upgrade notification disabled application-wide", "已在全局禁用 AGP 升级通知"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.AgpUpgradeRefactoringProcessorDialog",
            "0488cc8643311211bf0accf30928aa94ad6b512ba1102015f0126ac026f1d4aa",
            Map.ofEntries(
                Map.entry("Android Gradle Plugin Upgrade Assistant", "Android Gradle 插件升级助手"),
                Map.entry("&Back", "返回(&B)"),
                Map.entry("<p><b>Incompatibility between Android Studio and Android Gradle plugin</b></p>", "<p><b>Android Studio 与 Android Gradle 插件不兼容</b></p>"),
                Map.entry("<p>This project is using Android Gradle plugin version ", "<p>此项目正在使用 Android Gradle 插件版本 "),
                Map.entry(", which is incompatible with this version of Android Studio.  To continue importing this project (", "，与当前版本的 Android Studio 不兼容。要继续导入此项目（"),
                Map.entry(") Android Studio will upgrade ", "），Android Studio 将升级"),
                Map.entry("the project's build files to use version ", "项目的构建文件以使用版本 "),
                Map.entry(" of Android Gradle ", " 的 Android Gradle "),
                Map.entry("'>release notes</a><icon src='AllIcons.Ide.External_link_arrow'> for more information).</p>", "'>发行说明</a><icon src='AllIcons.Ide.External_link_arrow'>了解更多信息）。</p>"),
                Map.entry("<br/><p>The following commands will be executed to upgrade your project", "<br/><p>将执行以下命令以升级你的项目"),
                Map.entry(" from Android Gradle Plugin version ", "（从 Android Gradle 插件版本 "),
                Map.entry(" to version ", " 升级到版本 "),
                Map.entry("'>Read more</a>.", "'>阅读更多</a>。"),
                Map.entry(
                    "<br/><p><b>Warning</b>: there are uncommitted changes in project build files.  Before upgrading, you should commit or revert changes to the build files so that changes from the upgrade process can be handled separately.</p>",
                    "<br/><p><b>警告</b>：项目构建文件中存在未提交的更改。建议在升级前提交或还原这些更改，以便将升级过程产生的变更分开处理。</p>"
                ),
                Map.entry("Action on no android.enableR8.fullMode property: ", "缺少 android.enableR8.fullMode 属性时的操作："),
                Map.entry("Upgrade", "升级")
            ),
            Map.of(),
            16, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.AgpUpgradeRefactoringProcessorCannotUpgradeDialog",
            "b3387fd63eabbb4a776994dde7771f90fb07d32c72f21ae885c35db03a348004",
            Map.of(
                "Android Gradle Plugin Upgrade Assistant", "Android Gradle 插件升级助手",
                "<p><b>Incompatibility between Android Studio and Android Gradle plugin</b></p>", "<p><b>Android Studio 与 Android Gradle 插件不兼容</b></p>",
                "<p>This project is using Android Gradle plugin version ", "<p>此项目正在使用 Android Gradle 插件版本 ",
                ", which is incompatible with this version of Android Studio.</p>", "，与当前版本的 Android Studio 不兼容。</p>",
                "<br/><p>The Upgrade Assistant failed to upgrade this project, finding no way of performing the following command", "<br/><p>升级助手未能升级此项目，无法执行以下命令"
            ),
            Map.of(),
            5, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.AgpUpgradeRefactoringProcessorDialog$PreviewRefactoringAction",
            "612f50a8e0f46e753b1de44f263732e19eb58a382b7aaa64df79c4e92c1d8edf",
            Map.of("Show Usages", "显示用法"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.AgpUpgradeRefactoringProcessor$doFindUsages$2$1",
            "66735e4b9a593d05a368f88bd2283df2863a7de71b09ad9d2b29091d5f8a4fb4",
            Map.of("Upgrading Project Build Configuration", "正在升级项目构建配置"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.AgpVersionRefactoringProcessor",
            "838fe7756f7e84b4692c2815056c2ca5215fc7721c2314feaa2a298b1ffc8b07",
            Map.of(
                "Changing the version of the Android Gradle Plugin dependency\neffectively upgrades the project.  Pre-upgrade steps must be run\nno later than this version change; post-upgrade steps must be run\nno earlier, but can be run afterwards by continuing to use this\nassistant after running the upgrade.",
                "更改 Android Gradle 插件依赖项的版本即可实际升级项目。\n升级前步骤必须不晚于此次版本变更运行；升级后步骤必须不早于此次变更运行，\n但可以在运行升级后继续使用本助手执行。"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.AgpVersionRefactoringProcessor$AgpVersionNotFound",
            "f85d9f50aff8a273d833f3417811e3a106b4868f1847b4944f8bfc7a911aab6a",
            Map.of(
                "Cannot find AGP version in build files.", "无法在构建文件中找到 AGP 版本。",
                "Cannot locate the version specification for the Android Gradle Plugin dependency, \npossibly because the project's build files use features not currently supported by the \nUpgrade Assistant (for example: using constants defined in buildSrc).\nIf the project was modified externally while this project was open, syncing your project \nmay help locating the currently used AGP version; this window will update once sync finishes.",
                "无法定位 Android Gradle 插件依赖项的版本声明，\n原因可能是项目的构建文件使用了升级助手当前不支持的特性（例如使用在 buildSrc 中定义的常量）。\n如果项目在打开期间被外部修改，同步项目可能有助于定位当前使用的 AGP 版本；同步完成后此窗口将自动更新。"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.AgpVersionRefactoringProcessor$JcenterUsage",
            "892760a50d6e425df4f41eb31b3f982d375206c2f7da6263539a50799b4a2069",
            Map.of(
                "jcenter is a deprecated property", "jcenter 是已弃用的属性",
                "Starting with version 9.0, Gradle will no longer support jcenter.\nUsages of jcenter() need to be replaced with mavenCentral().",
                "从 9.0 版本开始，Gradle 将不再支持 jcenter。\n需要将 jcenter() 的用法替换为 mavenCentral()。"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.AgpVersionRefactoringProcessor$Pre80MavenPublish",
            "eccfa30eab94e98ea9cbb821cce9e49efb0bb7db61159dd2f3f8901b79398fa6",
            Map.of(
                "Use of implicitly-created components in maven-publish.", "在 maven-publish 中使用了隐式创建的组件。",
                "Starting with version 8.0, Android Gradle Plugin will no longer implicitly create \ncomponents for the maven-publish plugin.  You will have to adapt the publishing \nblocks to use the new API (and mark the project as migrated by adding \n<tt>android.disableAutomaticComponentCreation=true</tt> to the project's gradle.properties \nfile).",
                "从 8.0 版本开始，Android Gradle 插件将不再为 maven-publish 插件隐式创建组件。\n你需要调整 publishing 块以使用新的 API（并在项目的 gradle.properties 文件中添加\n<tt>android.disableAutomaticComponentCreation=true</tt> 将项目标记为已迁移）。"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.AgpVersionRefactoringProcessor$UncompressedNativeLibsDisabled",
            "a6e4b40cd40a018a92a0f346c93a9e7a134c87c73ab56a72b4e52dbdfb609b51",
            Map.of(
                "Uncompressed native libs in bundle is a deprecated property.", "bundle 中未压缩原生库是已弃用的属性。",
                "Starting with version 8.1, Android Gradle Plugin will no longer support the\nandroid.bundle.enableUncompressedNativeLibs flag. To disable uncompressed native\nlibs, add the following to your build.gradle file:\nandroid {\n    packagingOptions {\n        jniLibs {\n            useLegacyPackaging = true\n        }\n    }\n}",
                "从 8.1 版本开始，Android Gradle 插件将不再支持\nandroid.bundle.enableUncompressedNativeLibs 标志。要禁用未压缩原生库，\n请将以下内容添加到 build.gradle 文件中：\nandroid {\n    packagingOptions {\n        jniLibs {\n            useLegacyPackaging = true\n        }\n    }\n}"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.GradleVersionRefactoringProcessor",
            "6482a4a2f5b9cc1afa3c9329d114860e2cdd9b098157e59cf90c3f1a0942914d",
            Map.of(),
            Map.of(
                "\n      Version \u0001 is the minimum version of Gradle compatible\n      with Android Gradle Plugin version \u0001.\n    ",
                "\n      版本 \u0001 是与 Android Gradle 插件版本 \u0001 兼容的\n      最低 Gradle 版本。\n    "
            ),
            0, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.GradlePluginsRefactoringProcessor",
            "19f361ee0d8929aae5ad3be10e1681be05f79013eb0e493535920ecab87f1d56",
            Map.of(),
            Map.of(
                "\n      Some Gradle plugins in the project use interfaces which are no longer supported\n      in version \u0001 (or later) of Gradle and version \u0001 (or later)\n      of Android Gradle Plugin.\n    ",
                "\n      项目中的部分 Gradle 插件使用了在 Gradle \u0001（或更高版本）和\n      Android Gradle 插件 \u0001（或更高版本）中\n      不再支持的接口。\n    "
            ),
            0, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.ProjectJdkRefactoringProcessor",
            "48992072faf898bef66ba6b50df232c0a18cf93fcf8f276e59de47de885d7ac7",
            Map.of(),
            Map.of(
                "\n      The new version of the Android Gradle Plugin requires a newer version\n      of the JDK to run (JDK version \u0001) than is currently configured for\n      this project.\n    ",
                "\n      新版本的 Android Gradle 插件需要比当前项目配置更高版本的 JDK（JDK 版本 \u0001）才能运行。\n    "
            ),
            0, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.ProjectJdkRefactoringProcessor$RequiredJdkNotSelected",
            "a73a319a2347ae1aee2931946b0f365d436c8479ea8889b753b465fefdd3bcd4",
            Map.of("Required JDK not selected", "未选择所需的 JDK"),
            Map.of(
                "Android Gradle Plugin version \u0001 requires running with JDK \u0001.Select a suitable JDK from the combo box.",
                "Android Gradle 插件版本 \u0001 需要使用 JDK \u0001 运行。请从下拉框中选择合适的 JDK。"
            ),
            1, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.AidlDefaultRefactoringProcessor",
            "288a3cbfd40af668357a5221a2569293ee25c790104e7ecbb26e3c321ac5ac4c",
            Map.of(
                "The default value for buildFeatures.aidl has changed, and some modules\nin this project appear to be using AIDL.  Build files will be modified\nto explicitly enable AIDL in modules with AIDL sources.",
                "buildFeatures.aidl 的默认值已更改，且此项目中的部分模块似乎正在使用 AIDL。构建文件将被修改，以在包含 AIDL 源码的模块中显式启用 AIDL。"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.AndroidManifestExtractNativeLibsToUseLegacyPackagingRefactoringProcessor",
            "15d4c1856fafe5d7db9fef2a6e50c9795345c274cd436b60aedad904e01e90e5",
            Map.of(
                "The extractNativeLibs property in AndroidManifest.xml is deprecated in\nfavour of the useLegacyPackaging jniLibs option in build files.",
                "AndroidManifest.xml 中的 extractNativeLibs 属性已弃用，请改用构建文件中的 useLegacyPackaging jniLibs 选项。"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.AndroidManifestPackageToNamespaceRefactoringProcessor",
            "8f935613c4f769c96fa4e8f2517fae13ea2cbcd05587db048311be50194adf31",
            Map.of(
                "Declaration of a project's namespace using the package attribute of the\nAndroid manifest is deprecated in favour of a namespace declaration in build\nfiles.",
                "使用 Android 清单中的 package 属性声明项目命名空间的方式已弃用，请改用构建文件中的 namespace 声明。"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.AndroidManifestPackageToNamespaceRefactoringProcessor$MainAndTestPackageEqual",
            "ab867b0038ac25b05f2a22c68d530b195f0377120ca2f80f5bb94bcc89c86c0b",
            Map.of("Modules have the same package for their main and androidTest artifacts", "模块的 main 与 androidTest 产物使用了相同的包名"),
            Map.of(
                "The package specifications in AndroidManifest.xml files define the same \npackage for the main and androidTest artifacts, in the following modules: \n\u0001\nTo proceed, change the androidTest package in the manifest for all affected modules.",
                "以下模块的 AndroidManifest.xml 文件为 main 和 androidTest 产物定义了相同的包名：\n\u0001\n要继续升级，请在所有受影响模块的清单中更改 androidTest 的包名。"
            ),
            1, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.AndroidManifestUseEmbeddedDexToUseLegacyPackagingRefactoringProcessor",
            "1b6a292488d4a9b2526aeb5753b678302e3a491fd57cb8892c1966d869f643e9",
            Map.of(
                "The useEmbeddedDex property in AndroidManifest.xml is deprecated in\nfavour of the useLegacyPackaging dex option in build files.",
                "AndroidManifest.xml 中的 useEmbeddedDex 属性已弃用，请改用构建文件中的 useLegacyPackaging dex 选项。"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.BuildConfigDefaultRefactoringProcessor",
            "960646740a149e4aa3792ae3d3c4fd03db5c121efa8751d4a2b64d7b5e7111d8",
            Map.of(
                "The default value for buildFeatures.buildConfig is changing, meaning that\nthe Android Gradle Plugin will no longer generate BuildConfig classes by default.\nThis processor adds a directive to preserve the previous behavior of generating\nBuildConfig classes for all modules; if this project does not use BuildConfig, you\ncan remove the android.defaults.buildfeatures.buildconfig property from the\nproject's gradle.properties file after this upgrade.",
                "buildFeatures.buildConfig 的默认值正在变更，这意味着 Android Gradle 插件将不再默认生成 BuildConfig 类。\n此处理器会添加一条指令以保留为所有模块生成 BuildConfig 类的先前行为；如果此项目不使用 BuildConfig，\n可在升级后从项目的 gradle.properties 文件中移除 android.defaults.buildfeatures.buildconfig 属性。"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.JCenterToMavenCentralRefactoringProcessor",
            "c605777aeb0e7c4ed179e8118ad2944484fc10d39dfa8e968f036e8aecae2f36",
            Map.of(
                "As of Gradle 9.0 and the Android Gradle Plugin version 9.0.0, the `jcenter()`\nrepository declaration is no longer supported.  The jcenter repository itself\nhas been in read-only mode since 2021.  This processor removes uses of `jcenter`\nand, if any of those are found, adds a mavenCentral repository declaration if\none is not already present.",
                "自 Gradle 9.0 和 Android Gradle 插件 9.0.0 起，不再支持 `jcenter()` 仓库声明。\njcenter 仓库本身自 2021 年起已处于只读模式。此处理器会移除 `jcenter` 的用法，\n并在发现相关用法且尚未存在时添加 mavenCentral 仓库声明。"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.MigrateAaptOptionsToAndroidResourcesRefactoringProcessorKt",
            "ef36be480269a28b9c417292a428a47f7a72bae42496b8af1a369baa5bc036c3",
            Map.of(
                "Configuration related to Android assets and other resources is\nnow performed using the androidResources block.",
                "与 Android 资产及其他资源相关的配置现改用 androidResources 块进行。"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.MigrateAdbOptionsToInstallationRefactoringProcessorKt",
            "692a6992734317c5c2ad14cdc447caef6aa38c9b08f335d77526d10991648d04",
            Map.of(
                "Configuration related to the adb tool is now performed using\nthe installation block.",
                "与 adb 工具相关的配置现改用 installation 块进行。"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.MigrateJacocoToTestCoverageRefactoringProcessorKt",
            "cf22175d485e3b7e96f6edfaeaf3505a4dfc54e5f2d591a71cf1e7190a38515a",
            Map.of(
                "Configuration related to test coverage is now performed using\nthe testCoverage block.",
                "与测试覆盖率相关的配置现改用 testCoverage 块进行。"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.MigrateLintOptionsToLintRefactoringProcessorKt",
            "cab23249929abeb5a036beb8c0a79856e2056b8d8c499d7e5995aba685e5f4d0",
            Map.of(
                "Configuration related to lint is now performed using the\nlint block.",
                "与 Lint 相关的配置现改用 lint 块进行。"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.MigratePackagingOptionsToJniLibsAndResourcesRefactoringProcessor",
            "353f4758eda523aff35ba03db54e29ce18d6943a92cae70a6c0226ad28ef601e",
            Map.of(
                "Directives to affect packaging have been split into those affecting\nlibraries (.so files) and those affecting all other resources.",
                "影响打包的指令已拆分为针对库（.so 文件）和针对所有其他资源两部分。"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.MigrateTestCoverageEnabledRefactoringProcessorKt",
            "a828adcd1c6013d30260ef70352caada7d4f71a481282a4b7a2b7e1f45cf1ad6",
            Map.of(
                "Starting with Android Gradle Plugin 7.3.0 testCoverageEnabled has\nbeen replaced by enableUnitTestCoverage and enableAndroidTestCoverage.\nIt will be removed in AGP 9.0.0.",
                "自 Android Gradle 插件 7.3.0 起，testCoverageEnabled 已被 enableUnitTestCoverage 和 enableAndroidTestCoverage 取代，\n并将在 AGP 9.0.0 中移除。"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.MigrateToBuildFeaturesRefactoringProcessorKt",
            "a1380b96de8bb68c47fd3c6e8d56f6407475e49ee12480bf7b9004daa1d78ec9",
            Map.of(
                "The viewBinding and dataBinding features used to be enabled using\na flag in their respective blocks; they are now enabled using an\nequivalent flag in the buildFeatures block.",
                "viewBinding 和 dataBinding 功能过去通过各自块中的标志启用；现在改用 buildFeatures 块中的等效标志启用。"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.NonConstantRClassDefaultRefactoringProcessor",
            "19d6c195361b171ae64c7047562ebf5755fe1fd41de5daf0522ed4cb5e99e65c",
            Map.of(
                "R classes in applications and tests previously used constant values that can be\ninlined by the java compiler. The default behaviour in the Android Gradle\nplugin is changing to speed up builds and allow more precise shrinking; this\nprocessor inserts a property in gradle.properties to preserve the current\ndefault.",
                "应用和测试中的 R 类此前使用可由 Java 编译器内联的常量值。Android Gradle 插件的默认行为正在变更以加快构建速度并支持更精确的代码缩减；此处理器会在 gradle.properties 中插入属性以保留当前默认行为。"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.NonTransitiveRClassDefaultRefactoringProcessor",
            "e98e20eada69d7d6e97cfb72c3a510d050deb7fe965387eeebcd188a7a9bf855",
            Map.of(
                "R classes in this project are transitive, pulling in information from their\ndependencies.  The default behaviour in the Android Gradle Plugin is changing;\nthis processor inserts a property in gradle.properties to preserve the current\ndefault.  You can migrate your project to non-transitive R classes now or later\nusing the \"Migrate to Non-Transitive R Classes\" action under \"Refactor\".",
                "此项目中的 R 类具有传递性，会引入其依赖项中的信息。Android Gradle 插件的默认行为正在变更；此处理器会在 gradle.properties 中插入属性以保留当前默认行为。你可以立即或稍后通过“重构”下的“迁移至非传递性 R 类”操作来迁移项目。"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.R8FullModeDefaultRefactoringProcessor",
            "01a964aa8a61074e973507818467f76553358501204e5986f2ef0821bec3ca3f",
            Map.of(
                "The default for the R8 mode in AGP is now full mode, rather than the\nprevious compatibility mode.  If your project requires compatibility\nmode, it needs to be set explicitly in the gradle.properties file.",
                "AGP 中 R8 模式的默认值现已改为完整模式，而非先前的兼容模式。如果项目需要兼容模式，必须在 gradle.properties 文件中显式设置。"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.RedundantPropertiesRefactoringProcessor",
            "225f93dddf9fe903834c785793f3e69d9b5cd773c8eb82678494a842ee38c115",
            Map.of(
                "Setting buildToolsVersion to a value that is lower than the minimum supported by the\nAndroid Gradle Plugin has no effect (other than a warning).  The setting can be\nsafely removed.",
                "将 buildToolsVersion 设置为低于 Android Gradle 插件支持的最低版本除了会产生警告外没有任何效果，可以安全移除此设置。"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.RemoveEmulatorSnapshotsRefactoringProcessorKt",
            "7681cec5b4ba8c826a3ec542485925e4e6496af527c59c97dad2ae0852c42e89",
            Map.of(
                "emulatorSnapshots block is no longer supported and deleted.",
                "emulatorSnapshots 块已不再受支持并已被删除。"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.RemoveImplementationPropertiesRefactoringProcessor",
            "7502e2a840c9710104a59ad3ef918b1d1b18e79df19297070dfbf448a5f9f35e",
            Map.of(
                "The build configuration used to allow setting of properties for some\nmodules, even where those properties do not have any effect for that kind\nof module.  In some circumstances from now, attempts to set those\nproperties may cause errors rather than being silently ignored.",
                "构建配置过去允许为某些模块设置属性，即使这些属性对该类型模块不起作用。此后在部分情况下，尝试设置这些属性可能会导致错误而不再被静默忽略。"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.RemoveSourceSetJniRefactoringProcessorKt",
            "c338980bb990e1dcd0eb42f488d9efef48df43f912290dcec156bb0e38bbc1be",
            Map.of(
                "The jni block in an android sourceSet does nothing, and will be removed\nin Android Gradle Plugin version 8.0.0.",
                "android sourceSet 中的 jni 块不起任何作用，并将在 Android Gradle 插件 8.0.0 中移除。"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.RenderScriptDefaultRefactoringProcessor",
            "d09b09832b26af81b95b867ab724ad1c5b4e70854a6cff980fcf4eba8ee2bf6b",
            Map.of(
                "The default value for buildFeatures.renderScript has changed, and some\nmodules in this project appear to be using RenderScript.  Build files\nwill be modified to explicitly turn renderScript on in modules with\nRenderScript sources.",
                "buildFeatures.renderScript 的默认值已更改，且此项目中的部分模块似乎正在使用 RenderScript。构建文件将被修改，以在包含 RenderScript 源码的模块中显式启用 renderScript。"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.ResValuesDefaultRefactoringProcessor",
            "5afd0ecf37dd6961fd828f86a075657fffecec232dea7502ac493c23bf0f11a8",
            Map.of(
                "The default value for buildfeatures.resvalues is changing, meaning that\n  the Android Gradle Plugin will no longer generate resValues by default.\n  This processor adds a directive to preserve the previous behavior of generating\n  resValues for all modules; if this project does not use resValues, you\n  can remove the android.defaults.buildfeatures.resvalues property from the\n  project's gradle.properties file after this upgrade.",
                "buildFeatures.resValues 的默认值正在变更，这意味着 Android Gradle 插件将不再默认生成 resValues。\n此处理器会添加一条指令以保留为所有模块生成 resValues 的先前行为；如果此项目不使用 resValues，\n可在升级后从项目的 gradle.properties 文件中移除 android.defaults.buildfeatures.resvalues 属性。"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.RewriteDeprecatedOperatorsRefactoringProcessorKt",
            "72f72d1aa54e172fb57b40d023713c5cbd4361e5aa6c5f91677c5949c885801b",
            Map.of(
                "A number of Dsl operators and methods have been deprecated for removal in\nAGP 9.0.0, replaced by simpler property operations.",
                "部分 DSL 运算符和方法已弃用，将在 AGP 9.0.0 中移除，并由更简洁的属性操作取代。"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.WellKnownGradlePluginDependencyUsageInfo",
            "4db1f5ee6369cce3e2c1fe18be4cbdfe5d8025ece2bc7574a7d260ce6a3f2095",
            Map.of(),
            Map.of("Update version of \u0001:\u0001 to \u0001", "将 \u0001:\u0001 的版本更新为 \u0001"),
            0, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.WellKnownGradlePluginDslUsageInfo",
            "5247e7c58dab6ed94178f32477f10999489b8a75c39c877e3660557222d8a649",
            Map.of(),
            Map.of("Update version of \u0001 to \u0001", "将 \u0001 的版本更新为 \u0001"),
            0, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.AbstractBlockPropertyUnlessNoOpProcessor",
            "d8c47ff11e9383323ed3bba5d76e4358f3a8710bad8d639423d7b1a7acc445ef",
            Map.of(),
            Map.of(
                "Remove \u0001 if set to \u0001", "若 \u0001 设为 \u0001 则将其移除",
                "\n    The property \u0001 is being removed.\n    Upgrading to AGP \u0001 or newer\n    will be blocked if this property is present and\n    not set to \u0001.\n  ",
                "\n    属性 \u0001 即将被移除。\n    升级至 AGP \u0001 或更高版本时，\n    如果此属性存在且未设为 \u0001，升级将被阻止。\n  "
            ),
            0, 2
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.AbstractBlockPropertyUnlessNoOpProcessor$PropertyUsedAfterRemoval",
            "91fd68a1fe4c974c07aac6ade4f2b2430afbf2978d68d5c869a671634a744f12",
            Map.of(
                "Remove it from gradle.properties and make sure your project builds correctly before continuing",
                "请先从 gradle.properties 中将其移除，并确保项目可正常构建后再继续"
            ),
            Map.of("Property \u0001 has been removed in \u0001.", "属性 \u0001 已在 \u0001 中移除。"),
            1, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.AbstractBlockPropertyUnlessNoOpProcessor$RemovedPropertyUsageInfo",
            "4ded65eec7357064370c5a855b9ad81bea0eec9619b8de47f60d8c91a340d338",
            Map.of(),
            Map.of("This property has been removed in AGP \u0001", "此属性已在 AGP \u0001 中移除"),
            0, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.AbstractBlockPropertyUnlessNoOpProcessor$createUsageViewDescriptor$1",
            "7e31c845c65474f6a160c2c562530b7de28f190740e6cfc26deeb8e1307cdf9a",
            Map.of(),
            Map.of("\u0001 is being used", "正在使用 \u0001"),
            0, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.project.upgrade.AbstractBlockPropertyWithPreviousDefaultProcessor$AgpVersionTooOldForPropertyRemoved",
            "49bcb80fa4c963814c0b1141fab8f2e8097ac686802ca3f44ee9c6665c08270c",
            Map.of(),
            Map.of(
                "There have been changes in how \u0001 is configured.", "\u0001 的配置方式已发生变更。",
                "Please first update AGP to a version greater or equal to \u0001 but lower than \u0001 to make the applicable changes",
                "请先将 AGP 更新至大于等于 \u0001 且低于 \u0001 的版本，以应用相应更改"
            ),
            0, 2
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.variant.view.BuildVariantView$BuildVariantTable",
            "bb47e6517aa3f3b2287158f6d4518857074f7286f15b3c76525f5ba00e5b8363",
            Map.of(
                "Loading...", "正在加载…",
                "Nothing to Show", "没有可显示的内容"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.structure.configurables.BuildVariantsPerspectiveConfigurable",
            "7e48447016907cc97b8dff68f8a2d5e672986b5a9411cee7b929ee2e275f57e0",
            Map.of(
                "Please select a module that has build variants.", "请选择包含构建变体的模块。",
                "Build Variants", "构建变体"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.structure.configurables.DependenciesPerspectiveConfigurable",
            "4d6e841d6c158b75e58c2020693083214c40cd2c8cfcb9a369213c26da12033c",
            Map.of(
                "Dependencies", "依赖项",
                "Viewing and managing dependencies of a KMP shared module is not currently supported in the Project Structure dialog.",
                "“项目结构”对话框当前不支持查看和管理 KMP 共享模块的依赖项。",
                "Nothing to show. Please select another module.", "没有可显示的内容。请选择其他模块。"
            ),
            Map.of(),
            3, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.structure.configurables.ModuleUnsupportedConfigurable",
            "8e8ab192213f15436ed2d74ed6d28eaf1ca7908d5d12dcc66e058fd55dc1aa53",
            Map.of("Nothing to show. Please select an Android module.", "没有可显示的内容。请选择一个 Android 模块。"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.structure.configurables.ui.ArtifactRepositorySearchForm",
            "6b3e99396cb2f1e357e64f0ef86d321d7fbbc302628b7dfce2cae6bbf6140092",
            Map.of(
                "Example: ", "示例：",
                " or ", " 或 ",
                "Searching...", "正在搜索…",
                "Nothing to show", "没有可显示的内容",
                "(none)", "(无)"
            ),
            Map.of(),
            8, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.structure.configurables.suggestions.SuggestionsViewerUi",
            "4524835a02a8fc2e0830841ec919e619a615f3e4bcaea3a685c8dffb11f48083",
            Map.of("No messages to display", "没有可显示的消息"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.structure.configurables.ui.ChooseModuleDialog",
            "5d5e5083192c7fac785b97872d0956a9cb84620508bb24a1a84a1e370db50d9a",
            Map.of(
                "Please select a module", "请选择模块",
                "Please select a module:", "请选择模块："
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.structure.configurables.ui.dependencies.AbstractDependenciesPanel",
            "6aa5fd883de02428da54f48197cc366fdfa945970199d229eb5fe8cfdde8e21b",
            Map.of(
                "Please select a dependency from the '%1$s' view", "请从“%1$s”视图中选择一个依赖项",
                "Add Dependency", "添加依赖项"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.structure.configurables.BasePerspectiveConfigurable$createActions$addNewModuleAction$1",
            "691b1f97a1029e8548ef286d0133cd527bbc0e775f859a27490e15a82ab4f2b4",
            Map.of(
                "New Module", "新建模块",
                "Add new module", "添加新模块",
                "Pending changes will be applied to the project. Continue?", "待处理的更改将应用到项目。是否继续？",
                "Add Module", "添加模块"
            ),
            Map.of(),
            4, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.structure.configurables.BasePerspectiveConfigurable$createActions$removeModuleAction$1",
            "ddba095c6bb3fe0a301a5ec5943026949e96d6a75b3133117c98f075225e162b",
            Map.of(
                "Remove Module", "移除模块",
                "Remove module", "移除模块",
                "Are you sure you want to remove the only module from the project?", "确定要从项目中移除唯一的模块吗？",
                "No files will be deleted on disk.", "不会删除磁盘上的任何文件。"
            ),
            Map.of("Remove module '\u0001' from the project?", "要从项目中移除模块“\u0001”吗？"),
            5, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.structure.configurables.PsContextImpl",
            "5d81ced25f690677945cee8cf9baa792c2662df672849926b48670b56c053ce3",
            Map.of(
                "Potential problems found in the configuration. Would you like to review them?", "在配置中发现潜在问题。是否要查看？",
                "Problems Found", "发现问题",
                "Review", "查看",
                "Ignore and Apply", "忽略并应用"
            ),
            Map.of(),
            4, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.structure.configurables.dependencies.module.DeclaredDependenciesPanel$RemoveDependencyAction",
            "af8fe37776a4cb5507b364d410c499441cf0119df66dcfca16e74f3a4b5115cc",
            Map.of(
                "Remove Dependency...", "移除依赖项…",
                "Remove Dependency", "移除依赖项"
            ),
            Map.of("Remove dependency '\u0001 \u0001'?", "要移除依赖项“\u0001 \u0001”吗？"),
            2, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.structure.configurables.ui.buildvariants.buildtypes.BuildTypesPanel$getRemoveAction$1",
            "c80ea60b078aaa9090383ce9af8baddb6b9b31f7d2ab976b6294f61d970d98ed",
            Map.of(
                "Remove Build Type", "移除构建类型",
                "Removes a Build Type", "移除一个构建类型"
            ),
            Map.of("Remove build type '\u0001' from the module?", "要从模块中移除构建类型“\u0001”吗？"),
            3, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.structure.configurables.ui.buildvariants.buildtypes.BuildTypesPanel$getCreateActions$1",
            "559c7c9074d62c18e7beb9e0ef40c80bc7eb61d595aaa9eab616306f878c39e0",
            Map.of(
                "Add Build Type", "添加构建类型",
                "Enter a new build type name:", "输入新的构建类型名称：",
                "Create New Build Type", "创建新构建类型"
            ),
            Map.of(),
            3, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.structure.configurables.ui.buildvariants.productflavors.ProductFlavorsPanel$getRemoveAction$1",
            "6670acec08f91f10e071e749fafa7f62ba82e3d6415ad9a757d9b701a395d01d",
            Map.of(
                "Remove Flavor Dimension", "移除风味维度",
                "Remove Product Flavor", "移除产品风味"
            ),
            Map.of(
                "Remove flavor dimension '\u0001' from the module?", "要从模块中移除风味维度“\u0001”吗？",
                "Remove product flavor '\u0001' from the module?", "要从模块中移除产品风味“\u0001”吗？"
            ),
            2, 2
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.structure.configurables.ui.buildvariants.productflavors.ProductFlavorsPanel$getCreateActions$1",
            "d8b1e03aa5835283298dd9485461d8fec3907ae3eab25072c09205997d76f4f8",
            Map.of(
                "Add Flavor Dimension", "添加风味维度",
                "Enter a new flavor dimension name:", "输入新的风味维度名称：",
                "Create New Flavor Dimension", "创建新风味维度"
            ),
            Map.of(),
            3, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.structure.configurables.ui.buildvariants.productflavors.ProductFlavorsPanel$getCreateActions$2",
            "10364529d22ccbf02bb0f306db4e9f67b46ab110897f6bbbaa3238063d4eaeb8",
            Map.of(
                "Add Product Flavor", "添加产品风味",
                "All product flavors must belong to a named flavor dimension. Add a flavor dimension first.", "所有产品风味都必须属于已命名的风味维度。请先添加一个风味维度。",
                "Enter a new product flavor name:", "输入新的产品风味名称：",
                "Create New Product Flavor", "创建新产品风味"
            ),
            Map.of(),
            5, 0
        );
        BytecodePatcher.report(LOG, "Build Analyzer, Upgrade Assistant, and Project Structure UI", count, 89);
    }
}
