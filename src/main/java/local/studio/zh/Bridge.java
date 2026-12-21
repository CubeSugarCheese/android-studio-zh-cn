package local.studio.zh;

import com.intellij.DynamicBundle;
import com.intellij.ide.ApplicationInitializedListener;
import com.intellij.ide.plugins.PluginManagerCore;
import com.intellij.openapi.extensions.PluginId;
import com.intellij.openapi.diagnostic.Logger;
import com.intellij.util.lang.UrlClassLoader;
import java.nio.file.Path;
import java.util.*;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/** Android tooling reads java.util.ResourceBundle with the JVM locale instead of the IDE locale. */
public final class Bridge implements ApplicationInitializedListener {
    @Override public Object execute(Continuation<? super Unit> continuation) {
        if (!Locale.SIMPLIFIED_CHINESE.equals(DynamicBundle.getLocale())) return Unit.INSTANCE;
        try {
            var self = PluginManagerCore.getPlugin(PluginId.getId("local.androidstudio.lang.zhCN"));
            if (self == null) return Unit.INSTANCE;
            Wizard.install();
            SettingsUi.installApplication();
            Path resources = self.getPluginPath().resolve("android-ui.jar");
            Set<ClassLoader> seen = new HashSet<>();
            for (String id : List.of("org.jetbrains.android","com.android.tools.design","androidx.compose.plugins.idea","com.android.tools.ndk","com.google.tools.ij.aiplugin","com.google.gct.directaccess")) {
                var plugin = PluginManagerCore.getPlugin(PluginId.getId(id));
                if (plugin != null && plugin.getPluginClassLoader() instanceof UrlClassLoader loader
                        && loader != DynamicBundle.class.getClassLoader() && seen.add(loader)) {
                    loader.addFiles(List.of(resources));
                    if(id.equals("org.jetbrains.android")){
                        ProjectView.install(loader);
                        ApiLevelDialogFix.install(loader);
                        SignInDialog.install(loader);
                        EditorUi.install(loader);
                    } else if (id.equals("com.google.gct.directaccess")) {
                        EditorUi.installDirectAccess(loader);
                    }
                }
            }
        } catch (RuntimeException | LinkageError problem) {
            Logger.getInstance(Bridge.class).warn("Android Studio Chinese resources unavailable", problem);
        }
        return Unit.INSTANCE;
    }
}
