package local.studio.zh.patch;

import com.intellij.openapi.diagnostic.Logger;
import com.intellij.util.lang.UrlClassLoader;
import java.util.Map;

/** Localizes App Links Assistant tutorial bundle and UI classes. */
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
        count += BytecodePatcher.patch(
            loader,
            "com.google.urlassistant.ui.AddUrlDialog",
            "1e2eedecc1fb75082dbdd914e0265c3927e3eb273de18742d42fc913a5217cd6",
            Map.of(
                "Basic URL Mapping", "基本 URL 映射",
                "You can add or edit your URL mapping here", "你可以在此处添加或编辑 URL 映射",
                "Host", "主机",
                "Scheme", "方案",
                "Port", "端口",
                "Mime Type", "MIME 类型",
                "Path", "路径",
                "Order", "顺序"
            ),
            Map.of(),
            9, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.urlassistant.ui.AppLinkOverview$3$1$1",
            "0484d472baefa1b873e810efe25ff837732769e4aa8f88eb06be1b770246dc99",
            Map.of("App Links Assistant", "应用链接助手"),
            Map.of(),
            4, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.urlassistant.ui.AppLinkTestingWindow",
            "0a4910d7f4cd8271944af835f65d6b4d57c4494b6518e43668e42cfab6bbfbbe",
            Map.of(
                "App Links Assistant", "应用链接助手",
                "Test on Device or Emulator", "在设备或模拟器上测试",
                "Run Test", "运行测试"
            ),
            Map.of(),
            3, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.urlassistant.ui.DigitalAssetLinkWindowLegacy",
            "cb0a3518c72f7c146d99eebdcd526d3e086c5a4b409e8ea6540298cc4a55d7a4",
            Map.ofEntries(
                Map.entry("Failed to save the DAL file.", "保存 DAL 文件失败。"),
                Map.entry("SHA256 Fingerprint of signing certificate", "签名证书的 SHA-256 指纹"),
                Map.entry("Browse", "浏览"),
                Map.entry("Generate Digital Asset Links file", "生成 Digital Asset Links 文件"),
                Map.entry("Save file", "保存文件"),
                Map.entry(
                    "Link your Digital Asset Links file with your app and verify that it has been uploaded to the current location.",
                    "将 Digital Asset Links 文件与你的应用关联，并验证其已上传到当前位置。"
                ),
                Map.entry("Link and Verify", "关联并验证"),
                Map.entry("Preview:", "预览："),
                Map.entry("Verifying..", "正在验证…"),
                Map.entry("Site domain", "网站域名"),
                Map.entry("Application ID", "应用 ID"),
                Map.entry("Android App Links Support", "Android 应用链接支持"),
                Map.entry("Declare Website Association", "声明网站关联"),
                Map.entry("Select keystore file", "选择密钥库文件"),
                Map.entry("Signing config", "签名配置"),
                Map.entry(
                    "Specify either the signing config or the keystore file used to sign your app to obtain the SHA256 fingerprint.",
                    "指定用于对应用签名的签名配置或密钥库文件，以获取 SHA-256 指纹。"
                ),
                Map.entry("Select a module you want to work on", "选择要处理的模块"),
                Map.entry("Support Smart Lock for Passwords", "支持 Smart Lock 密码功能"),
                Map.entry("Sign in URL", "登录 URL"),
                Map.entry("Sign in URL is the same as site domain", "登录 URL 与网站域名相同")
            ),
            Map.of(),
            20, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.urlassistant.ui.UrlAssistantWindow",
            "0d0896df4558708db0915c5cefac610d63cbb890e0a87e3a06cc28ee6f76ff85",
            Map.ofEntries(
                Map.entry("URL Mapping", "URL 映射"),
                Map.entry("Please input your URL here including the scheme", "请在此输入包含方案（scheme）的 URL"),
                Map.entry("Android App Links Support", "Android 应用链接支持"),
                Map.entry("URL-to-Activity mappings", "URL 到 Activity 映射"),
                Map.entry("The URL was already added as a test URL.", "此 URL 已添加为测试 URL。"),
                Map.entry("Add as a test URL", "添加为测试 URL"),
                Map.entry("This is the preview of the AndroidManifest file", "这是 AndroidManifest 文件的预览"),
                Map.entry("Open AndroidManifest.xml", "打开 AndroidManifest.xml"),
                Map.entry("Host", "主机"),
                Map.entry("Path values", "路径值"),
                Map.entry("Order", "顺序")
            ),
            Map.of(),
            13, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.urlassistant.ui.components.FixAllManifestIssuesButton$2$1$1",
            "d2f95d1c5acda5b39e509bbc2e3073fc29c3cc05b0bdb8059a300b7baa2e75ec",
            Map.of("App Links Assistant", "应用链接助手"),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.urlassistant.ui.digitalassetlink.FingerprintSelectionView",
            "dff4f7f11f094c84a91a0e202b39ba365e6578c893225ac9035e3aded6aeb50d",
            Map.of("Password", "密码"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.urlassistant.Order",
            "d69f480106ee991157222a0f5b4179d6e8343354addc002af4514084421ae9d2",
            Map.of("0 (default)", "0（默认）"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.urlassistant.AppLinksAssistantInspectionWithLogging$getBatchSuppressActions$1$1",
            "2bad34793d401c3cb5c6cb6d8cccb8d619241e3d5cc571c84ae8f7edf41efb1f",
            Map.of(
                "Suppress for file", "为此文件屏蔽",
                "Suppress for tag", "为此标签屏蔽"
            ),
            Map.of(),
            2, 0
        );
        BytecodePatcher.report(LOG, "App Links Assistant tutorial bundle", count, 10);
    }
}
