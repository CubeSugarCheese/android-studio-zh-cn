package test;
import java.awt.*;
import javax.swing.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import com.android.tools.idea.welcome.wizard.*;
import com.android.tools.idea.welcome.config.*;
import com.android.tools.idea.welcome.install.*;
import com.google.wireless.android.sdk.stats.SetupWizardEvent.SetupWizardMode;
public class UiTest {
 static JFrame frame;
 static AbstractButton next,custom;
 static void dump(Component c){
   if (!c.isShowing()) return;
   String t=null;
   if(c instanceof JLabel l)t=l.getText();
   if(c instanceof AbstractButton b){
    t=b.getText();
    if(t!=null && t.matches(".*(Next|下一步).*"))next=b;
    if(t!=null && t.matches(".*(Custom|自定义).*"))custom=b;
   }
   if (c instanceof JEditorPane p) t=p.getText();
   if(t!=null && !t.isBlank())System.out.println("UI "+c.getClass().getSimpleName()+" "+c.getFont().getFamily()+"/"+c.getFont().getSize()+" "+t.substring(0,Math.min(360,t.length())));
   if(c instanceof Container p)for(Component child:p.getComponents())dump(child);
 }
 static void capture(String label){
   next=custom=null;
   System.out.println("SCREEN "+label+" "+frame.getTitle());
   dump(frame);
   try{
    BufferedImage img=new BufferedImage(frame.getWidth(),frame.getHeight(),BufferedImage.TYPE_INT_RGB);
    Graphics2D g=img.createGraphics();frame.printAll(g);g.dispose();
    ImageIO.write(img,"png",new File(System.getProperty("probe.dir"),label+".png"));
   } catch(Exception ex){ex.printStackTrace();}
 }
 static void checkProgress() throws Exception {
    System.out.println("FONTS "+java.util.Arrays.stream(GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames(java.util.Locale.ENGLISH)).filter(n->n.contains("CJK SC")||n.contains("YaHei")||n.equals("Noto Sans SC")).toList());
    SwingUtilities.invokeAndWait(()->{
      var runner=new com.android.tools.idea.progress.StudioProgressRunner(false,"Finding Available SDK Components",null);
      runner.runSyncWithProgress((progress,continuation)->{
        progress.setText("Fetch remote repository...");
        progress.setSecondaryText("Downloading https://dl.google.com/android/repository/repository2-4.xml");
        progress.setFraction(.3);
        try {
          Thread.sleep(1300);
          SwingUtilities.invokeAndWait(()->seeProgress("progress"));
          progress.setText("Computing updates...");
          progress.setFraction(.8);
          Thread.sleep(420);
          SwingUtilities.invokeAndWait(()->seeProgress("progress2"));
        } catch(Exception ex){ex.printStackTrace();}
        return kotlin.Unit.INSTANCE;
      });
    });
 }
 static void seeProgress(String key) {
    for(var w:Window.getWindows())if(w.isShowing()){
      System.out.println("PROGRESS-WIN "+w.getClass()+" title="+(w instanceof Dialog d?d.getTitle():w.getName()));
      dump(w);
      try{
        var img=new BufferedImage(w.getWidth(),w.getHeight(),BufferedImage.TYPE_INT_RGB);
        var g=img.createGraphics(); w.printAll(g);g.dispose();
        ImageIO.write(img,"png",new File(System.getProperty("probe.dir"),key+".png"));
      }catch(Exception ex){ex.printStackTrace();}
    }
 }
 static void checkSize()throws Exception{
   final var form=new com.android.tools.idea.welcome.wizard.forms.ProgressStepForm[1];
   final var head=new JLabel[1];
   Font prior=UIManager.getFont("Label.font");
   SwingUtilities.invokeAndWait(()->{
     var f=new com.android.tools.idea.welcome.wizard.forms.ProgressStepForm();
     form[0]=f;
     f.getLabel().setText("Downloading x86_64-37.0_r08.zip (64%): 1.3 / 2.1 GB ...");
     f.getLabel2().setText("https://dl.google.com/android/repository/sys-img/google_apis_playst...0_r08.zip");
     f.getProgressBar().setIndeterminate(false);f.setFraction(.16);
     var panel=new JPanel(new BorderLayout());
     head[0]=new JLabel("Downloading Components");
     head[0].setFont(prior.deriveFont(prior.getSize2D()+4f));
     head[0].setBorder(BorderFactory.createEmptyBorder(16,32,16,32));
     var body=new JPanel(new BorderLayout());
     body.setBorder(BorderFactory.createEmptyBorder(28,28,20,28));
     body.add(f.getRoot());
     panel.add(head[0],BorderLayout.NORTH);
     panel.add(body);
     frame=new JFrame("Android Studio Setup Wizard");
     frame.setUndecorated(true);
     frame.setContentPane(panel);
     frame.setSize(900,300);
     frame.setVisible(true);
   });
   Thread.sleep(450);
   SwingUtilities.invokeAndWait(()->{
     var f=form[0];
     for(int i=0;i<65;i++) f.getLabel().setText("Downloading x86_64-37.0_r08.zip ("+i+"%): 1.3 / 2.1 GB ...");
     frame.validate();
     dump(frame);
     System.out.println("FONT_TEST "+head[0].getFont().getSize()+"/"+f.getLabel().getFont().getSize()+"/"+f.getLabel2().getFont().getSize()+"/"+f.getShowDetailsButton().getFont().getSize()+" defaultsUnchanged="+prior.equals(UIManager.getFont("Label.font")));
     var img=new BufferedImage(1350,450,BufferedImage.TYPE_INT_RGB);
     var g=img.createGraphics();
     g.scale(1.5,1.5);
     g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
     frame.getContentPane().printAll(g);
     g.dispose();
     try{ ImageIO.write(img,"png",new File(System.getProperty("probe.dir"),"download-150.png")); }catch(Exception ex){throw new RuntimeException(ex);}
     frame.dispose();
     f.dispose();
   });
 }
 static Component more;
 static JTree nav;
 static JComboBox<?> sizes;
 static void snap(String name){
   try {
    var pos=frame.getLocationOnScreen();
    var img=new Robot().createScreenCapture(new Rectangle(pos.x,pos.y,frame.getWidth(),frame.getHeight()));
    ImageIO.write(img,"png",new File(System.getProperty("probe.dir"),"real-"+name+".png"));
   }catch(Exception ex){throw new RuntimeException(ex);}
 }
 static void choose(String target)throws Exception{
   SwingUtilities.invokeAndWait(()->{
     System.out.println("CHOOSE "+sizes.getSelectedItem()+" -> "+target);
     for(int i=0;i<sizes.getItemCount();i++){
       String val=String.valueOf(sizes.getItemAt(i));
       if(val.equals(target)||val.equals(target.replace(".0",""))){sizes.setSelectedIndex(i);return;}
     }
     throw new IllegalArgumentException(target);
   });
   Thread.sleep(950);
   SwingUtilities.invokeAndWait(()->{snap("changed"+target);walk(frame,0);fonts();});
 }
 static void fonts(){
   var u=com.intellij.ide.ui.UISettings.getInstance();
   System.out.println("UISET "+u.getOverrideLafFonts()+" "+u.getFontFace()+" "+u.getFontSize2D()+" "+u.getCurrentIdeScale());
   for(String key:new String[]{"Label","Button","TextField","ComboBox","Tree","Table","MenuItem"}){
     var font=UIManager.getFont(key+".font");
     System.out.println("STYLE "+key+" "+font.getFamily()+"/"+font.getSize2D());
   }
 }
 static void page(String name,int row)throws Exception{
    SwingUtilities.invokeAndWait(()->{nav.setSelectionRow(row);});
    Thread.sleep(950);
    SwingUtilities.invokeAndWait(()->{ snap(name);capture(name);walk(frame,0);fonts(); });
 }
 static void walk(Component c,int depth){
   if(!c.isShowing())return;
   if(c instanceof JTree t && nav==null)nav=t;
   if(c instanceof JComboBox<?> box && String.valueOf(box.getSelectedItem()).matches("[0-9]+[.]0"))sizes=box;
   if(c instanceof JComboBox box)System.out.println("BOX "+box.getSelectedItem()+" "+box.getFont());
   if(c instanceof JScrollPane jsp && jsp.getHorizontalScrollBar().isShowing())System.out.println("OVERFLOW "+jsp.getViewport().getViewSize()+" "+jsp.getViewport().getExtentSize());
   String text=c instanceof JLabel l?l.getText():c instanceof AbstractButton b?b.getText():"";
   if(text!=null && text.contains("更多操作"))more=c;
   System.out.println("WT "+" ".repeat(depth)+c.getClass().getName()+" "+c.getWidth()+"x"+c.getHeight()+" "+(c.getFont()==null?"-":c.getFont().getSize())+" "+text);
   if(c instanceof Container p)for(var item:p.getComponents())walk(item,depth+1);
 }
 static void home()throws Exception{
   SwingUtilities.invokeAndWait(()->{
    var manager=com.intellij.openapi.actionSystem.ActionManager.getInstance();
    if(Boolean.getBoolean("debug.actions"))for(String id:manager.getActionIdList("WelcomeScreen.")){
      var a=manager.getAction(id);
      if(a!=null)System.out.println("ACT "+id+" "+a.getClass().getName()+" | "+a.getTemplatePresentation().getText());
    }
    fonts();
    frame=new com.intellij.openapi.wm.impl.welcomeScreen.FlatWelcomeFrame(new com.intellij.openapi.wm.impl.welcomeScreen.TabbedWelcomeScreen(true));
    frame.setSize(800,650);
    frame.setVisible(true);
   });
   Thread.sleep(1600);
   SwingUtilities.invokeAndWait(()->{
      capture("home");walk(frame,0);
      if(more instanceof AbstractButton button)button.doClick();
      else if(more!=null){
        for(int id:new int[]{501,502,500}) more.dispatchEvent(new java.awt.event.MouseEvent(more,id,System.currentTimeMillis(),0,6,6,1,false,1));
      }
   });
   Thread.sleep(850);
   SwingUtilities.invokeAndWait(()->{
      capture("menu");
      for(String id:new String[]{"CreateNewProject","OpenProject","GoogleCloudTools.SampleImport","RunDeviceManager2","AndroidStudio.apkProfilingAndDebugging"}){
       var a=com.intellij.openapi.actionSystem.ActionManager.getInstance().getAction("WelcomeScreen."+id);
       System.out.println("HOMETEXT "+id+" "+a.getTemplatePresentation().getText());
      }
      for(Window w:Window.getWindows())if(w.isShowing() && w!=frame)walk(w,0);
      try{var device=new java.awt.Robot(); var point=frame.getLocationOnScreen();var img=device.createScreenCapture(new Rectangle(point.x,point.y,800,650));ImageIO.write(img,"png",new File(System.getProperty("probe.dir"),"fullhome.png"));}catch(Exception ex){ex.printStackTrace();}
   });
   var keyboard=new Robot();keyboard.keyPress(27);keyboard.keyRelease(27);
   Thread.sleep(350);
   page("customize",1);
   if(Boolean.getBoolean("probe.switchSize")){
     choose("14.0");
     choose("16.0");
     choose("14.0");
   }
   page("learn",3);
   page("plugins",2);
 }
 static void check()throws Exception{
   if(Boolean.getBoolean("probe.templates")){ProjectProbe.run();return;}
   checkSize();
   checkProgress();
   SwingUtilities.invokeAndWait(()->{
     var screen=new StudioFirstRunWelcomeScreen(FirstRunWizardMode.NEW_INSTALL,new SdkComponentInstaller(),new FirstRunWizardTracker(SetupWizardMode.NEW_INSTALL,false));
     frame=new JFrame();
     frame.setContentPane(screen.getWelcomePanel());
     screen.setupFrame(frame);
     frame.setVisible(true);
   });
   Thread.sleep(1000);
   SwingUtilities.invokeAndWait(()->{capture("welcome");if(next!=null && next.isEnabled())next.doClick();capture("first");});
   Thread.sleep(900);
   SwingUtilities.invokeAndWait(()->{capture("type");if(custom!=null){custom.doClick();System.out.println("CUSTOM "+custom.isSelected()); if(next!=null && next.isEnabled())next.doClick();capture("firstSdk");}});
   Thread.sleep(1300);
   SwingUtilities.invokeAndWait(()->{capture("sdk"); if(next!=null && next.isEnabled())next.doClick(); capture("firstSummary");});
   Thread.sleep(1200);
   SwingUtilities.invokeAndWait(()->{capture("summary");if(next!=null && next.isEnabled())next.doClick(); capture("firstLicense");});
   Thread.sleep(900);
   SwingUtilities.invokeAndWait(()->{capture("license");});
   SwingUtilities.invokeAndWait(()->{
     var screen=new StudioFirstRunWelcomeScreen(FirstRunWizardMode.MISSING_SDK,new SdkComponentInstaller(),new FirstRunWizardTracker(SetupWizardMode.MISSING_SDK,false));
     frame=new JFrame();
     frame.setContentPane(screen.getWelcomePanel());
     screen.setupFrame(frame);
     frame.setVisible(true);
   });
   Thread.sleep(800);
   SwingUtilities.invokeAndWait(()->capture("missing"));
   home();
 }
}
