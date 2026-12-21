package local.studio.zh;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import javax.swing.table.*;
import javax.swing.text.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import com.intellij.openapi.diagnostic.Logger;

final class Wizard {
    private static final Map<String,String> dict = new LinkedHashMap<>();
    private static final Map<String,String> apiDict = new LinkedHashMap<>();
    private static final Map<String,String> months = Map.ofEntries(
        Map.entry("January","1"),Map.entry("February","2"),Map.entry("March","3"),
        Map.entry("April","4"),Map.entry("May","5"),Map.entry("June","6"),
        Map.entry("July","7"),Map.entry("August","8"),Map.entry("September","9"),
        Map.entry("October","10"),Map.entry("November","11"),Map.entry("December","12"));
    private static final java.util.regex.Pattern US_DATE = java.util.regex.Pattern.compile("^([A-Za-z]+)\\s+(\\d{1,2}),\\s*(\\d{4})$");
    private static final java.util.regex.Pattern H3_BLOCK = java.util.regex.Pattern.compile("<h3>(.*?)</h3>(.*?)(?=<h3>|$)", java.util.regex.Pattern.DOTALL);
    private static final Set<String> titles = new HashSet<>();
    private static final Set<Window> active = Collections.newSetFromMap(new WeakHashMap<>());
    private static final String[] prefix = {"Total download size:", "Available disk space:", "SDK Path:", "SDK Location:", "Android SDK Location:", "Android platform libraries for targeting platform:", "Packages to install:", "Packages to uninstall:"};
    private static void loadTsv(String resource, Map<String,String> target) throws IOException {
        try (var stream=Wizard.class.getResourceAsStream(resource)) {
            if (stream==null) return;
            try (var lines=new BufferedReader(new InputStreamReader(stream,StandardCharsets.UTF_8))) {
                for (String line; (line=lines.readLine())!=null; ) {
                    int i=line.indexOf('\t');
                    if (i>0) target.put(line.substring(0,i),line.substring(i+1));
                }
            }
        }
    }
    static void install() {
        if (GraphicsEnvironment.isHeadless()) return;
        try {
            loadTsv("/studio-wizard.tsv", dict);
            loadTsv("/studio-api-distribution.tsv", apiDict);
        } catch(IOException ex) { Logger.getInstance(Wizard.class).warn(ex); return; }
        for(String t : new String[]{"Android Studio Setup Wizard","Android Support Plugin Setup Wizard","Android Studio Setup","SDK Setup","SDK Quickfix Installation","SDK Component Installer","Exit Setup Wizard","Android Studio First Run","AEHD Installation","SDK Component Installation Log","Finding Android SDK location","Finding Available SDK Components","SDK 组件安装程序","SDK 组件安装器","Android Studio 安装向导","Android Studio 设置向导","Android Studio 安装程序","Android SDK Setup Wizard","Android SDK Setup","Android SDK 安装向导","Android Platform/API Version Distribution"}) {
            titles.add(t); titles.add(dict.getOrDefault(t,t));
        }
        titles.add("新建项目"); titles.add("New Project");
        if(EventQueue.isDispatchThread())start(); else EventQueue.invokeLater(Wizard::start);
    }
    private static String title(Window w) {
        return w instanceof Frame f ? f.getTitle() : w instanceof Dialog d ? d.getTitle() : "";
    }
    private static final String WATCHED="local.studio.zh.watched";
    private static final String UPDATING="local.studio.zh.busy";
    private static final Set<String> progressTitles = Set.of(
        "Finding Available SDK Components", "Finding Android SDK location",
        "Fetching Android SDK component information", "Installing Android SDK",
        "Checking for updated SDK components","Fetching packages to install",
        "Loading SDK","Loading Remote SDK","Checking for existing Android Virtual Devices",
        "Creating Android virtual device","正在查找可用的 SDK 组件","正在查找 Android SDK 位置");
    private static final ContainerAdapter children=new ContainerAdapter(){
        @Override public void componentAdded(ContainerEvent event) {
            Component c=event.getChild();
            if(c instanceof CellRendererPane)return;
            if (EventQueue.isDispatchThread()) watch(c);
            else EventQueue.invokeLater(()->watch(c));
        }
    };
    private static final java.beans.PropertyChangeListener changes=e->{
        if (!(e.getSource() instanceof JComponent c) || Boolean.TRUE.equals(c.getClientProperty(UPDATING)))return;
        if("document".equals(e.getPropertyName()) && c instanceof JEditorPane p) observeText(p);
        if (EventQueue.isDispatchThread()) apply(c);
        else EventQueue.invokeLater(()->apply(c));
    };
    private static void start(){
        Toolkit.getDefaultToolkit().addAWTEventListener(event->{
            if(event instanceof WindowEvent we && (we.getID()==WindowEvent.WINDOW_OPENED || we.getID()==WindowEvent.WINDOW_ACTIVATED))
                attach(we.getWindow());
            else if(event instanceof ComponentEvent ce && ce.getID()==ComponentEvent.COMPONENT_SHOWN && ce.getComponent() instanceof Window w)attach(w);
        }, AWTEvent.WINDOW_EVENT_MASK | AWTEvent.COMPONENT_EVENT_MASK);
        for(Window w:Window.getWindows()) if(w.isShowing()) attach(w);
    }
    private static boolean isProgress(Component c) {
        if(c instanceof JLabel l && l.getText()!=null && progressTitles.contains(l.getText().strip().replaceFirst("(?:\\.\\.\\.|…)$","")))return true;
        if(c instanceof JTextComponent || c instanceof JTree || c instanceof JTable || c instanceof JList)return false;
        if(c instanceof Container parent)for(Component item:parent.getComponents())if(isProgress(item))return true;
        return false;
    }
    private static void attach(Window w){
        if (active.contains(w))return;
        if(Welcome.attach(w))return;
        String t=title(w);
        boolean named=t!=null && (titles.contains(t)||progressTitles.contains(t));
        if(!named && !(w instanceof Dialog && isProgress(w)))return;
        active.add(w);
        String v=dict.get(t);
        if(v!=null){
            if(w instanceof Frame f)f.setTitle(v);
            if(w instanceof Dialog d)d.setTitle(v);
        }
        if(w instanceof RootPaneContainer root)watch(root.getRootPane());
        else watch(w);
    }
    private static void watch(Component c){
        if(c instanceof CellRendererPane)return;
        if(c instanceof JComponent jc){
            if(Boolean.TRUE.equals(jc.getClientProperty(WATCHED))) { apply(jc); return; }
            jc.putClientProperty(WATCHED,true);
            if(c instanceof JLabel || c instanceof AbstractButton)jc.addPropertyChangeListener("text",changes);
            if(c instanceof JProgressBar)jc.addPropertyChangeListener("string",changes);
            if(c instanceof JTable)jc.addPropertyChangeListener("model",changes);
            if(c instanceof JEditorPane p && !p.isEditable()){
               jc.addPropertyChangeListener("document",changes);
               observeText(p);
            }
            apply(jc);
        }
        if(c instanceof JLabel || c instanceof AbstractButton || c instanceof JTextComponent || c instanceof JTree || c instanceof JList || c instanceof JTable)return;
        if(c instanceof Container parent){
            parent.addContainerListener(children);
            for(Component child:parent.getComponents()) watch(child);
        }
    }
    private static void observeText(JEditorPane pane) {
        var doc=pane.getDocument();
        if(doc.getProperty(WATCHED)!=null)return;
        doc.putProperty(WATCHED,true);
        var ref=new java.lang.ref.WeakReference<>(pane);
        doc.addDocumentListener(new javax.swing.event.DocumentListener(){
            private boolean pending;
            private void schedule(){
                JEditorPane p=ref.get();
                if(p==null || pending || Boolean.TRUE.equals(p.getClientProperty(UPDATING)))return;
                pending=true;
                // Swing forbids changing a document inside its notification.
                EventQueue.invokeLater(()->{pending=false;apply(p);});
            }
            public void insertUpdate(javax.swing.event.DocumentEvent e){schedule();}
            public void removeUpdate(javax.swing.event.DocumentEvent e){schedule();}
            public void changedUpdate(javax.swing.event.DocumentEvent e){}
        });
    }
    private static void apply(JComponent c){
        if(Boolean.TRUE.equals(c.getClientProperty(UPDATING)))return;
        c.putClientProperty(UPDATING,true);
        try{
            if(c instanceof JProgressBar progress && progress.isStringPainted()){
                String s=progress.getString(),v=translate(s);
                if(!Objects.equals(s,v))progress.setString(v);
            }
            visit(c);
        }catch(RuntimeException ex){
            if(c.getClientProperty("zh.warn")==null){
                c.putClientProperty("zh.warn",true);
                Logger.getInstance(Wizard.class).warn(ex);
            }
        }finally{c.putClientProperty(UPDATING,null);}
    }
    private static void render(Component c){
        if(c instanceof JLabel || c instanceof AbstractButton)apply((JComponent)c);
        else if(c instanceof Container p)for(Component element:p.getComponents())render(element);
    }
    private static String translateLastUpdated(String date) {
        var m = US_DATE.matcher(date);
        if (m.matches()) {
            String month = months.get(m.group(1));
            if (month != null) return "最后更新：" + m.group(3) + " 年 " + month + " 月 " + m.group(2) + " 日";
        }
        return "最后更新：" + date;
    }
    private static String translateApiHtml(String html) {
        String inner = html.substring(6, html.length() - 7);
        var matcher = H3_BLOCK.matcher(inner);
        var out = new StringBuilder("<html>");
        int pos = 0;
        while (matcher.find()) {
            if (matcher.start() > pos) out.append(inner, pos, matcher.start());
            String heading = matcher.group(1).strip();
            out.append("<h3>").append(apiDict.getOrDefault(heading, matcher.group(1))).append("</h3>");
            String body = matcher.group(2);
            String[] parts = body.split("<br>", -1);
            for (int i = 0; i < parts.length; i++) {
                if (i > 0) out.append("<br>");
                String item = parts[i].strip();
                out.append(item.isEmpty() ? parts[i] : apiDict.getOrDefault(item, parts[i]));
            }
            pos = matcher.end();
        }
        if (pos == 0) return html;
        if (pos < inner.length()) out.append(inner, pos, inner.length());
        return out.append("</html>").toString();
    }
    private static String translate(String raw) {
        if (raw==null || raw.isBlank() || raw.length()>8000) return raw;
        if (raw.charAt(0)>=0x4e00 && raw.charAt(0)<=0x9fff) return raw;
        String key=raw.strip().replaceAll("\\s+"," ");
        String caption=TemplateText.label(key);
        if(!caption.equals(key))return caption;
        if(key.startsWith("<html>Your app will run on approximately <b>") && key.endsWith("</b> of devices.</html>")){
            String percent=key.substring(key.indexOf("<b>")+3,key.indexOf("</b>"));
            if(percent.matches("[0-9., ]+%"))return "<html>此应用可在约 <b>"+percent+"</b> 的设备上运行。</html>";
        }
        if(key.startsWith("<html>The minimum SDK version determines the lowest level of Android"))
            return "<html>最低 SDK 版本决定了你的应用可运行的最低 Android 版本。<br><br>通常你会希望覆盖尽可能多的用户，理想情况下支持所有设备（最低 SDK 设为 1）。但这会带来一些缺点，例如缺少新特性，而且使用过旧设备的用户已经极少。<br><br>选择最低 SDK 版本时，应在目标用户覆盖率与应用所需功能之间做好权衡。<br><br><b>点击左侧各个 Android 版本 / API 级别以查看更多信息。</b></html>";
        if(key.startsWith("<html><h3>") && key.endsWith("</html>"))
            return translateApiHtml(key);
        if(key.startsWith("Last updated:"))
            return translateLastUpdated(key.substring("Last updated:".length()).strip());
        String v=dict.get(key);
        if (v!=null) return v;
        if(key.endsWith("…") || key.endsWith("...")) {
            String stem=key.replaceFirst("(?:\\.\\.\\.|…)$","").strip();
            String translated=dict.getOrDefault(stem+"...",dict.get(stem));
            if(translated!=null)return translated.endsWith("…") ? translated : translated+"…";
        }
        if(key.startsWith("Downloading "))return "正在下载 "+raw.strip().substring(12);
        if(key.startsWith("Fetching URL: "))return "正在获取 "+raw.strip().substring(14);
        if(key.startsWith("Parsing legacy package: "))return "正在解析旧版软件包："+raw.strip().substring(24);
        if(key.startsWith("Preparing ") && key.length()>10)return "正在准备 "+raw.strip().substring(10);
        if(key.startsWith("Installing ") && key.length()>11)return "正在安装 "+raw.strip().substring(11);
        if (key.startsWith("<html>") && key.contains("No Android SDK found."))
            return "<html><b>未找到 Android SDK。</b><br><br>请先下载所需组件，或选择已有的 SDK，然后继续。</html>";
        if (key.startsWith("<html>")) {
            String plain=key.replaceAll("(?i)<br\\s*/?>"," ").replaceAll("<[^>]*>","").strip().replaceAll("\\s+"," ");
            v=dict.get(plain);
            if(v!=null)return "<html>"+v+"</html>";
        }
        for (String p:prefix) if(key.startsWith(p)) return dict.get(p)+key.substring(p.length());
        for(String p: new String[]{"Android Virtual Device","Android SDK Platform","Performance (Android Emulator hypervisor driver)"})
            if(key.startsWith(p+" – ("))return dict.get(p)+key.substring(p.length());
        return raw;
    }
    private static void visit(Component c) {
        if(c instanceof JLabel l) {
            String s=l.getText(),v=translate(s); if(!Objects.equals(s,v)) l.setText(v);
        } else if (c instanceof AbstractButton b) {
            String s=b.getText(),v=translate(s);
            if (!Objects.equals(s,v)) {
                if(b.getActionCommand()==null || Objects.equals(b.getActionCommand(),s)) b.setActionCommand(s);
                b.setText(v);
            }
        } else if(c instanceof JTable t) {
            if(t.getModel().getClass().getName().equals("com.android.tools.idea.welcome.wizard.SdkComponentsTableModel")) {
                for(int i=0;i<t.getColumnCount();i++){
                    TableColumn col=t.getColumnModel().getColumn(i);
                    TableCellRenderer orig=col.getCellRenderer();
                    if(orig!=null && orig.getClass().getName().startsWith("com.android.tools.idea.welcome.wizard.")) {
                        col.setCellRenderer((table,val,selected,focus,row,colIdx)->{
                            Component view=orig.getTableCellRendererComponent(table,val,selected,focus,row,colIdx);
                            render(view); return view;
                        });
                    }
                }
            }
            return;
        } else if (c instanceof JEditorPane p) {
            if (!p.isEditable()) translatePane(p);
            return;
        } else if (c instanceof JTree tree) {
            var orig=tree.getCellRenderer();
            if (orig!=null && orig.getClass().getName().equals("com.android.tools.idea.sdk.wizard.LicenseAgreementStep$1")) {
                tree.setCellRenderer((view,node,sel,expanded,leaf,row,focus)->{
                    var cell=orig.getTreeCellRendererComponent(view,node,sel,expanded,leaf,row,focus);
                    if(row==0 && cell instanceof com.intellij.ui.SimpleColoredComponent label){
                        label.clear();
                        label.append("许可证",com.intellij.ui.SimpleTextAttributes.REGULAR_ATTRIBUTES);
                    }
                    return cell;
                });
            }
            return;
        } else if(c instanceof JTextComponent || c instanceof JList || c instanceof CellRendererPane) return;

    }
    // Only translate known UI copy. Preserve every path, package ID, link, license and log.
    private static void translatePane(JEditorPane pane) {
        Document d=pane.getDocument();
        if(d.getLength()==0 || d.getLength()>16000) return;
        try {
            String text=d.getText(0,d.getLength());
            if(text.equals(pane.getClientProperty("zh.lastUI")))return;
            String compact=text.strip().replaceAll("\\s+"," ");
            boolean summary=text.contains("SDK Folder:") || text.contains("SDK Components to Download:") || text.contains("Setup Type:");
            boolean kvm=text.contains("Configure hardware acceleration for the Android Emulator");
            if(summary || kvm){
                String[] labels=summary ? new String[]{"SDK Folder:","Setup Type:","SDK Components to Download:","Total Download Size:"} : new String[]{"Follow ","Configure hardware acceleration for the Android Emulator"," to enable KVM and achieve better performance."};
                for(String label:labels) {
                    String current=d.getText(0,d.getLength());
                    int pos=current.indexOf(label);
                    if(pos<0 || (summary && pos>0 && current.charAt(pos-1)!='\n'))continue;
                    String v=dict.get(label.strip());
                    if(v==null)continue;
                    if(label.equals("Setup Type:")){
                        String suffix=current.substring(pos+label.length());
                        var match=java.util.regex.Pattern.compile("^(\\s*)(Standard|Custom|STANDARD|CUSTOM)\\b").matcher(suffix);
                        if(match.find())replace(d,pos+label.length()+match.start(2),match.group(2).length(),match.group(2).equalsIgnoreCase("standard")?"标准":"自定义");
                    }
                    replace(d,pos,label.length(),v);
                }
            } else if(dict.containsKey(compact)) {
                replace(d,text.indexOf(text.strip()),text.strip().length(),dict.get(compact));
            } else if(compact.startsWith("Android platform libraries for targeting platform:")){
                replace(d,text.indexOf("Android platform"),"Android platform libraries for targeting platform:".length(),"适用于以下目标平台的 Android 平台库：");
            }
            pane.putClientProperty("zh.lastUI",d.getText(0,d.getLength()));
        } catch(BadLocationException ignored) { /* A page change can replace the document. */ }
    }
    private static void replace(Document d,int start,int length,String value) throws BadLocationException {
        var attrs=d instanceof StyledDocument s?s.getCharacterElement(start).getAttributes().copyAttributes():null;
        d.insertString(start,value,attrs);
        d.remove(start+value.length(),length);
    }
}
