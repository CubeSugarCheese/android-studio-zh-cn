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
 * Shared ASM bytecode patcher for LDC string constants and
 * StringConcatFactory.makeConcatWithConstants recipes.
 *
 * <p>Uses a two-tier verification model for multi-version Android Studio compatibility:
 * <ul>
 *   <li><b>Exact SHA-256 match</b>: enforces exact LDC and INDY hit counts and warns on drift.</li>
 *   <li><b>Cross-version fallback</b> (minor/major Studio updates where unrelated bytecode changed):
 *       applies verified exact-literal replacements when at least one target matches and hit counts
 *       do not exceed the audited upper bounds.</li>
 * </ul>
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
            byte[] original = loader.getResourceAsBytes(className.replace('.', '/') + ".class", false);
            if (original == null) {
                return 0;
            }
            String actualSha = sha256(original);
            boolean exactSha = expectedSha.equals(actualSha);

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

            if (exactSha) {
                if (hits[0] != expectedLdcHits || hits[1] != expectedIndyHits) {
                    LOG.warn(
                        "Unexpected patch hit count for " + className
                            + ": ldc=" + hits[0] + "/" + expectedLdcHits
                            + " indy=" + hits[1] + "/" + expectedIndyHits
                    );
                    return 0;
                }
            } else {
                boolean hasHits = hits[0] > 0 || hits[1] > 0;
                boolean withinBounds = hits[0] <= expectedLdcHits && hits[1] <= expectedIndyHits;
                if (!hasHits || !withinBounds) {
                    LOG.debug(
                        "Cross-version skip for " + className
                            + " (sha=" + actualSha.substring(0, 12)
                            + ", ldc=" + hits[0] + "/" + expectedLdcHits
                            + ", indy=" + hits[1] + "/" + expectedIndyHits + ")"
                    );
                    return 0;
                }
                LOG.debug(
                    "Cross-version patch applied to " + className
                        + " (ldc=" + hits[0] + "/" + expectedLdcHits
                        + ", indy=" + hits[1] + "/" + expectedIndyHits + ")"
                );
            }

            loader.consumeClassData(className, writer.toByteArray());
            return 1;
        } catch (Exception | LinkageError e) {
            LOG.warn("Skipping localization for " + className, e);
            return 0;
        }
    }

    public static String sha256(byte[] bytes) throws Exception {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
    }

    public static void report(Logger log, String label, int actual, int expected) {
        if (actual == expected) {
            log.info("Localized " + label);
        } else if (actual > 0) {
            log.info("Localized " + label + " (" + actual + "/" + expected + " classes matched)");
        } else {
            log.warn("No classes localized for " + label + " (0/" + expected + ")");
        }
    }
}
