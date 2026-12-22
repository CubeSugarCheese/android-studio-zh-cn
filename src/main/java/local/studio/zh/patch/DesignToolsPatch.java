package local.studio.zh.patch;

import com.intellij.openapi.diagnostic.Logger;
import com.intellij.util.lang.UrlClassLoader;
import java.util.Map;

/** Localizes Design Tools actions, editor states, and Navigation Editor. */
public final class DesignToolsPatch {
    private static final Logger LOG = Logger.getInstance(DesignToolsPatch.class);

    private DesignToolsPatch() {}

    public static void install(UrlClassLoader loader) {
        int count = 0;
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.common.actions.RestoreDefaultWindowLayoutAction",
            "73b198062abd07b90218d8ad90b12015161ffa92cdc3755aec63e742c9a942d3",
            Map.of("Restore Default Layout", "恢复默认布局"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.common.actions.StoreDefaultWindowLayoutAction",
            "29a46914feeb5b4a45362a363cb3326365a04c08e370dcd21fb49caab31bf48a",
            Map.of("Store Current Layout as Default", "将当前布局保存为默认布局"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.common.error.DesignerCommonIssuePanel",
            "9ce270d3cd8bad2a3bc9bd517ff7718b03e4e3a92abee658a2093aebdee285cd",
            Map.of(
                "Loading...", "正在加载…",
                "Designer", "设计器"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.common.error.SharedIssuePanelProvider",
            "f0673d5cd09908abf06e207f3c184fda279fc13116dececf9be221a624bf0e31",
            Map.of(
                "Designer", "设计器",
                "No problems found", "未找到问题"
            ),
            Map.of(
                "No layout problems in \u0001 and qualifiers", "\u0001 及限定符中没有布局问题",
                "No problems in \u0001", "\u0001 中没有问题"
            ),
            2, 2
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.common.editor.DesignerEditorPanel",
            "20064c1fac8fd4e57287bf817c01656e332a06c331f060bb3f3681fc480a4835",
            Map.of(
                "Loading...", "正在加载…",
                "Design editor is unavailable until after a successful project sync", "项目成功同步后才能使用设计编辑器",
                "Waiting for next gradle sync to set AndroidFacet.", "正在等待下次 Gradle 同步以设置 AndroidFacet。",
                "Waiting for build to finish...", "正在等待构建完成…",
                "Design editor is unavailable until next gradle sync.", "下次 Gradle 同步前无法使用设计编辑器。",
                "Failed to initialize editor.", "初始化编辑器失败。",
                "Initializing...", "正在初始化…"
            ),
            Map.of(),
            7, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.actions.ThemeSelectionDialog",
            "52df897b19dbe3784d4f1ac522ad154ef73952a8184787ba5d80069cb36d56bc",
            Map.of(
                "Select Theme", "选择主题",
                "Select a theme", "选择一个主题"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.naveditor.editor.AddDestinationMenu",
            "1d15f5c62ec3e1bbc4517f8e690623f30cdb2f3e6a848e342292d5aed184ba7c",
            Map.of(
                "New Destination", "新建目的地",
                "Search existing destinations", "搜索现有目的地",
                "Loading...", "正在加载…"
            ),
            Map.of("Add \u0001", "添加 \u0001"),
            3, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.naveditor.editor.AddDestinationMenu$createSelectionPanel$6",
            "2b08ad3fa67363c1e518fae2c39db43e44e6d38331bfe0f4e2b5bb2f7461e6e6",
            Map.of("No existing destinations", "没有现有目的地"),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.naveditor.structure.HostPanel",
            "7a71b75a7e64adeda16323e87f4bde6dd78fd2a4b82b24f52faea93cdbb1f39e",
            Map.of(
                "Loading...", "正在加载…",
                "Error finding host activity", "查找宿主 Activity 时出错",
                "No NavHostFragments found", "未找到 NavHostFragment"
            ),
            Map.of(),
            3, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.tools.idea.naveditor.structure.HostPanelKt",
            "3e1826b9a3ffd660bc63e43aa7011a5215d67a3033d92d52d232b731b09c727b",
            Map.of(
                "No NavHostFragments found", "未找到 NavHostFragment",
                "This nav graph must be", "此导航图必须由布局中的",
                "referenced from a", "NavHostFragment 引用",
                "NavHostFragment in a layout in", "才能被访问。",
                "order to be accessible.", "",
                "Using Navigation Component", "使用 Navigation 组件"
            ),
            Map.of(),
            6, 0
        );
        BytecodePatcher.report(LOG, "Design Tools actions, editor states, and Navigation Editor", count, 10);
    }
}
