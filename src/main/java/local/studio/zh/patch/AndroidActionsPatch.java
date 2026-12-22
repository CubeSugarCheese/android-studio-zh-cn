package local.studio.zh.patch;

import com.intellij.openapi.diagnostic.Logger;
import com.intellij.util.lang.UrlClassLoader;
import java.util.Map;

/** Localizes Android menus, toolbars, Device Manager, and Connection Assistant actions. */
public final class AndroidActionsPatch {
    private static final Logger LOG = Logger.getInstance(AndroidActionsPatch.class);

    private AndroidActionsPatch() {}

    public static void install(UrlClassLoader loader) {
        int count = 0;
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.apk.ImportApkAction",
            "110e8fcad7fe8eb235aead69ef2ca75e41556c70e5617d9416699f418a50399b",
            Map.of("Profile or Debug APK", "分析或调试 APK"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.actions.SyncProjectAction",
            "32b288724ebca609d57130ce51d349b2d4e8dcf30e615a6567a64a9aa6682232",
            Map.of("Sync Project with _Gradle Files", "使用 Gradle 文件同步项目(_G)"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.actions.RefreshLinkedCppProjectsAction",
            "c54e0a0bed0aeb3e80f9e1fb21192680bd63b778a20ea635e9e40bfa4c583b94",
            Map.of("Refresh Linked C++ Projects", "刷新关联的 C++ 项目"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.actions.AbstractBuildRunConfigurationAction",
            "382172667ccbcdfebcf4674f7cdbd3059fca67ddb23dde33daabee2d22d5abae",
            Map.of(
                "Build Selected Run Configuration", "构建所选运行配置",
                "Build selected Run Configuration", "构建所选运行配置",
                "Assemble Run Configuration (No Configuration Selected)", "组装运行配置（未选择配置）"
            ),
            Map.of("Assemble '\u0001' Run Configuration", "组装“\u0001”运行配置"),
            3, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.actions.AbstractCompileGradleModuleAction",
            "918c45035a11f0e953560c569eeb8c872d8528c268e802f89bed2e9d7fa1097e",
            Map.of("Compile Module(s)", "编译模块"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.actions.AbstractCompileGradleModuleAction$Companion",
            "0c8647e2658e29b6c2a9c5ca1da5723771bf76c2ee21b559a45775648e9d1bbf",
            Map.of(
                "Compile", "编译",
                "s", "",
                "Compile Selected Modules", "编译所选模块",
                "Compile (No Modules Selected)", "编译（未选择模块）"
            ),
            Map.of(),
            4, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.actions.AbstractAssembleGradleModuleAction",
            "7b5ae7867b1c1df282d5042eff830eb18c319dc3f50c935eeac277fde5d8bd04",
            Map.of(
                "Assemble Module(s)", "组装模块",
                "Build selected modules", "构建所选模块"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.actions.AbstractAssembleGradleModuleAction$Companion",
            "e853b498a4730ad990a89dae97cc762335af4018a10b6b76b1c476c4a8bbf62c",
            Map.of(
                "Assemble Module", "组装模块",
                "s", "",
                "Assemble Selected Modules", "组装所选模块",
                "Assemble (No Modules Selected)", "组装（未选择模块）"
            ),
            Map.of(),
            4, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.actions.CompileAllSources",
            "d9ed3ab1e0f01b84faa69ea470febf4392fe4183994f94a26aadac281825ed64",
            Map.of("Compile All Sources", "编译所有源代码"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.actions.AssembleGradleProjectAction",
            "a3db5500f1c3e725fff3cd66a12e563c2cdeacee90db4ac57d657b33cb628a6e",
            Map.of(
                "Assemble Project", "组装项目",
                "Build Entire Project", "构建整个项目"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.actions.AssembleGradleProjectWithTestsAction",
            "fe8ba55114a9804a611ec971dc58c0b5f1999f6fffb25c04864df57e155e545c",
            Map.of(
                "Assemble Project with Tests", "组装项目及测试",
                "Build Entire Project including tests components", "构建整个项目（包含测试组件）"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.projectsystem.actions.GenerateApkAction",
            "5eb8743b5498ea7a51e99641dd8315b1b324f7abef7d0d984db60a5f6e6d0d1a",
            Map.of("Generate APKs", "生成 APK"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.projectsystem.actions.GenerateBundleAction",
            "532efdd2b43063347b06903cc64c77a9d6efe6210598a08297440384430ef757",
            Map.of("Generate Bundles", "生成 App Bundle"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.apk.viewer.AnalyzeApkAction",
            "d5250fc15fec693d2898c25efd284a725a1b7d59c19ba2a5e15452449151597a",
            Map.of(
                "Analyze APK...", "分析 APK…",
                "Select APK to analyze", "选择要分析的 APK"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.build.attribution.ui.OpenBuildAnalyzerAction",
            "f62f064d4cccc507a19affb6eba58106044c8ce484cd668bbba3cdd9fdb8b862",
            Map.of("Analyze Build Performance", "分析构建性能"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.actions.CleanProjectAction",
            "97845a290d019ce4ea8c114763c6b1307492750cac24b82d8107770a5705586c",
            Map.of(
                "Clean Project", "清理项目",
                "Cannot clean project while build is in progress. Please wait until the build finishes to clean the project.",
                "构建正在进行中，无法清理项目。请等待构建完成后再清理项目。"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.actions.RebuildGradleProjectAction",
            "e0fe7b4498c4020e4dddbbf257711bd4df25054b7e56652844afa0cebe893df8",
            Map.of("Clean and Assemble Project with Tests", "清理并组装项目及测试"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.actions.SelectBuildVariantAction",
            "6d820bc2fb413119dc684b75ca31b4f0fa9819e463cf7d2748b3f0b43c81bf4b",
            Map.of("Select Build Variant...", "选择构建变体…"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.execution.common.applychanges.BaseAction",
            "c64374fb07417285bef43916f08ac2a5818106180773bb6cfafef55fdfb43d51",
            Map.ofEntries(
                Map.entry("%s (disabled: %s)", "%s（已禁用：%s）"),
                Map.entry("%s is disabled for this device because %s.", "“%s”在此设备上已禁用，原因：%s。"),
                Map.entry("no configuration selected", "未选择配置"),
                Map.entry("there is no configuration selected", "未选择运行配置"),
                Map.entry("unsupported configuration", "不支持的配置"),
                Map.entry("the selected configuration is not supported", "不支持所选配置"),
                Map.entry("can't detect applicationId", "无法检测 applicationId"),
                Map.entry("unsupported execution target", "不支持的执行目标"),
                Map.entry("devices not connected", "设备未连接"),
                Map.entry("the selected devices are not connected", "所选设备未连接"),
                Map.entry("device not authorized", "设备未授权"),
                Map.entry("the selected device is not authorized", "所选设备未授权"),
                Map.entry("device not ready", "设备尚未就绪"),
                Map.entry("the selected device is not ready yet", "所选设备尚未就绪"),
                Map.entry("incompatible device API level", "设备 API 级别不兼容"),
                Map.entry("its API level is lower than 26", "其 API 级别低于 26"),
                Map.entry("app not detected", "未检测到应用"),
                Map.entry("the app is not yet running or not debuggable", "应用尚未运行或不可调试"),
                Map.entry("building and/or launching", "正在构建和/或启动"),
                Map.entry("the selected configuration is currently building and/or launching", "所选配置当前正在构建和/或启动"),
                Map.entry("more than one executor is running", "正在运行多个执行器"),
                Map.entry("more than one type of executor is running configuration", "有多种类型的执行器正在运行该配置"),
                Map.entry("no runner available", "没有可用的运行器"),
                Map.entry("there are no Program Runners available to run the given configuration (perhaps project needs a sync?)", "没有可用于运行所选配置的程序运行器（可能需要同步项目？）")
            ),
            Map.of(),
            28, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.execution.common.applychanges.ApplyChangesAction",
            "669ad2ef0232fb75f4d0d3606ff356633f3790656bb082e86cd73357ab17b9f7",
            Map.of(
                "Apply Changes and Restart Activity", "应用更改并重启 Activity",
                "&Apply Changes and Restart Activity", "应用更改并重启 Activity(&A)",
                "Attempt to apply resource and code changes and restart activity.", "尝试应用资源和代码更改并重启 Activity。",
                "debug execution", "正在调试",
                "it is currently not allowed during debugging", "当前不允许在调试期间使用"
            ),
            Map.of(),
            5, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.execution.common.applychanges.CodeSwapAction",
            "d0935c404508f285f0dca9deafa6efe697eccbb8162f5bc92711f1d49aa017c2",
            Map.of(
                "Apply Code Changes", "应用代码更改",
                "Apply Cod&e Changes", "应用代码更改(&E)",
                "Attempt to apply only code changes without restarting anything.", "尝试仅应用代码更改而不重启任何内容。",
                "test project", "测试项目",
                "the selected configuration is a test configuration", "所选配置是测试配置"
            ),
            Map.of(),
            5, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.run.deployment.selector.DeviceAndSnapshotComboBoxAction",
            "3e248e391d76a0d9d90ec7f272f495525a551cea494c8a0c51e45eeb939a197d",
            Map.of(
                "Add a run/debug configuration", "添加运行/调试配置",
                "Loading Devices...", "正在加载设备…",
                "Select Device...", "选择设备…",
                "Set active device", "设置活动设备"
            ),
            Map.of("Not applicable for the \"\u0001\" configuration", "不适用于“\u0001”配置"),
            4, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.gct.login2.ui.GoogleLoginAction",
            "cc0fa1bf388bc82e9fe7623fbbf9693999617418034e92b0d8596f80675b1de7",
            Map.of(
                "Sign in to Google...", "登录 Google…",
                "Initializing...", "正在初始化…"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.actions.license.ShowLicensesUsedAction",
            "71ecf851293944f1dbfc532a6997e4eb92c79ba1bc8d7ecb865e597a0cdb8b81",
            Map.of(
                "_Licenses", "许可证(_L)",
                "Collecting licenses", "正在收集许可证信息"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.actions.NewVersionCatalogAction",
            "dd91b4b57e0cdb00e7082dacd8d4d88de572a1aa58e5e74150c6a9cb3b830095",
            Map.of(
                "Version Catalog", "版本目录",
                "Create a new Version Catalog file", "创建新的版本目录文件"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.devicemanagerv2.DeviceManagerPanel",
            "58c7e2fd84fa9136ec4b1390faec34eec636e95fe4cdcad970af61125d85e456",
            Map.of(
                "Add Device", "添加设备",
                "Add a new device", "添加新设备",
                "No devices connected.", "未连接设备。",
                "Add a new device...", "添加新设备…",
                "Group", "分组",
                "Group By", "分组方式",
                "Form Factor", "设备类型"
            ),
            Map.of(),
            7, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.devicemanagerv2.GroupByNoneAction",
            "408bb117f73a5bf05520e0ec82c80bb41874953a6648983d30ae4e2726c60aaa",
            Map.of("None", "无"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.devicemanagerv2.DeviceTableColumns$Status",
            "30788adec77f23d234e7a36a50300eca294912ad0b39def58311e86e20aae967",
            Map.of("Status", "状态"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.avd.StudioLocalEmulatorProvisionerPlugin$createDeviceAction$1",
            "2d4bafa1503902a7b5ffeed2ec1f1e6e5edb7ca8b056146df2e33590d79df410",
            Map.of("Create Virtual Device", "创建虚拟设备"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.actions.AndroidOpenFileAction",
            "2736e3cea6672cca48b6ee8405132244eb8b49ce67bf4ded967cb97ddb5318c2",
            Map.of("Open...", "打开…"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.actions.AndroidAddRtlSupportAction",
            "d3134b8d27d54d02d7f67eea937a6c84efbb59857746e1046e5f09e8f34a26a2",
            Map.of("Add Right-to-Left (RTL) Support...", "添加从右到左（RTL）支持…"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.ui.resourcemanager.actions.OpenResourceManagerAction",
            "a747572f78c7ce70fa1bb4e55ff6916f80387de28b9685870867e3daae20c780",
            Map.of(
                "Resource Manager", "资源管理器",
                "Open the Resource Manager", "打开资源管理器"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.profilers.ProfileRunExecutor",
            "50febe64fff4fab4d19611fe6ef4f954b50032f37dbf24f3c3e04fda2ceb2678",
            Map.of(
                "Profile selected configuration", "对所选配置进行性能分析",
                "Profile", "性能分析"
            ),
            Map.of(
                "Profiler: Run '\u0001'", "性能分析器：运行“\u0001”",
                "Profile '\u0001'", "对“\u0001”进行性能分析"
            ),
            3, 2
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.profilers.ProfileRunExecutorGroup",
            "29f9722132985fe390a921d764c9fe3d20936fa8b432fb0d3fe01979b52d362a",
            Map.of(
                "Profile selected configuration", "对所选配置进行性能分析",
                "Profile", "性能分析"
            ),
            Map.of(),
            5, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.profilers.ProfileRunExecutorGroup$ProfilerSetting",
            "46f4a5e4037520f28eda4840c812931d7b8b614691c0f1baaffa71cfafeb2138",
            Map.of(
                "Profile", "性能分析",
                "Profiler: Run as profileable (low overhead)", "性能分析器：以可分析模式运行（低开销）",
                "Profiler: Run as debuggable (complete data)", "性能分析器：以可调试模式运行（完整数据）",
                "Profiler: Run", "性能分析器：运行",
                "Profile with low overhead (profileable)", "以低开销进行性能分析（可分析）",
                "Profile with complete data (debuggable)", "使用完整数据进行性能分析（可调试）"
            ),
            Map.of(
                "Profiler: Run '\u0001' as profileable (low overhead)", "性能分析器：以可分析模式运行“\u0001”（低开销）",
                "Profiler: Run '\u0001' as debuggable (complete data)", "性能分析器：以可调试模式运行“\u0001”（完整数据）",
                "Profiler: Run '\u0001'", "性能分析器：运行“\u0001”",
                "Profile '\u0001' with low overhead (profileable)", "以低开销对“\u0001”进行性能分析（可分析）",
                "Profile '\u0001' with complete data (debuggable)", "使用完整数据对“\u0001”进行性能分析（可调试）",
                "Profile '\u0001'", "对“\u0001”进行性能分析"
            ),
            7, 6
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.devicemanagerv2.DeleteDeviceAction",
            "3d63c46124e572dbe2a9a9401e15e758d6746b7fef8fa9a087bd34386206988b",
            Map.of(
                "Delete", "删除",
                "Delete this device", "删除此设备",
                " This will stop the device.", " 这将停止该设备。",
                "Confirm Deletion", "确认删除"
            ),
            Map.of("Do you really want to delete \u0001?\u0001", "确定要删除 \u0001 吗？\u0001"),
            4, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.devicemanagerv2.DeleteTemplateAction",
            "96a2c3d79e2fc453e6ceb22db72e348bb4a16bd6c38a39809b52466685f79333",
            Map.of("Delete", "删除", "Delete this device", "删除此设备"),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.devicemanagerv2.DuplicateDeviceAction",
            "e7004f410c9f7e3004d03485fd3ed3c9a55fad4f24c15f10cf3f8136e1f08a2e",
            Map.of("Duplicate", "复制", "Duplicate this device", "复制此设备"),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.devicemanagerv2.EditDeviceAction",
            "56409122cffba1ecddef23f5681ca616948abf264c27a83679eb1686ed95cc34",
            Map.of("Edit", "编辑", "Edit this device", "编辑此设备"),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.devicemanagerv2.HideDeviceAction",
            "edc99aeb63cc5897ce386a4d85925e60e92a070e46f910deb6821066d0ea1453",
            Map.of("Hide", "隐藏", "Hide from device manager", "从设备管理器中隐藏"),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.devicemanagerv2.ShowOnDiskAction",
            "05d5dbf26c74fd81d2b51da61483480a57a94b3cfd0abde468753e56c80c2fae",
            Map.of("Show", "显示", "Show this device", "显示此设备"),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.devicemanagerv2.StartStopMirroringButton",
            "6ed321b0ce9bdf9df0288ddae3b414cb5da167eae3f5be11dd6774a1e88358ed",
            Map.of("Start Mirroring", "开始镜像", "Stop Mirroring", "停止镜像"),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.devicemanagerv2.WipeDataAction",
            "ac3ad13f2a6c64f98770b07585649e9c5f49d6ad274749b848c8eb66a884b6ed",
            Map.of(
                "Wipe Data", "擦除数据",
                "Wipe the user data of this AVD", "擦除此 AVD 的用户数据",
                " This will stop the device.", " 这将停止该设备。",
                "Confirm Data Wipe", "确认擦除数据"
            ),
            Map.of("Do you really want to wipe user files from \u0001?\u0001", "确定要擦除 \u0001 中的用户文件吗？\u0001"),
            4, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.devicemanagerv2.ColdBootAction",
            "adda51c10a5be2c8cfffc3fee7a3cfca596f4497c0ee8b697b56d737b2fcc84a",
            Map.of("Cold Boot", "冷启动"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.devicemanagerv2.PairGlassesAction",
            "c2979889637e8aad4f02bd64055c1f26e19a048bbf869193af449ac7ad1e7418",
            Map.of("Pair Glasses", "配对智能眼镜"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.devicemanagerv2.UnpairGlassesAction",
            "94c91ffce5f94747cd62449d698dc20e2499247c559ccd016120a3e71dc56a1c",
            Map.of("Unpair Glasses", "取消配对智能眼镜"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.devicemanagerv2.PairWearableDeviceAction",
            "ab2409d64803d8c1581190babba71e959a487a15315603795e0944cc8eafabef",
            Map.of("Pair Wearable", "配对穿戴设备"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.devicemanagerv2.ViewPairedDevicesAction",
            "f161f22c8b4129773ccc6d38c9b79c64bc67314244d0a987026c46ba7bc27704",
            Map.of("View Paired Device(s)", "查看已配对设备"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.devicemanagerv2.UnpairWearableDeviceAction",
            "02bcb76721815632397510d62197b57e46bd154ca50e46f5d8a3b024fc366e37",
            Map.of("Unpair Device", "取消配对设备"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.devicemanagerv2.ViewDetailsAction",
            "8941ab950fc5ab6fe9aaab9fed46bd9a0347a01cf33be2eabe99fe53e986e7aa",
            Map.of("View Details", "查看详情"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.devicemanagerv2.details.PairedDevicesPanel",
            "cb6d4c3cd30caf5c07329ac214ecd031e16dc4527e2c886499a69332dd8f6106",
            Map.of("Add", "添加", "Remove", "移除", "Disconnect", "断开连接"),
            Map.of(),
            3, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.devicemanagerv2.details.DeviceInfoPanelKt",
            "f13c81fde10c8ab4c98a4780b841025d82fd0c020906c317fe0fc2d06b0bd56d",
            Map.of("Properties", "属性", "Copy properties to clipboard", "将属性复制到剪贴板"),
            Map.of("Battery: \u0001", "电池：\u0001"),
            2, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.devicemanagerv2.details.PairedDevicesTable$Name",
            "56e32e9933ba2f4ec6ac38b32824dd337c94874f813e4118b3d0690ca974dd27",
            Map.of("Unknown Android version", "未知 Android 版本"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.streaming.core.StreamingToolWindowManager",
            "19b3d9d0a6cf977eaaab25642e1ca3e2e90e376482b104fc90e560dde2152ece",
            Map.of(
                "Connected Devices", "已连接设备",
                "Reserved Remote Devices", "已预留的远程设备",
                "Remote Devices", "远程设备",
                "Virtual Devices", "虚拟设备"
            ),
            Map.of(
                "Device \u0001 (\u0001) has disconnected", "设备 \u0001（\u0001）已断开连接",
                "About to Start Mirroring of \u0001", "即将开始镜像 \u0001"
            ),
            4, 2
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.streaming.core.StreamingToolWindowManager$NewTabAction",
            "b2e0cf38611fa400a879d99b9dc66deff00b6781e33ec42a5eb079937dea6538",
            Map.of("Add Device", "添加设备", "Show a new device", "显示新设备"),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.streaming.core.StreamingToolWindowManager$ToggleDeviceFrameAction",
            "bd2a47da42e051efc0e45d29459dd0022976256a58ab7645cc0c6efed9bd31d1",
            Map.of("Show Device Frame", "显示设备边框"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.streaming.core.StreamingToolWindowManager$ToggleZoomToolbarAction",
            "fecbfe083b5b171384c2f29b69657c0116503fb2b56e2c0e75e589baa50826dd",
            Map.of("Show Zoom Controls", "显示缩放控件"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.streaming.core.StreamingToolWindowManager$ToolbarPlacementActionGroup",
            "dec56ad6f00298cb7d605069702fe4bffae2a6338c2cb27f6905da56419cb353",
            Map.of("Toolbar Placement", "工具栏位置"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.streaming.device.actions.DeviceFoldingActionGroup",
            "0ed48f832aded9ef638e33527aaad6f686c993e36b47cae86657d8ba1491b45b",
            Map.of("Fold/Unfold", "折叠/展开", "unknown state", "未知状态"),
            Map.of("\u0001 (currently \u0001)", "\u0001（当前：\u0001）"),
            2, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.deviceprovisioner.ExtendReservationAction$Status",
            "14fc5a2db1e0cb06ebe81d3d4c59e07b4db50bd232277d9aa28b858375a68091",
            Map.of(
                "Reservation remaining time not available", "无法获取剩余租期时间",
                "less than 1 min", "少于 1 分钟"
            ),
            Map.of(
                "\u0001 min", "\u0001 分钟",
                "Reservation: \u0001 remaining", "租期剩余：\u0001"
            ),
            2, 2
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.deviceprovisioner.ExtendReservationAction$ExtendAction",
            "4008895e1cc0013c191775e9dddcec3ca9c15be50862ab106e638a54e9fa3304",
            Map.of(),
            Map.of(
                "\u0001 mins", "\u0001 分钟",
                "Extend \u0001", "延长 \u0001",
                "Extend the device reservation by \u0001", "将设备租期延长 \u0001"
            ),
            0, 4
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.adtui.actions.ZoomType",
            "18f7563a288700839b25dbee6d8201800c37b840cf5a7d0350160b56ef7fcbed",
            Map.of(
                "Zoom to Fit Screen", "缩放以适应屏幕",
                "Zoom to Actual Size (100%)", "缩放到实际大小（100%）",
                "Zoom In", "放大",
                "Zoom Out", "缩小"
            ),
            Map.of(),
            4, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.adtui.actions.ZoomResetAction",
            "b6c30bb42291029783933a4d3ebb6437b88041430853b3588d07b4b18d187358",
            Map.of("Reset", "重置", "Reset Zoom", "重置缩放"),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.adtui.actions.PanSurfaceAction",
            "a1213c0f40bfe7fe6dae9ba1f29a525c6c0a9bbfbd332b8ef688b24ad3d9f602",
            Map.of(
                "Pan screen (hold SPACE bar and drag)", "平移画面（按住空格键并拖动）",
                "Click and drag the surface.", "点击并拖动画面。"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.run.deployment.selector.SelectMultipleDevicesDialog",
            "78e5e38fe7b2f002bb41fa8021044c3483b8b6e25da5ad7f564df3acc2df612a",
            Map.of(
                "Select Multiple Devices", "选择多个设备",
                "Available devices", "可用设备",
                "Some of the selected targets are for the same device. Each target should be for a different device.",
                "部分所选目标对应同一台设备。每个目标应对应不同的设备。",
                "Some of the targets have a preferred ABI set. However, the preferred ABI may be ignored when deploying to multiple devices.",
                "部分目标设置了首选 ABI，但部署到多个设备时可能会忽略首选 ABI。"
            ),
            Map.of(),
            4, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.run.deployment.selector.SelectMultipleDevicesDialogTableModel",
            "20739daa865554f3a97e611e760aba4aa1099f0279eab50ffb96dd1c15a7d5d9",
            Map.of(
                "Type", "类型",
                "Device", "设备",
                "Serial Number", "序列号",
                "Boot Option", "启动选项"
            ),
            Map.of(),
            4, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.adb.wireless.v2.ui.WifiAvailableDevicesDialog",
            "e03c8df1102cee6163da0dc16aa4357dd5dfaac2a3030db84ddc0db56594af8f",
            Map.ofEntries(
                Map.entry("Pair devices over Wi-Fi", "通过 Wi-Fi 配对设备"),
                Map.entry("Close", "关闭"),
                Map.entry("Name", "名称"),
                Map.entry("IP Address & Port", "IP 地址与端口"),
                Map.entry("Preparing Wi-Fi pairing...", "正在准备 Wi-Fi 配对…"),
                Map.entry("Wi-Fi Pairing Not Supported", "不支持 Wi-Fi 配对"),
                Map.entry("This system does not meet the requirements to support Wi-Fi pairing.", "当前系统不满足支持 Wi-Fi 配对的要求。"),
                Map.entry("Please update to the latest version of \"platform-tools\" using the SDK manager.", "请使用 SDK 管理器将“platform-tools”更新到最新版本。"),
                Map.entry("Open SDK Manager", "打开 SDK 管理器"),
                Map.entry("Learn more", "了解更多"),
                Map.entry("ADB Version Too Low", "ADB 版本过低"),
                Map.entry("The currently installed version of the \"Android Debug Bridge\" (adb) does not support Wi-Fi pairing.", "当前安装的“Android 调试桥”（adb）版本不支持 Wi-Fi 配对。"),
                Map.entry("ADB Invocation Error", "ADB 调用错误"),
                Map.entry("There was an unexpected error during Wi-Fi pairing initialization.", "初始化 Wi-Fi 配对时发生意外错误。"),
                Map.entry("mDNS Disabled in ADB", "ADB 中已禁用 mDNS"),
                Map.entry("mDNS backend is disabled.", "mDNS 后端已禁用。"),
                Map.entry("1. Make sure it is enabled in ADB Settings.", "1. 请确保已在 ADB 设置中启用它。"),
                Map.entry("2. Make sure you are not using a manually managed ADB server.", "2. 请确保未使用手动管理的 ADB 服务器。"),
                Map.entry("Open ADB Settings", "打开 ADB 设置"),
                Map.entry("1. Connect to the Same Network", "1. 连接到同一网络"),
                Map.entry("Ensure your workstation and device are on the same wireless network.", "确保你的工作站和设备连接到同一无线网络。"),
                Map.entry("2. Enable Wireless Debugging", "2. 启用无线调试"),
                Map.entry("On your Android 11+ device, go to Developer Options > Wireless debugging. ", "在 Android 11 及更高版本的设备上，转到“开发者选项 > 无线调试”。"),
                Map.entry("No devices found.\n\n", "未找到设备。\n\n"),
                Map.entry("Please double-check that:\n", "请仔细检查以下各项：\n"),
                Map.entry("• Your device and computer are on the same Wi-Fi network.\n", "• 你的设备和计算机连接在同一个 Wi-Fi 网络下。\n"),
                Map.entry("• 'Wireless debugging' is enabled in your device's Developer Options.\n\n", "• 已在设备的“开发者选项”中启用“无线调试”。\n\n"),
                Map.entry("If both are correct, your network may be blocking mDNS traffic.", "如果以上两项均正确，你的网络可能拦截了 mDNS 流量。"),
                Map.entry("Unknown", "未知")
            ),
            Map.of("No devices found for \"\u0001\".", "未找到与“\u0001”匹配的设备。"),
            35, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.adb.wireless.v2.ui.ComposableSingletons$WifiAvailableDevicesDialogKt",
            "fa42b6f994b9ddf250655b3d951d3d879ce2038c5a7b914c1bb902f1c64aa903",
            Map.of(
                "Refresh", "刷新",
                "ADB Wi-Fi 1.0 Device", "ADB Wi-Fi 1.0 设备",
                "ADB Wi-Fi v1.0 has limited pairing capability. Update device to the latest API to use ADB Wi-Fi 2.0 or higher. Note: Some hardware may not support the latest API version.",
                "ADB Wi-Fi v1.0 的配对能力受限。请将设备更新至最新 API 以使用 ADB Wi-Fi 2.0 或更高版本。注意：部分硬件可能不支持最新 API 版本。",
                "Learn More", "了解更多",
                "Pair", "配对"
            ),
            Map.of(),
            6, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.adb.wireless.v2.ui.WifiAvailableDevicesDialogKt",
            "2645286e193ec94335dd21415143c824a2662d11ece00422f0ffeab462a2cbf1",
            Map.of("Unknown", "未知"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.connection.assistant.ConnectionAssistantBundleCreator",
            "35f2425776b6c392c82017b276e90424fc25bb822fca28d3f69091c4af0627e7",
            Map.of(
                "/connection_assistant_bundle.xml", "/connection_assistant_bundle_zh.xml",
                "/connection_assistant_unsupported_bundle.xml", "/connection_assistant_unsupported_bundle_zh.xml"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.connection.assistant.actions.ListUsbDevicesActionStateManager",
            "3375d5f6aee1f88a5abe7f26ae55a8395529a1d28ba332dea1adc144652f0468",
            Map.of(
                "Loading...", "正在加载…",
                "Install device drivers.", "安装设备驱动程序。",
                " If you want to connect a device for testing, then you need to install the appropriate USB drivers. For more information, read the ",
                " 如果要连接设备进行测试，需要安装相应的 USB 驱动程序。更多信息请阅读",
                "online documentation", "在线文档"
            ),
            Map.of(
                "Android Studio detected \u0001 device(s).", "Android Studio 检测到 \u0001 台设备。",
                "Found \u0001 Android device(s) ready for debugging:", "找到 \u0001 台可调试的 Android 设备：",
                "Found \u0001 Android device(s) with possible problems:", "找到 \u0001 台可能存在问题的 Android 设备：",
                "Found \u0001 USB device(s) not recognized as Android devices:", "找到 \u0001 台未被识别为 Android 设备的 USB 设备：",
                "(\u0001 devices)", "（\u0001 台设备）"
            ),
            4, 5
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.connection.assistant.actions.DeviceSummaryKt",
            "06ea991f0bc0931350d396013033757144142d6e7907184cca22f80ac720c56e",
            Map.of(
                "Unknown device", "未知设备",
                "Device is waiting for you to grant permission for USB debugging", "设备正在等待你授予 USB 调试权限",
                "Device was detected by ADB but not Android Studio.", "ADB 检测到了该设备，但 Android Studio 尚未识别。"
            ),
            Map.of(
                "ADB reports that the device is in the '\u0001' state but Android Studio reports that it is in the '\u0001' state",
                "ADB 报告设备处于“\u0001”状态，但 Android Studio 报告设备处于“\u0001”状态",
                "Device is currently in the \u0001 state", "设备当前处于 \u0001 状态"
            ),
            3, 2
        );
        BytecodePatcher.report(LOG, "Android menus, toolbars, Device Manager, and Connection Assistant actions", count, 72);
    }
}
