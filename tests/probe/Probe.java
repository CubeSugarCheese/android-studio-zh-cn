package test;
import java.util.*;
import com.intellij.DynamicBundle;
import com.intellij.l10n.LocalizationUtil;
import com.android.tools.idea.devicemanagerv2.DeviceManagerBundle;
import com.android.tools.idea.logcat.LogcatBundle;
import org.jetbrains.android.util.AndroidBundle;
public class Probe implements com.intellij.openapi.application.ApplicationStarter{
 public boolean isHeadless(){return !Boolean.getBoolean("probe.ui");}
 public int getRequiredModality(){return NOT_IN_EDT;}
 public void main(List<String> args){
  try {
   var zip = java.nio.file.Path.of(System.getProperty("probe.zip"));
   var descriptor = com.intellij.ide.plugins.PluginDescriptorLoader.loadDescriptorFromArtifact(zip, com.intellij.openapi.application.ApplicationInfo.getInstance().getBuild());
   System.out.println("ZIP "+descriptor.getPluginId()+" "+descriptor.getName()+" "+com.intellij.ide.plugins.PluginInstaller.rootEntryName(zip));
   System.out.println("JAVA LOCALE "+Locale.getDefault()+" Android classloader "+AndroidBundle.class.getClassLoader());
   System.out.println("LOCALES "+LocalizationUtil.INSTANCE.getAllAvailableLocales()+" ACTIVE "+DynamicBundle.getLocale());
   System.out.println("MENU "+DynamicBundle.getResourceBundle(DynamicBundle.class.getClassLoader(),"messages.ActionsBundle").getString("group.FileMenu.text"));
   System.out.println("SIGN "+AndroidBundle.message("android.export.package.wizard.title"));
   System.out.println("JVM "+AndroidBundle.message("android.warning.incompatible.gradle.jvm.dialog.description","X","Y","A","B"));
   System.out.println("DEVICE "+DeviceManagerBundle.message("action.text"));
   System.out.println("PAIR "+DeviceManagerBundle.message("glasses.pairing.unpair.confirmation.message","A","B"));
   System.out.println("LOGCAT "+LogcatBundle.message("logcat.clear.log.action.text"));
   System.out.println("WHATSNEW "+new com.android.tools.idea.whatsnew.assistant.v2.ui.WhatsNewVirtualFileImpl().getPresentableName());
   var typeClass = Class.forName("com.android.tools.idea.gradle.notification.ProjectSyncStatusNotificationProvider$NotificationPanel$Type");
   var inProgress = Enum.valueOf((Class<Enum>)typeClass, "IN_PROGRESS");
   var getProvider = typeClass.getDeclaredMethod("getProvider", com.intellij.openapi.project.Project.class, com.intellij.openapi.vfs.VirtualFile.class, Class.forName("com.android.tools.idea.gradle.project.sync.GradleSyncNeededReason"));
   getProvider.setAccessible(true);
   var fn = (java.util.function.Function<?,?>)getProvider.invoke(inProgress, null, null, null);
   var panel = (com.intellij.ui.EditorNotificationPanel)fn.apply(null);
   System.out.println("SYNCBANNER "+panel.getText());
   System.out.println("BACKUPSYNC "+com.intellij.settingsSync.core.SettingsSyncBundle.INSTANCE.message("title.settings.sync"));
   var aiPlugin = com.intellij.ide.plugins.PluginManagerCore.getPlugin(com.intellij.openapi.extensions.PluginId.getId("com.google.tools.ij.aiplugin"));
   System.out.println("AIV2 "+DynamicBundle.getResourceBundle(aiPlugin.getPluginClassLoader(),"messages.V2Bundle").getString("sml.studiobot.v2.agentSelection.selectAgent"));
   System.out.println("STUDIOLABS "+new com.android.tools.studio.labs.StudioLabsSettingsConfigurable().getDisplayName());
   var am = com.intellij.openapi.actionSystem.ActionManager.getInstance();
   for (String id : List.of("Android.AdbDevicePairing","AndroidConnectDebuggerAction","MakeGradleProject","CleanGradleProject","RebuildGradleProject","Android.AnalyzeApk","com.android.build.attribution.ui.OpenBuildAnalyzerAction","SelectBuildVariant","CompileAllSources","Android.SyncProject","android.deploy.ApplyChanges","android.deploy.CodeSwap","GoogleCloudTesting.TestRecorder","DeveloperServices.UrlAssistant","Android.AddCppToModule","OpenFile","HelpTopics","CollectZippedLogs","RestoreDefaultLayout","ResourceExplorer.open","Android Profiler","android.device.power.button","Logcat.ClearLogcat","Adtui.ZoomInAction","sml.KeepAllChanges","Android.Designer.ForceRefreshPreview")) {
    var a = am.getAction(id);
    System.out.println("ACTION "+id+" | "+(a == null ? "NULL" : a.getTemplatePresentation().getText()));
   }
   System.out.println("MEMSET "+new com.android.tools.idea.memorysettings.MemorySettingsConfigurable().getDisplayName());
   System.out.println("DMDELETE "+new com.android.tools.idea.devicemanagerv2.DeleteDeviceAction().getTemplatePresentation().getText());
   var consents = com.intellij.ide.gdpr.ConsentOptions.getInstance().getConsents().getFirst();
   for (var c : consents) {
    if ("rsch.send.usage.stat".equals(c.getId())) System.out.println("CONSENT "+c.getName());
   }
   var urlPlugin = com.intellij.ide.plugins.PluginManagerCore.getPlugin(com.intellij.openapi.extensions.PluginId.getId("com.google.applinkassistant"));
   if (urlPlugin != null) {
    var ub = urlPlugin.getPluginClassLoader().loadClass("com.google.urlassistant.util.UrlAssistantBundle");
    System.out.println("URLASSIST "+ub.getMethod("message", String.class, Object[].class).invoke(null, "app.links.assistant.settings.displayname", new Object[0]));
   }
   var connCreator = new com.android.tools.idea.connection.assistant.ConnectionAssistantBundleCreator();
   System.out.println("CONNASSIST "+(connCreator.getConfig() != null)+" "+(connCreator.getClass().getResource("/connection_assistant_bundle_zh.xml") != null));
   System.out.println("MARKETING "+new com.android.tools.idea.marketing.configurable.MarketingConfigurable().getDisplayName());
   var fbPlugin = com.intellij.ide.plugins.PluginManagerCore.getPlugin(com.intellij.openapi.extensions.PluginId.getId("com.google.services.firebase"));
   if (fbPlugin != null) {
    var fb = fbPlugin.getPluginClassLoader().loadClass("com.google.services.firebase.FirebaseBundle");
    System.out.println("FIREBASE "+fb.getMethod("message", String.class, Object[].class).invoke(null, "ui.connect.input.panel.title", new Object[0]));
   }
   var trPlugin = com.intellij.ide.plugins.PluginManagerCore.getPlugin(com.intellij.openapi.extensions.PluginId.getId("com.google.gct.test.recorder"));
   if (trPlugin != null) {
    var cfg = trPlugin.getPluginClassLoader().loadClass("com.google.gct.testrecorder.settings.TestRecorderSettingsConfigurable").getDeclaredConstructor().newInstance();
    System.out.println("TESTRECORDER "+cfg.getClass().getMethod("getDisplayName").invoke(cfg));
   }
   System.out.println("AGPUPGRADE "+DynamicBundle.getResourceBundle(AndroidBundle.class.getClassLoader(),"messages.AgpUpgradeBundle").getString("agpUpgradeRefactoringProcessor.usageView.header"));
   var wnLoader = Class.forName("com.android.tools.idea.whatsnew.assistant.v2.model.WhatsNewDocumentLoaderImpl");
   var wnParser = Class.forName("com.android.tools.idea.whatsnew.assistant.v2.model.WhatsNewMarkdownParser");
   var wnDoc = wnParser.getMethod("parseMarkdown", com.android.repository.Revision.class, String.class)
       .invoke(wnParser.getField("INSTANCE").get(null), com.android.repository.Revision.parseRevision("2026.2.2"), "# 新增功能：Rabbit 2\n");
   System.out.println("WHATSNEWDOC "+(wnLoader.getResource("/whats-new-zh.zip") != null)+" "+wnDoc.getClass().getMethod("getShortName").invoke(wnDoc));
   var tsdkAction = am.getAction("DeveloperServices.TargetSDKVersionUpgradeAssistant");
   System.out.println("TARGETSDK "+(tsdkAction == null ? "NULL" : tsdkAction.getTemplatePresentation().getText()));
   if(Boolean.getBoolean("probe.ui"))UiTest.check();
   System.out.println("PROBE DONE");
  } catch(Throwable t){t.printStackTrace();}finally{System.out.flush();System.err.flush();System.exit(0);}
 }
}
