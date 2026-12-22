package local.studio.zh.patch;

import com.intellij.openapi.diagnostic.Logger;
import com.intellij.util.lang.UrlClassLoader;
import java.util.Map;

/** Localizes Espresso Test Recorder settings and actions. */
public final class TestRecorderPatch {
    private static final Logger LOG = Logger.getInstance(TestRecorderPatch.class);

    private TestRecorderPatch() {}

    public static void install(UrlClassLoader loader) {
        int count = 0;
        count += BytecodePatcher.patch(
            loader,
            "com.google.gct.testrecorder.settings.TestRecorderSettingsConfigurable",
            "8cddd2143d9968676fe10d81e8ed57e6f2b3d3eb867ba4a79eaf401aa7a888e4",
            Map.ofEntries(
                Map.entry("Espresso Test Recorder", "Espresso 测试录制器"),
                Map.entry("Data collection and code generation settings", "数据收集与代码生成设置"),
                Map.entry("Launch and tear down settings", "启动与清理设置"),
                Map.entry(
                    "<html><b>Warning:</b> changing these settings could affect the performance of Test Recorder, or impact the quality of the recorded tests.</html>",
                    "<html><b>警告：</b>更改这些设置可能会影响测试录制器的性能，或影响录制测试的质量。</html>"
                ),
                Map.entry("Max UI depth", "最大 UI 深度"),
                Map.entry("ScrollView detection depth", "ScrollView 检测深度"),
                Map.entry("Assertion depth", "断言深度"),
                Map.entry("Limit max depth to identifiable elements", "将最大深度限制为可识别元素"),
                Map.entry("Use text for element matching", "使用文本进行元素匹配"),
                Map.entry("Use content description for element matching", "使用内容描述进行元素匹配"),
                Map.entry("Enable test fragment recording", "启用测试片段录制"),
                Map.entry("Clear app data before recording", "录制前清除应用数据"),
                Map.entry("Clear app data after recording", "录制后清除应用数据"),
                Map.entry("Exit app after recording", "录制后退出应用")
            ),
            Map.of(),
            14, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.gct.testrecorder.ui.TestRecorderAction",
            "b69cb4148adcaa90262b11fb6ed078b08b768dde72fa62de6fac6542e7e5ad11",
            Map.of(
                "Record Espresso Test", "录制 Espresso 测试",
                "Please create an Android Application or Blaze Command Run configuration with a valid module and Default or Specified launch activity.",
                "请创建具有有效模块和默认或指定启动 Activity 的 Android 应用或 Blaze 命令运行配置。",
                "No suitable run configuration found", "未找到合适的运行配置",
                "Pick configuration to launch", "选择要启动的配置",
                "Unknown error", "未知错误",
                "Could not launch Espresso Test Recorder", "无法启动 Espresso 测试录制器",
                "Espresso Test Recorder does not support projects with native C code.", "Espresso 测试录制器不支持包含原生 C 代码的项目。",
                "Espresso test cannot be recorded", "无法录制 Espresso 测试"
            ),
            Map.of(),
            8, 0
        );
        BytecodePatcher.report(LOG, "Espresso Test Recorder settings and actions", count, 2);
    }
}
