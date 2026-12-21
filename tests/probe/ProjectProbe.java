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
        var holder=new com.android.tools.idea.ui.ChooseApiLevelDialog[1];
        SwingUtilities.invokeLater(()->{
            try{
                var dialog=new com.android.tools.idea.ui.ChooseApiLevelDialog(null,24);
                holder[0]=dialog;
                dialog.show();
            }catch(Throwable e){e.printStackTrace();}
        });
        Thread.sleep(1200);
        SwingUtilities.invokeAndWait(()->{
            var dialog=holder[0];
            if(dialog==null)throw new AssertionError("no api dialog");
            var win=dialog.getWindow();
            String title=win instanceof Dialog d?d.getTitle():"";
            System.out.println("API_DIALOG maxSet="+(win!=null && win.isMaximumSizeSet())+" title="+title);
            if(win!=null){
                inspect(win);
                try{
                    var img=new BufferedImage(win.getWidth(),win.getHeight(),BufferedImage.TYPE_INT_RGB);
                    var g=img.createGraphics();
                    win.printAll(g);
                    g.dispose();
                    ImageIO.write(img,"png",new File(System.getProperty("probe.dir"),"api-dialog.png"));
                }catch(Exception ex){throw new RuntimeException(ex);}
            }
            dialog.close(0);
        });
        var signIn=new com.google.gct.login2.ui.StartupSignInDialog[1];
        SwingUtilities.invokeLater(()->{
            try{
                var d=new com.google.gct.login2.ui.StartupSignInDialog();
                signIn[0]=d;
                d.show();
            }catch(Throwable e){e.printStackTrace();}
        });
        Thread.sleep(1500);
        SwingUtilities.invokeAndWait(()->{
            var d=signIn[0];
            if(d==null)throw new AssertionError("no signin dialog");
            var win=d.getWindow();
            if(win!=null){
                try{
                    var img=new Robot().createScreenCapture(win.getBounds());
                    ImageIO.write(img,"png",new File(System.getProperty("probe.dir"),"signin-dialog.png"));
                }catch(Exception ex){throw new RuntimeException(ex);}
            }
            System.out.println("SIGNIN_DIALOG shown="+(win!=null && win.isShowing()));
            d.close(0);
        });
    }
}
