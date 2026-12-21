package local.studio.zh;

import java.awt.*;
import java.awt.event.*;
import java.util.Map;
import javax.swing.*;
import com.intellij.openapi.actionSystem.ActionManager;
import com.intellij.openapi.diagnostic.Logger;

final class Welcome {
    private static final String SEEN="local.studio.zh.home";
    private static final String BUSY="local.studio.zh.applying";
    private static final String FRAME="com.intellij.openapi.wm.impl.welcomeScreen.FlatWelcomeFrame";
    private static final Map<String,String> actions=Map.of(
        "CreateNewProject","新建项目", "OpenProject","打开",
        "GoogleCloudTools.SampleImport","导入 Android 示例代码",
        "RunDeviceManager2","虚拟设备管理器",
        "AndroidStudio.apkProfilingAndDebugging","分析或调试 APK",
        "sml.ImportAndConvertAction","导入并转换",
        "Configure.ProjectStructure","默认项目结构…");
    private static final Map<String,String> text=Map.ofEntries(
        Map.entry("Android Studio Help","Android Studio 帮助"),
        Map.entry("New Project","新建项目"),Map.entry("Open","打开"),
        Map.entry("More Actions","更多操作"),Map.entry("Clone Repository","克隆仓库"),
        Map.entry("Import an Android Code Sample","导入 Android 示例代码"),
        Map.entry("Virtual Device Manager","虚拟设备管理器"),
        Map.entry("Profile or Debug APK","分析或调试 APK"),
        Map.entry("SDK Manager","SDK 管理器"),
        Map.entry("Import and Convert","导入并转换"),
        Map.entry("Default Project Structure","默认项目结构"),
        Map.entry("Welcome to Android Studio","欢迎使用 Android Studio"),
        Map.entry("欢迎访问 Android Studio","欢迎使用 Android Studio"));
    private static final ContainerAdapter added=new ContainerAdapter(){
        public void componentAdded(ContainerEvent e){
            Component c=e.getChild();
            if(c instanceof CellRendererPane)return;
            if(EventQueue.isDispatchThread()) watch(c); else EventQueue.invokeLater(()->watch(c));
        }
    };
    private static boolean home(Window w){
        return w!=null && (FRAME.equals(w.getClass().getName()) ||
           (w instanceof JFrame f && ("欢迎使用 Android Studio".equals(f.getTitle()) || "欢迎访问 Android Studio".equals(f.getTitle()) || "Welcome to Android Studio".equals(f.getTitle()))));
    }
    static boolean attach(Window w){
        if(home(w)){
            if(!(w instanceof JFrame f))return false;
            var root=f.getRootPane();
            if(root.getClientProperty(SEEN)==null){
                var manager=ActionManager.getInstance();
                actions.forEach((id,translated)->{
                    try {
                        var a=manager.getAction("WelcomeScreen."+id);
                        if(a!=null)a.getTemplatePresentation().setText(translated,false);
                    }catch(RuntimeException e){Logger.getInstance(Welcome.class).warn(e);}
                });
                if(f.getTitle()!=null && text.containsKey(f.getTitle()))f.setTitle(text.get(f.getTitle()));
                watch(root);
                root.revalidate();
                root.repaint();
            }
            return true;
        }
        return false;
    }
    // Only size the two brand labels if their actual allocated space is too small.
    // Keep the original IDE font for a wider panel, a new theme or a font change.
    private static final String BASE="local.studio.zh.brandFont";
    private static final ComponentAdapter resize=new ComponentAdapter(){
        @Override public void componentResized(ComponentEvent event){change((JLabel)event.getComponent());}
    };
    private static void fitBrand(JLabel label,String value){
        Font base=(Font)label.getClientProperty(BASE);
        if(base==null){
            base=label.getFont();
            label.putClientProperty(BASE,base);
            label.addComponentListener(resize);
            label.addPropertyChangeListener("font",e->{
                if(label.getClientProperty(BUSY)==null && e.getNewValue() instanceof Font next){
                    label.putClientProperty(BASE,next);
                    change(label);
                }
            });
        }
        var insets=label.getInsets();
        int available=label.getWidth()-insets.left-insets.right;
        if(label.getIcon()!=null)available-=label.getIcon().getIconWidth()+label.getIconTextGap();
        if(available<=0)return;
        Font fit=base;
        while(fit.getSize2D()>11 && label.getFontMetrics(fit).stringWidth(value)>available)
            fit=base.deriveFont(Math.max(11f,fit.getSize2D()-.5f));
        if(!fit.equals(label.getFont()))
            label.setFont(base instanceof javax.swing.plaf.UIResource ? new javax.swing.plaf.FontUIResource(fit) : fit);
        label.setToolTipText(value);
    }
    private static void watch(Component c){
        if(c instanceof CellRendererPane)return;
        if(c instanceof javax.swing.text.JTextComponent || c instanceof JTree)return;
        if(!(c instanceof JComponent jc) || jc.getClientProperty(SEEN)!=null)return;
        jc.putClientProperty(SEEN,true);
        if(jc instanceof JLabel || jc instanceof AbstractButton){
            change(jc);
            jc.addPropertyChangeListener("text",event->change(jc));
            return;
        }
        if(c instanceof JList || c instanceof JTable)return;
        jc.addContainerListener(added);
        for(Component item:jc.getComponents())watch(item);
    }
    private static void change(JComponent c){
        if(c.getClientProperty(BUSY)!=null)return;
        c.putClientProperty(BUSY,true);
        try {
            String raw=c instanceof JLabel l?l.getText():((AbstractButton)c).getText();
            if(raw==null || raw.isBlank() || c.getFont()==null)return;
            String value=text.getOrDefault(raw,raw);
            boolean logo=value.equals("Android Studio");
            boolean version=value.matches("(?i)^.{1,32}\\s*\\|\\s*20[0-9]{2}\\..*");
            if(!raw.equals(value)){
                if(c instanceof JLabel l)l.setText(value);
                else if(c instanceof AbstractButton b){
                    if(raw.equals(b.getActionCommand()))b.setActionCommand(raw);
                    b.setText(value);
                }
            }
            if((logo || version) && c instanceof JLabel label)fitBrand(label,value);
        }finally{c.putClientProperty(BUSY,null);}
    }
}
