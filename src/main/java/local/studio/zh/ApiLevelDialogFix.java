package local.studio.zh;

import com.intellij.openapi.diagnostic.Logger;
import com.intellij.util.lang.UrlClassLoader;
import java.util.Map;
import local.studio.zh.patch.BytecodePatcher;
import org.jetbrains.org.objectweb.asm.ClassReader;
import org.jetbrains.org.objectweb.asm.ClassVisitor;
import org.jetbrains.org.objectweb.asm.ClassWriter;
import org.jetbrains.org.objectweb.asm.MethodVisitor;
import org.jetbrains.org.objectweb.asm.Opcodes;

/**
 * Adapts ChooseApiLevelDialog ("Help me choose") and DistributionChartComponent on AI-262:
 * 1. Drops Window.setMaximumSize(JBUI.size(1100, 800)) in ChooseApiLevelDialog.<init>
 *    to avoid Wayland xdg_toplevel error 2 (invalid_size) when userScale < 1.0.
 * 2. Localizes the chart headers drawn directly via Graphics.drawString and switches
 *    the hardcoded "DroidSans" font to logical "SansSerif" for CJK glyph fallback.
 */
final class ApiLevelDialogFix {
    private static final String DIALOG_CLASS = "com.android.tools.idea.ui.ChooseApiLevelDialog";
    private static final String DIALOG_SHA = "49bcd0549f86ffff1d4e2062e1bb691866ca9b1b649c22f7f5f00358b8d91ef9";
    private static final String CHART_CLASS = "com.android.tools.idea.ui.DistributionChartComponent";
    private static final String CHART_SHA = "ade2ee4f6818b25efaf34493331f46ee1e869bddd27da2f779fe301575a312f1";
    private static final Map<String, String> CHART_TEXT = Map.of(
        "DroidSans", "SansSerif",
        "ANDROID PLATFORM", "Android 平台",
        "VERSION", "版本",
        "API LEVEL", "API 级别",
        "CUMULATIVE", "累计",
        "DISTRIBUTION", "占比",
        "Loading distribution data ...", "正在加载分布数据…"
    );

    static void install(UrlClassLoader loader) {
        patchDialog(loader);
        patchChart(loader);
    }

    private static void patchDialog(UrlClassLoader loader) {
        try {
            byte[] original = loader.getResourceAsBytes(DIALOG_CLASS.replace('.', '/') + ".class", false);
            if (original == null) {
                return;
            }
            boolean exactSha = DIALOG_SHA.equals(BytecodePatcher.sha256(original));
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
                if (exactSha) {
                    Logger.getInstance(ApiLevelDialogFix.class).warn("Unexpected ChooseApiLevelDialog hit count: " + hits[0]);
                }
                return;
            }
            loader.consumeClassData(DIALOG_CLASS, writer.toByteArray());
            Logger.getInstance(ApiLevelDialogFix.class).info("Patched ChooseApiLevelDialog maximum size for Wayland");
        } catch (Exception | LinkageError e) {
            Logger.getInstance(ApiLevelDialogFix.class).warn("Using unmodified ChooseApiLevelDialog", e);
        }
    }

    private static void patchChart(UrlClassLoader loader) {
        try {
            byte[] original = loader.getResourceAsBytes(CHART_CLASS.replace('.', '/') + ".class", false);
            if (original == null) {
                return;
            }
            boolean exactSha = CHART_SHA.equals(BytecodePatcher.sha256(original));
            ClassReader reader = new ClassReader(original);
            ClassWriter writer = new ClassWriter(reader, 0);
            int[] hits = new int[1];
            reader.accept(new ClassVisitor(Opcodes.ASM9, writer) {
                @Override
                public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] exceptions) {
                    MethodVisitor out = super.visitMethod(access, name, desc, sig, exceptions);
                    if (!"loadFonts".equals(name) && !"paintComponent".equals(name)) {
                        return out;
                    }
                    return new MethodVisitor(Opcodes.ASM9, out) {
                        @Override
                        public void visitLdcInsn(Object value) {
                            if (value instanceof String s) {
                                String replacement = CHART_TEXT.get(s);
                                if (replacement != null) {
                                    value = replacement;
                                    hits[0]++;
                                }
                            }
                            super.visitLdcInsn(value);
                        }
                    };
                }
            }, 0);
            if (exactSha ? hits[0] != 14 : (hits[0] == 0 || hits[0] > 14)) {
                return;
            }
            loader.consumeClassData(CHART_CLASS, writer.toByteArray());
            Logger.getInstance(ApiLevelDialogFix.class).info("Localized Android API distribution chart");
        } catch (Exception | LinkageError e) {
            Logger.getInstance(ApiLevelDialogFix.class).warn("Using standard API distribution chart", e);
        }
    }
}
