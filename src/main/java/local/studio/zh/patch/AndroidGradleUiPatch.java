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
        BytecodePatcher.report(LOG, "Build Analyzer, Upgrade Assistant, and Project Structure UI", count, 25);
    }
}
