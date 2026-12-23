package local.studio.zh;

import com.intellij.DynamicBundle;
import com.intellij.ide.ApplicationInitializedListener;
import com.intellij.ide.plugins.PluginManagerCore;
import com.intellij.openapi.diagnostic.Logger;
import com.intellij.openapi.extensions.PluginId;
import com.intellij.util.lang.UrlClassLoader;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import local.studio.zh.patch.AndroidActionsPatch;
import local.studio.zh.patch.AndroidDialogsPatch;
import local.studio.zh.patch.AndroidGradleUiPatch;
import local.studio.zh.patch.AndroidSettingsPatch;
import local.studio.zh.patch.AndroidViewsPatch;
import local.studio.zh.patch.DesignToolsPatch;
import local.studio.zh.patch.DirectAccessPatch;
import local.studio.zh.patch.FirebasePatch;
import local.studio.zh.patch.GeminiPatch;
import local.studio.zh.patch.NdkPatch;
import local.studio.zh.patch.TargetSdkAssistantPatch;
import local.studio.zh.patch.TestRecorderPatch;
import local.studio.zh.patch.UrlAssistantPatch;

/**
 * Bridges Chinese resource bundles and bytecode UI patches into Android Studio plugins
 * whose tooling reads java.util.ResourceBundle or hardcodes UI labels in bytecode.
 */
public final class Bridge implements ApplicationInitializedListener {
    private static final List<String> TARGET_PLUGINS = List.of(
        "org.jetbrains.android",
        "com.android.tools.design",
        "androidx.compose.plugins.idea",
        "com.android.tools.ndk",
        "com.google.tools.ij.aiplugin",
        "com.google.gct.directaccess",
        "com.google.gct.test.recorder",
        "com.google.applinkassistant",
        "com.google.services.firebase",
        "com.google.targetsdkversionassistant"
    );

    @Override
    public Object execute(Continuation<? super Unit> continuation) {
        if (!Locale.SIMPLIFIED_CHINESE.equals(DynamicBundle.getLocale())) {
            return Unit.INSTANCE;
        }
        try {
            var self = PluginManagerCore.getPlugin(PluginId.getId("local.androidstudio.lang.zhCN"));
            if (self == null) {
                return Unit.INSTANCE;
            }
            Wizard.install();
            SettingsUi.installApplication();
            if (DynamicBundle.class.getClassLoader() instanceof UrlClassLoader platformLoader) {
                Path consents = self.getPluginPath().resolve("consents-zh.jar");
                if (consents.toFile().isFile()) {
                    platformLoader.addFiles(List.of(consents));
                }
            }
            Path resources = self.getPluginPath().resolve("android-ui.jar");
            Set<ClassLoader> seen = new HashSet<>();
            for (String id : TARGET_PLUGINS) {
                var plugin = PluginManagerCore.getPlugin(PluginId.getId(id));
                if (plugin == null
                    || !(plugin.getPluginClassLoader() instanceof UrlClassLoader loader)
                    || loader == DynamicBundle.class.getClassLoader()
                    || !seen.add(loader)) {
                    continue;
                }
                loader.addFiles(List.of(resources));
                installPluginPatches(id, loader);
            }
        } catch (RuntimeException | LinkageError problem) {
            Logger.getInstance(Bridge.class).warn("Android Studio Chinese resources unavailable", problem);
        }
        return Unit.INSTANCE;
    }

    private static void installPluginPatches(String pluginId, UrlClassLoader loader) {
        switch (pluginId) {
            case "org.jetbrains.android" -> {
                ProjectView.install(loader);
                ApiLevelDialogFix.install(loader);
                SignInDialog.install(loader);
                EditorUi.install(loader);
                AndroidActionsPatch.install(loader);
                AndroidSettingsPatch.install(loader);
                AndroidDialogsPatch.install(loader);
                AndroidGradleUiPatch.install(loader);
                AndroidViewsPatch.install(loader);
            }
            case "com.android.tools.design" -> DesignToolsPatch.install(loader);
            case "com.android.tools.ndk" -> NdkPatch.install(loader);
            case "com.google.tools.ij.aiplugin" -> GeminiPatch.install(loader);
            case "com.google.gct.directaccess" -> {
                EditorUi.installDirectAccess(loader);
                DirectAccessPatch.install(loader);
            }
            case "com.google.gct.test.recorder" -> TestRecorderPatch.install(loader);
            case "com.google.applinkassistant" -> UrlAssistantPatch.install(loader);
            case "com.google.services.firebase" -> FirebasePatch.install(loader);
            case "com.google.targetsdkversionassistant" -> TargetSdkAssistantPatch.install(loader);
            default -> {}
        }
    }
}
