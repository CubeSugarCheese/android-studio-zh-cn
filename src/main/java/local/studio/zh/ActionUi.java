package local.studio.zh;

import com.intellij.DynamicBundle;
import com.intellij.openapi.actionSystem.ActionManager;
import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.Presentation;
import com.intellij.openapi.actionSystem.impl.ActionConfigurationCustomizer;
import com.intellij.openapi.diagnostic.Logger;
import java.util.Locale;
import java.util.Map;

/**
 * Localizes plugin XML actions declared in plugins that do not register a resource bundle.
 */
public final class ActionUi implements ActionConfigurationCustomizer {
    private static final Logger LOG = Logger.getInstance(ActionUi.class);

    private static final Map<String, String[]> XML_ONLY_ACTIONS = Map.ofEntries(
        Map.entry("DeveloperServices.Firebase", new String[]{null, "将 Firebase 添加到你的应用"}),
        Map.entry("DeveloperServices.TargetSDKVersionUpgradeAssistant", new String[]{"Android SDK 升级助手", "协助升级到更新的 Android SDK"}),
        Map.entry("DeveloperServices.UrlAssistant", new String[]{"应用链接助手", "打开应用链接助手"}),
        Map.entry("GoogleCloudTesting.TestRecorder", new String[]{"录制 Espresso 测试", "为所选配置录制 Espresso 测试"}),
        Map.entry("GoogleCloudTesting.RoboScriptRecorder", new String[]{"录制 Robo 脚本", "为所选配置录制 Robo 脚本"}),
        Map.entry("DumpWorkspaceModel", new String[]{"转储工作区模型（YAML）", "将工作区模型转储为 YAML 平面文件"}),
        Map.entry("Adtui.ZoomInAction", new String[]{"放大", "放大预览"}),
        Map.entry("Adtui.ZoomOutAction", new String[]{"缩小", "缩小预览"}),
        Map.entry("Adtui.ZoomToActualAction", new String[]{"缩放到实际大小（100%）", "缩放到预览的实际大小"}),
        Map.entry("Adtui.ZoomToFitAction", new String[]{"缩放以适应屏幕", "将预览缩放到适应屏幕大小"}),
        Map.entry("Adtui.ZoomResetAction", new String[]{"重置缩放", "将缩放级别重置为默认值"}),
        Map.entry("com.android.screenshottest.action.UpdateReferenceImagesAction", new String[]{"添加/更新参考图像", "从装订线图标添加或更新参考图像"}),
        Map.entry("com.android.screenshottest.action.UpdateReferenceImagesInClassAction", new String[]{"添加/更新参考图像", "为类中所有截图测试添加或更新参考图像"}),
        Map.entry("com.android.screenshottest.action.UpdateReferenceImagesInDirectoryAction", new String[]{"添加/更新参考图像", "为目录中所有截图测试添加或更新参考图像"}),
        Map.entry("com.android.screenshottest.action.UpdateReferenceImagesFromTestPanelAction", new String[]{"更新参考图像…", null}),
        Map.entry("aiplugin.chat.generateunittests", new String[]{"生成单元测试", null}),
        Map.entry("aiplugin.chat.explaintthis", new String[]{"解释此代码", null}),
        Map.entry("com.google.tools.intellij.aiplugin.recitation.IgnorePromptRecitationAction", new String[]{"忽略代码引用", null}),
        Map.entry("AcceptSuggestionAction", new String[]{"接受所选建议", null})
    );

    @Override
    public void customize(ActionManager actionManager) {
        if (!Locale.SIMPLIFIED_CHINESE.equals(DynamicBundle.getLocale())) {
            return;
        }
        int updated = 0;
        for (var entry : XML_ONLY_ACTIONS.entrySet()) {
            AnAction action = actionManager.getActionOrStub(entry.getKey());
            if (action == null) {
                continue;
            }
            Presentation presentation = action.getTemplatePresentation();
            String[] values = entry.getValue();
            if (values[0] != null) {
                presentation.setText(values[0]);
            }
            if (values[1] != null) {
                presentation.setDescription(values[1]);
            }
            updated++;
        }
        if (updated > 0) {
            LOG.info("Localized " + updated + " plugin XML actions without resource bundles");
        }
    }
}
