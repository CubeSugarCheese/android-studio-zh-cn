package test;
import com.android.tools.idea.npw.project.ChooseAndroidProjectStep;
import com.android.tools.idea.npw.model.NewProjectModel;
import com.android.tools.idea.wizard.model.ModelWizard;
import com.android.tools.idea.wizard.ui.*;
import java.awt.*;
import java.awt.image.*;
import java.io.File;
import javax.swing.*;
import javax.imageio.ImageIO;
class ProjectProbe {
    static Window wizard;
    static AbstractButton next,back;
    static void inspect(Component c){
        if(!c.isShowing())return;
        String t=c instanceof JLabel l ? l.getText(): c instanceof AbstractButton b?b.getText():c instanceof javax.swing.text.JTextComponent x?x.getText():c instanceof JComboBox<?> b?String.valueOf(b.getSelectedItem()):null;
        if(c instanceof AbstractButton b && t!=null && t.contains("下一步"))next=b;
        if(c instanceof AbstractButton b && t!=null && t.contains("上一步"))back=b;
        if(t!=null && !t.isBlank())System.out.println("NPW "+c.getClass().getSimpleName()+" "+t.replaceAll("\\s+"," ").substring(0,Math.min(t.replaceAll("\\s+"," ").length(),215)));
        if(c instanceof Container p) for(Component it:p.getComponents())inspect(it);
    }
    static void picture(String name)throws Exception{
        SwingUtilities.invokeAndWait(()->{
            for(Window w:Window.getWindows())if(w.isShowing()){
                System.out.println("DIALOG "+w.getClass()+" "+w.getBounds()+" "+(w instanceof JDialog dialog?dialog.getTitle():""));
                if(w instanceof JDialog d && "新建项目".equals(d.getTitle()))wizard=d;
            }
            if(wizard==null) return;
            inspect(wizard);
            try{
              var img=new Robot().createScreenCapture(wizard.getBounds());
              ImageIO.write(img,"png",new File(System.getProperty("probe.dir"),name+".png"));
            }catch(Exception ex){throw new RuntimeException(ex);}
        });
    }
    static void run()throws Exception{
        System.out.println("SDK "+org.jetbrains.android.sdk.AndroidSdkUtils.isAndroidSdkAvailable());
        SwingUtilities.invokeLater(()->{
          try{
            var step=new ChooseAndroidProjectStep(new NewProjectModel(),null);
            var model=new ModelWizard.Builder().addStep(step).build();
            var panel=new StudioWizardDialogBuilder(model,"新建项目").build(new SimpleStudioWizardLayout());
            panel.show();
          }catch(Throwable e){e.printStackTrace();}
        });
        Thread.sleep(5100);
        SwingUtilities.invokeAndWait(()->{for(Window w:Window.getWindows())if(w instanceof JDialog d && d.isShowing() && "新建项目".equals(d.getTitle()))d.setBounds(65,85,1230,700);});
        Thread.sleep(880);
        picture("templates");
        if(wizard==null)throw new AssertionError("no wizard");
        SwingUtilities.invokeLater(()->{if(next!=null && next.isEnabled())next.doClick();});
        Thread.sleep(2200);
        picture("template-config");
        SwingUtilities.invokeLater(()->{if(back!=null && back.isEnabled())back.doClick();});
        Thread.sleep(1300);
        picture("template-back");
        var robot=new Robot();
        var pos=wizard.getLocationOnScreen();
        String[] names={"wear","tv","car","xr","mobile"};
        int[] rows={157,189,221,253,125};
        for(int i=0;i<rows.length;i++){
            robot.mouseMove(pos.x+74,pos.y+rows[i]);
            robot.mousePress(java.awt.event.InputEvent.BUTTON1_DOWN_MASK);
            robot.mouseRelease(java.awt.event.InputEvent.BUTTON1_DOWN_MASK);
            Thread.sleep(670);
            picture("category-"+names[i]);
        }
        SwingUtilities.invokeAndWait(()->{
            var dialog=new com.android.tools.idea.ui.ChooseApiLevelDialog(null,24);
            var win=dialog.getWindow();
            System.out.println("API_DIALOG maxSet="+(win!=null && win.isMaximumSizeSet())+" min="+(win==null?null:win.getMinimumSize()));
            dialog.close(0);
        });
    }
}
