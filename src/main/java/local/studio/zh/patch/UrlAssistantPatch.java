package local.studio.zh.patch;

import com.intellij.openapi.diagnostic.Logger;
import com.intellij.util.lang.UrlClassLoader;
import java.util.Map;

/** Localizes App Links Assistant tutorial bundle. */
public final class UrlAssistantPatch {
    private static final Logger LOG = Logger.getInstance(UrlAssistantPatch.class);

    private UrlAssistantPatch() {}

    public static void install(UrlClassLoader loader) {
        int count = 0;
        count += BytecodePatcher.patch(
            loader,
            "com.google.urlassistant.UrlAssistServiceCreators",
            "54edfbbd4c6d79373372c911ea92fd0ec5cbbe27a43aa5c9fc204c245e560a7a",
            Map.of(
                "/url_assist_tutorial_bundle.xml", "/url_assist_tutorial_bundle_zh.xml",
                "/url_assist_tutorial_bundle_with_ai.xml", "/url_assist_tutorial_bundle_with_ai_zh.xml"
            ),
            Map.of(),
            2, 0
        );
        BytecodePatcher.report(LOG, "App Links Assistant tutorial bundle", count, 1);
    }
}
