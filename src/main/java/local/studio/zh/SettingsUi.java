package local.studio.zh;

import com.intellij.DynamicBundle;
import com.intellij.openapi.options.Configurable;
import com.intellij.openapi.options.ConfigurableEP;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.startup.ProjectActivity;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/**
 * Localizes Android Studio settings tree nodes registered with hardcoded XML displayName
 * attributes instead of resource bundle keys.
 */
public final class SettingsUi implements ProjectActivity {
    private static final Map<String, String> DISPLAY_NAMES = Map.ofEntries(
        Map.entry("Experimental", "实验性功能"),
        Map.entry("Android (Experimental)", "Android（实验性）"),
        Map.entry("Studio Labs", "Studio 实验室"),
        Map.entry("Memory Settings", "内存设置"),
        Map.entry("Build Analyzer", "构建分析器"),
        Map.entry("Google Accounts", "Google 账号"),
        Map.entry("Communications", "消息与通知"),
        Map.entry("Gradle Declarative Focus", "Gradle 声明式焦点"),
        Map.entry("Espresso Test Recorder", "Espresso 测试录制器")
    );

    static void installApplication() {
        if (!Locale.SIMPLIFIED_CHINESE.equals(DynamicBundle.getLocale())) {
            return;
        }
        localize(Configurable.APPLICATION_CONFIGURABLE.getExtensionList());
    }

    @Override
    public Object execute(Project project, Continuation<? super Unit> continuation) {
        if (Locale.SIMPLIFIED_CHINESE.equals(DynamicBundle.getLocale())) {
            localize(Configurable.PROJECT_CONFIGURABLE.getExtensions(project));
        }
        return Unit.INSTANCE;
    }

    private static void localize(Iterable<ConfigurableEP<Configurable>> eps) {
        for (ConfigurableEP<Configurable> ep : eps) {
            if (ep.key == null && ep.displayName != null) {
                String translated = DISPLAY_NAMES.get(ep.displayName);
                if (translated != null) {
                    ep.displayName = translated;
                }
            }
        }
    }
}
