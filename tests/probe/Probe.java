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
   if(Boolean.getBoolean("probe.ui"))UiTest.check();
   System.out.println("PROBE DONE");
  } catch(Throwable t){t.printStackTrace();}finally{System.out.flush();System.err.flush();System.exit(0);}
 }
}
