package local.studio.zh.patch;

import com.intellij.openapi.diagnostic.Logger;
import com.intellij.util.lang.UrlClassLoader;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.Map;
import org.jetbrains.org.objectweb.asm.ClassReader;
import org.jetbrains.org.objectweb.asm.ClassVisitor;
import org.jetbrains.org.objectweb.asm.ClassWriter;
import org.jetbrains.org.objectweb.asm.Handle;
import org.jetbrains.org.objectweb.asm.MethodVisitor;
import org.jetbrains.org.objectweb.asm.Opcodes;

/**
 * Shared SHA-256-verified ASM bytecode patcher for LDC string constants and
 * StringConcatFactory.makeConcatWithConstants recipes.
 */
public final class BytecodePatcher {
    private static final Logger LOG = Logger.getInstance(BytecodePatcher.class);

    private BytecodePatcher() {}

    public static int patch(
        UrlClassLoader loader,
        String className,
        String expectedSha,
        Map<String, String> ldcReplacements,
        int expectedLdcHits
    ) {
        return patch(loader, className, expectedSha, ldcReplacements, Map.of(), expectedLdcHits, 0);
    }

    public static int patch(
        UrlClassLoader loader,
        String className,
        String expectedSha,
        Map<String, String> ldcReplacements,
        Map<String, String> indyReplacements,
        int expectedLdcHits,
        int expectedIndyHits
    ) {
        try {
            byte[] original = readVerified(loader, className, expectedSha);
            if (original == null) {
                return 0;
            }
            ClassReader reader = new ClassReader(original);
            ClassWriter writer = new ClassWriter(reader, 0);
            int[] hits = new int[2];
            reader.accept(new ClassVisitor(Opcodes.ASM9, writer) {
                @Override
                public MethodVisitor visitMethod(
                    int access,
                    String name,
                    String desc,
                    String sig,
                    String[] exceptions
                ) {
                    MethodVisitor out = super.visitMethod(access, name, desc, sig, exceptions);
                    return new MethodVisitor(Opcodes.ASM9, out) {
                        @Override
                        public void visitLdcInsn(Object value) {
                            if (value instanceof String s) {
                                String translated = ldcReplacements.get(s);
                                if (translated != null) {
                                    value = translated;
                                    hits[0]++;
                                }
                            }
                            super.visitLdcInsn(value);
                        }

                        @Override
                        public void visitInvokeDynamicInsn(
                            String indyName,
                            String descriptor,
                            Handle bsm,
                            Object... bsmArgs
                        ) {
                            if ("makeConcatWithConstants".equals(indyName)
                                && bsmArgs.length > 0
                                && bsmArgs[0] instanceof String recipe) {
                                String translated = indyReplacements.get(recipe);
                                if (translated != null) {
                                    Object[] updated = bsmArgs.clone();
                                    updated[0] = translated;
                                    hits[1]++;
                                    super.visitInvokeDynamicInsn(indyName, descriptor, bsm, updated);
                                    return;
                                }
                            }
                            super.visitInvokeDynamicInsn(indyName, descriptor, bsm, bsmArgs);
                        }
                    };
                }
            }, 0);
            if (hits[0] != expectedLdcHits || hits[1] != expectedIndyHits) {
                LOG.warn(
                    "Unexpected patch hit count for " + className
                        + ": ldc=" + hits[0] + "/" + expectedLdcHits
                        + " indy=" + hits[1] + "/" + expectedIndyHits
                );
                return 0;
            }
            loader.consumeClassData(className, writer.toByteArray());
            return 1;
        } catch (Exception | LinkageError e) {
            LOG.warn("Skipping localization for " + className, e);
            return 0;
        }
    }

    public static void report(Logger log, String label, int actual, int expected) {
        if (actual == expected) {
            log.info("Localized " + label);
        } else {
            log.warn("Partial localization for " + label + ": " + actual + "/" + expected + " classes");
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
}
