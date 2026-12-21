package local.studio.zh;

import com.intellij.openapi.diagnostic.Logger;
import com.intellij.util.lang.UrlClassLoader;
import org.jetbrains.org.objectweb.asm.*;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.Map;

/**
 * Localizes the Compose-based StartupSignInDialog ("Sign in to Android Studio") on AI-262.
 */
final class SignInDialog {
    private static final String DIALOG_CLASS = "com.google.gct.login2.ui.StartupSignInDialog";
    private static final String DIALOG_SHA = "2647e9d02ae403be00101bb549af6a6ab164f13a85ced2c250d319d498715dd8";
    private static final String SINGLETONS_CLASS = "com.google.gct.login2.ui.ComposableSingletons$StartupSignInDialogKt";
    private static final String SINGLETONS_SHA = "25582821ba5f09d67a7ca31fe2ae71b0e91b5841efdf8211c1a1d7a4caaabe64";

    private static final Map<String, String> CONCAT_TEXT = Map.of(
        "Sign in to \u0001", "登录 \u0001",
        "Sign in to your Google account to use Gemini and other Google services in \u0001.",
        "登录你的 Google 账号，以在 \u0001 中使用 Gemini 及其他 Google 服务。"
    );

    static void install(UrlClassLoader loader) {
        try {
            byte[] dialogBytes = readVerified(loader, DIALOG_CLASS, DIALOG_SHA);
            byte[] singletonsBytes = readVerified(loader, SINGLETONS_CLASS, SINGLETONS_SHA);
            if (dialogBytes == null || singletonsBytes == null) {
                return;
            }

            byte[] patchedDialog = patchDialog(dialogBytes);
            byte[] patchedSingletons = patchSingletons(singletonsBytes);
            if (patchedDialog == null || patchedSingletons == null) {
                return;
            }

            loader.consumeClassData(DIALOG_CLASS, patchedDialog);
            loader.consumeClassData(SINGLETONS_CLASS, patchedSingletons);
            Logger.getInstance(SignInDialog.class).info("Localized startup sign-in dialog");
        } catch (Exception | LinkageError e) {
            Logger.getInstance(SignInDialog.class).warn("Using standard startup sign-in dialog", e);
        }
    }

    private static byte[] readVerified(UrlClassLoader loader, String className, String expectedSha) throws Exception {
        byte[] original = loader.getResourceAsBytes(className.replace('.', '/') + ".class", false);
        if (original == null) {
            return null;
        }
        String sha = HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(original));
        return expectedSha.equals(sha) ? original : null;
    }

    private static byte[] patchDialog(byte[] original) {
        ClassReader reader = new ClassReader(original);
        ClassWriter writer = new ClassWriter(reader, 0);
        int[] hits = new int[2];
        reader.accept(new ClassVisitor(Opcodes.ASM9, writer) {
            @Override
            public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] exceptions) {
                MethodVisitor out = super.visitMethod(access, name, desc, sig, exceptions);
                if (!"StartupSignInPage".equals(name)) {
                    return out;
                }
                return new MethodVisitor(Opcodes.ASM9, out) {
                    @Override
                    public void visitInvokeDynamicInsn(String indyName, String descriptor, Handle bsm, Object... bsmArgs) {
                        if ("makeConcatWithConstants".equals(indyName) && bsmArgs.length > 0 && bsmArgs[0] instanceof String recipe) {
                            String replacement = CONCAT_TEXT.get(recipe);
                            if (replacement != null) {
                                Object[] updated = bsmArgs.clone();
                                updated[0] = replacement;
                                hits[0]++;
                                super.visitInvokeDynamicInsn(indyName, descriptor, bsm, updated);
                                return;
                            }
                        }
                        super.visitInvokeDynamicInsn(indyName, descriptor, bsm, bsmArgs);
                    }

                    @Override
                    public void visitLdcInsn(Object value) {
                        if ("Skip for now".equals(value)) {
                            value = "暂时跳过";
                            hits[1]++;
                        }
                        super.visitLdcInsn(value);
                    }
                };
            }
        }, 0);
        return (hits[0] == 2 && hits[1] == 1) ? writer.toByteArray() : null;
    }

    private static byte[] patchSingletons(byte[] original) {
        ClassReader reader = new ClassReader(original);
        ClassWriter writer = new ClassWriter(reader, 0);
        int[] hits = new int[1];
        reader.accept(new ClassVisitor(Opcodes.ASM9, writer) {
            @Override
            public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] exceptions) {
                MethodVisitor out = super.visitMethod(access, name, desc, sig, exceptions);
                return new MethodVisitor(Opcodes.ASM9, out) {
                    @Override
                    public void visitLdcInsn(Object value) {
                        if ("Sign in to your Google Account".equals(value)) {
                            value = "登录你的 Google 账号";
                            hits[0]++;
                        }
                        super.visitLdcInsn(value);
                    }
                };
            }
        }, 0);
        return hits[0] == 1 ? writer.toByteArray() : null;
    }
}
