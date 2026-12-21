package local.studio.zh;
import com.intellij.openapi.diagnostic.Logger;
import com.intellij.util.lang.UrlClassLoader;
import org.jetbrains.org.objectweb.asm.*;
import java.security.MessageDigest;
import java.util.HexFormat;

/**
 * The Compose project chooser on AI-262.10968.63 renders three strings
 * outside resource bundles. Adapt just those display arguments in memory,
 * without changing template data, saved names or SDK / installation files.
 */
final class ProjectView {
    private static final String CLASS="com.android.tools.idea.npw.project.ComposeChooseAndroidProjectStepKt";
    private static final String SUPPORTED="de952bfd122e343249c00e8574ef7201c5075666bb036a0a0ba8aabff11cb42e";
    static void install(UrlClassLoader loader) {
        try{
            byte[] original=loader.getResourceAsBytes(CLASS.replace('.','/')+".class",false);
            if(original==null || !SUPPORTED.equals(HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(original))))return;
            Class.forName("local.studio.zh.TemplateText",false,loader).getMethod("label",String.class);
            ClassReader reader=new ClassReader(original);
            ClassWriter writer=new ClassWriter(reader,0);
            int[] hits=new int[3];
            reader.accept(new ClassVisitor(Opcodes.ASM9,writer){
                @Override public MethodVisitor visitMethod(int access,String name,String desc,String sig,String[] exceptions){
                    MethodVisitor out=super.visitMethod(access,name,desc,sig,exceptions);
                    return new MethodVisitor(Opcodes.ASM9,out){
                        private boolean inRow;
                        private void localize(){
                            super.visitMethodInsn(Opcodes.INVOKESTATIC,"local/studio/zh/TemplateText","label","(Ljava/lang/String;)Ljava/lang/String;",false);
                        }
                        @Override public void visitLdcInsn(Object c){
                            if(name.equals("LeftSidePanel") && "Templates".equals(c)){
                                c=TemplateText.label("Templates");hits[0]++;
                            }
                            super.visitLdcInsn(c);
                        }
                        @Override public void visitVarInsn(int opcode,int index){
                            super.visitVarInsn(opcode,index);
                            if(name.equals("ProjectEntryListCell") && opcode==Opcodes.LSTORE && index==39)inRow=true;
                            else if(inRow && opcode==Opcodes.ALOAD && index==0){
                                localize();hits[1]++;inRow=false;
                            }
                        }
                        @Override public void visitMethodInsn(int opcode,String owner,String method,String descriptor,boolean iface){
                            super.visitMethodInsn(opcode,owner,method,descriptor,iface);
                            if(name.equals("GridItemText") && owner.equals("com/android/tools/idea/npw/project/GridItem") &&
                                method.equals("getTitle") && descriptor.equals("()Ljava/lang/String;")){
                                localize();hits[2]++;
                            }
                        }
                    };
                }
            },0);
            if(hits[0]!=1 || hits[1]!=1 || hits[2]!=1)return;
            loader.consumeClassData(CLASS,writer.toByteArray());
            Logger.getInstance(ProjectView.class).info("Localized Android project chooser");
        }catch(Exception | LinkageError e){
            Logger.getInstance(ProjectView.class).warn("Using standard project chooser",e);
        }
    }
}
