package local.studio.zh;

import com.intellij.openapi.diagnostic.Logger;
import com.intellij.util.lang.UrlClassLoader;
import java.util.Map;
import local.studio.zh.patch.BytecodePatcher;

/**
 * Localizes the Compose-based StartupSignInDialog ("Sign in to Android Studio").
 */
final class SignInDialog {
    private static final Logger LOG = Logger.getInstance(SignInDialog.class);
    private static final String DIALOG_CLASS = "com.google.gct.login2.ui.StartupSignInDialog";
    private static final String DIALOG_SHA = "2647e9d02ae403be00101bb549af6a6ab164f13a85ced2c250d319d498715dd8";
    private static final String SINGLETONS_CLASS = "com.google.gct.login2.ui.ComposableSingletons$StartupSignInDialogKt";
    private static final String SINGLETONS_SHA = "25582821ba5f09d67a7ca31fe2ae71b0e91b5841efdf8211c1a1d7a4caaabe64";

    static void install(UrlClassLoader loader) {
        int count = 0;
        count += BytecodePatcher.patch(
            loader,
            DIALOG_CLASS,
            DIALOG_SHA,
            Map.of("Skip for now", "暂时跳过"),
            Map.of(
                "Sign in to \u0001", "登录 \u0001",
                "Sign in to your Google account to use Gemini and other Google services in \u0001.",
                "登录你的 Google 账号，以在 \u0001 中使用 Gemini 及其他 Google 服务。"
            ),
            1, 2
        );
        count += BytecodePatcher.patch(
            loader,
            SINGLETONS_CLASS,
            SINGLETONS_SHA,
            Map.of("Sign in to your Google Account", "登录你的 Google 账号"),
            1
        );
        BytecodePatcher.report(LOG, "startup sign-in dialog", count, 2);
    }
}
