package local.studio.zh;

import com.intellij.DynamicBundle;
import com.intellij.openapi.application.Application;
import com.intellij.openapi.application.ApplicationManager;
import com.intellij.openapi.wm.ToolWindow;
import com.intellij.openapi.wm.ToolWindowManager;
import com.intellij.openapi.wm.ex.ToolWindowManagerListener;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Localizes Android Studio tool window stripe titles whose factories hardcode English
 * strings via ToolWindow.setStripeTitle(...) or register <library.toolWindow> without
 * stripe keys in bundles.
 */
public final class ToolWindowTitles implements ToolWindowManagerListener {
    private static final Map<String, String> TITLES = Map.ofEntries(
        Map.entry("Running Devices", "正在运行的设备"),
        Map.entry("Device Manager 2", "设备管理器"),
        Map.entry("Device Explorer", "设备资源管理器"),
        Map.entry("App Inspection", "应用检查"),
        Map.entry("App Quality Insights", "应用质量洞察"),
        Map.entry("Layout Inspector", "布局检查器"),
        Map.entry("Layout Validation", "布局验证"),
        Map.entry("Android Profiler", "性能分析器"),
        Map.entry("Resources Explorer", "资源管理器"),
        Map.entry("Build Variants", "构建变体"),
        Map.entry("APK Project", "APK 项目"),
        Map.entry("App Links Assistant", "应用链接助手"),
        Map.entry("Assistant", "助手")
    );

    private static void apply(ToolWindow tw) {
        if (tw == null || !Locale.SIMPLIFIED_CHINESE.equals(DynamicBundle.getLocale())) {
            return;
        }
        String translated = TITLES.get(tw.getId());
        if (translated == null) {
            return;
        }
        Application app = ApplicationManager.getApplication();
        if (app != null && !app.isDispatchThread()) {
            app.invokeLater(() -> applyOnEdt(tw, translated));
        } else {
            applyOnEdt(tw, translated);
        }
    }

    private static void applyOnEdt(ToolWindow tw, String translated) {
        if (tw.isDisposed()) {
            return;
        }
        if (!translated.equals(tw.getStripeTitle())) {
            tw.setStripeTitle(translated);
        }
        String title = tw.getTitle();
        if (title != null && (title.equals(tw.getId()) || "Device Manager".equals(title) || "Profiler".equals(title))) {
            tw.setTitle(translated);
        }
    }

    @Override
    public void toolWindowsRegistered(List<String> ids, ToolWindowManager toolWindowManager) {
        for (String id : ids) {
            if (TITLES.containsKey(id)) {
                apply(toolWindowManager.getToolWindow(id));
            }
        }
    }

    @Override
    public void toolWindowShown(ToolWindow toolWindow) {
        apply(toolWindow);
    }
}
