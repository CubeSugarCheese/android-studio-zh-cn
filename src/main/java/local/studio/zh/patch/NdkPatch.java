package local.studio.zh.patch;

import com.intellij.openapi.diagnostic.Logger;
import com.intellij.util.lang.UrlClassLoader;
import java.util.Map;

/** Localizes Android NDK actions and native debugger UI. */
public final class NdkPatch {
    private static final Logger LOG = Logger.getInstance(NdkPatch.class);

    private NdkPatch() {}

    public static void install(UrlClassLoader loader) {
        int count = 0;
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.gradle.actions.AddCppToModuleAction",
            "255b2a43a3a23de4080c04546a2b8ff713b17c34bc079246140c015694394cd9",
            Map.of(
                "Add C++ to Module", "向模块添加 C++",
                "Add C/C++ code built with CMake or ndk-build to this module", "向此模块添加使用 CMake 或 ndk-build 构建的 C/C++ 代码"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.ndk.run.editor.NativeAndroidDebugger",
            "bb1e214089182d6fe7de6a86464b625819f06f92e059765b0f4d903c532db06b",
            Map.of("Native Only", "仅原生"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.ndk.run.editor.AutoAndroidDebugger",
            "668837aaa32ed155d1f8b17c4ff598119bdefdc22ab1915c15dbe86223c94f32",
            Map.of("Detect Automatically", "自动检测"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.ndk.run.editor.HybridAndroidDebugger",
            "8b3be90e1260c072dd13f69ebbaefae0b0743127e52b8dd2135fb58843cbb29a",
            Map.of("Dual (Java + Native)", "双模式（Java + 原生）"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.ndk.run.editor.NativeAndroidDebuggerPanel",
            "8a7d330f48fc648441e0fbeaba9036863522375558ee5989a153a68e4e6ab756",
            Map.of(
                "Automatically attach on Debug.waitForDebugger()", "在 Debug.waitForDebugger() 时自动附加",
                "LLDB Post Attach Commands", "LLDB 附加后命令",
                "LLDB Startup Commands", "LLDB 启动命令",
                "Logging", "日志记录",
                "Show static/global variables in the Variables Pane", "在“变量”窗格中显示静态/全局变量",
                "Symbol Directories", "符号目录",
                "Target channels:", "目标通道：",
                "Warn when debugging optimized code", "调试优化后的代码时发出警告"
            ),
            Map.of(),
            8, 0
        );
        BytecodePatcher.report(LOG, "Android NDK actions and native debugger UI", count, 5);
    }
}
