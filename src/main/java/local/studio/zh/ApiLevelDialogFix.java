package local.studio.zh;

import com.intellij.openapi.diagnostic.Logger;
import com.intellij.util.lang.UrlClassLoader;
import org.jetbrains.org.objectweb.asm.*;
import java.security.MessageDigest;
import java.util.HexFormat;

/**
 * Workaround for Wayland xdg_toplevel error 2 (invalid_size) when opening
 * ChooseApiLevelDialog ("Help me choose") at userScale < 1.0 under JBR WLToolkit.
 *
 * ChooseApiLevelDialog.<init> calls window.setMaximumSize(JBUI.size(1100, 800))
 * while its UI Designer layout uses unscaled minimum widths (500px + 50px + chart),
 * producing min_width > max_width at fractional scaling (e.g. userScale = 0.75).
 * Dropping that Window.setMaximumSize call leaves the max size unconstrained.
 */
final class ApiLevelDialogFix {
    private static final String CLASS = "com.android.tools.idea.ui.ChooseApiLevelDialog";
    private static final String SUPPORTED = "49bcd0549f86ffff1d4e2062e1bb691866ca9b1b649c22f7f5f00358b8d91ef9";

    static void install(UrlClassLoader loader) {
        try {
            byte[] original = loader.getResourceAsBytes(CLASS.replace('.', '/') + ".class", false);
            if (original == null || !SUPPORTED.equals(HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(original)))) {
                return;
            }
            ClassReader reader = new ClassReader(original);
            ClassWriter writer = new ClassWriter(reader, 0);
            int[] hits = new int[1];
            reader.accept(new ClassVisitor(Opcodes.ASM9, writer) {
                @Override
                public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] exceptions) {
                    MethodVisitor out = super.visitMethod(access, name, desc, sig, exceptions);
                    if (!"<init>".equals(name)) {
                        return out;
                    }
                    return new MethodVisitor(Opcodes.ASM9, out) {
                        @Override
                        public void visitMethodInsn(int opcode, String owner, String method, String descriptor, boolean iface) {
                            if (opcode == Opcodes.INVOKEVIRTUAL
                                    && "java/awt/Window".equals(owner)
                                    && "setMaximumSize".equals(method)
                                    && "(Ljava/awt/Dimension;)V".equals(descriptor)) {
                                super.visitInsn(Opcodes.POP);
                                super.visitInsn(Opcodes.POP);
                                hits[0]++;
                                return;
                            }
                            super.visitMethodInsn(opcode, owner, method, descriptor, iface);
                        }
                    };
                }
            }, 0);
            if (hits[0] != 1) {
                return;
            }
            loader.consumeClassData(CLASS, writer.toByteArray());
            Logger.getInstance(ApiLevelDialogFix.class).info("Patched ChooseApiLevelDialog maximum size for Wayland");
        } catch (Exception | LinkageError e) {
            Logger.getInstance(ApiLevelDialogFix.class).warn("Using unmodified ChooseApiLevelDialog", e);
        }
    }
}
