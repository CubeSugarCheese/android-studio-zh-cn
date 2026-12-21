package local.studio.zh;

import com.intellij.openapi.diagnostic.Logger;
import com.intellij.util.lang.UrlClassLoader;
import org.jetbrains.org.objectweb.asm.*;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.Map;

/**
 * Localizes hardcoded editor notification banners (Gradle project sync status)
 * and the "What's New" editor tab/action on AI-262.
 */
final class EditorUi {
    private static final String SYNC_PREFIX = "com.android.tools.idea.gradle.notification.ProjectSyncStatusNotificationProvider$";
    private static final String WHATS_NEW_PREFIX = "com.android.tools.idea.whatsnew.assistant.v2.ui.";

    static void install(UrlClassLoader loader) {
        int count = 0;
        count += patchLdc(
            loader,
            SYNC_PREFIX + "NotificationPanel$Type$3",
            "34f998fa62dca193a67c5bf4232ff15e35eb7579e6a5db20c4694c5bcc7c7606",
            Map.of("Gradle project sync in progress...", "正在同步 Gradle 项目…"),
            1
        );
        count += patchLdc(
            loader,
            SYNC_PREFIX + "NotificationPanel$Type$4",
            "ccb56626301652c7911506442130c358772f210b65b1e34ed73f43a97b11ec6c",
            Map.of(
                "Gradle project sync failed. Basic functionality (e.g. editing, debugging) will not work properly.",
                "Gradle 项目同步失败。基本功能（例如编辑、调试）将无法正常工作。"
            ),
            1
        );
        count += patchLdc(
            loader,
            SYNC_PREFIX + "NotificationPanel$Type$5",
            "c1e714bb6d80533fb2230b169e7c099178fdeeacdc643632eea6b5a529d5a536",
            Map.of(
                "Gradle JDK configuration has changed. A project sync may be necessary for the IDE to apply those changes.",
                "Gradle JDK 配置已更改。可能需要同步项目，IDE 才能应用这些更改。",
                "Gradle files have changed since last project sync. A project sync may be necessary for the IDE to work properly.",
                "自上次项目同步以来，Gradle 文件已发生更改。可能需要同步项目，IDE 才能正常工作。"
            ),
            2
        );
        count += patchLdc(
            loader,
            SYNC_PREFIX + "ProjectStructureNotificationPanel",
            "1115c315e9637b871d71e6610aac8086565ee3e21c9136beb921a28f2e8ac154",
            Map.of(
                "You can use the Project Structure dialog to view and edit your project configuration",
                "你可以使用“项目结构”对话框查看和编辑项目配置",
                "Open", "打开",
                "Hide notification", "隐藏通知"
            ),
            3
        );
        count += patchLdc(
            loader,
            SYNC_PREFIX + "StaleGradleModelNotificationPanel",
            "82944ea4dac469c5205efa2a59d0767423dd0fe864df523834a780e09f40183b",
            Map.of(
                "Sync Now", "立即同步",
                "Ignore these changes", "忽略这些更改"
            ),
            2
        );
        count += patchSyncProblem(
            loader,
            SYNC_PREFIX + "SyncProblemNotificationPanel",
            "385299fddd16e45e425b9ad1d1d5bcdb2f1a07db928db475db271cbc180ef3a9"
        );
        count += patchLdc(
            loader,
            WHATS_NEW_PREFIX + "WhatsNewVirtualFileImpl",
            "294196c78dd5fdccd758684446e33686a60277e4659890cb7352fd4679e8a7d7",
            Map.of("What's New", "新增功能"),
            1
        );
        count += patchLdc(
            loader,
            WHATS_NEW_PREFIX + "WhatsNewEditor",
            "9086c0d5327f907397ae394e84e4fa1d5545d88a898f146e136c3a556082f40f",
            Map.of("What's New", "新增功能"),
            1
        );
        count += patchLdc(
            loader,
            WHATS_NEW_PREFIX + "WhatsNewEditorAction",
            "dcee868ff36696fc5b564d3d446d6b6e96c338b2b13401a03c161dba416ccf94",
            Map.of("What's New in Android Studio", "Android Studio 新增功能"),
            1
        );
        count += patchLdc(
            loader,
            "com.android.build.output.LongDownloadsNotifier",
            "9bea8b7f0f58f25687d86b327b226da84ef0302aa387c668a77ed1e35f23d697",
            Map.of("Sync is taking a significant amount of time to download dependencies.", "同步下载依赖耗时较长。"),
            1
        );
        count += patchLdc(
            loader,
            "com.android.build.output.LongDownloadsNotifier$notifyIfTimeElapsed$1$1",
            "90fbe677dd5f991e1288bb499794cafc89975d98faa22e04fcad9c3271bcf6ce",
            Map.of("Open Sync tool window for details", "打开“同步”工具窗口查看详情"),
            1
        );
        if (count == 11) {
            Logger.getInstance(EditorUi.class).info("Localized editor sync banners and What's New tab");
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

    private static int patchLdc(UrlClassLoader loader, String className, String expectedSha, Map<String, String> replacements, int expectedHits) {
        try {
            byte[] original = readVerified(loader, className, expectedSha);
            if (original == null) {
                return 0;
            }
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
                            if (value instanceof String s) {
                                String translated = replacements.get(s);
                                if (translated != null) {
                                    value = translated;
                                    hits[0]++;
                                }
                            }
                            super.visitLdcInsn(value);
                        }
                    };
                }
            }, 0);
            if (hits[0] != expectedHits) {
                return 0;
            }
            loader.consumeClassData(className, writer.toByteArray());
            return 1;
        } catch (Exception | LinkageError e) {
            Logger.getInstance(EditorUi.class).warn("Skipping localization for " + className, e);
            return 0;
        }
    }

    private static int patchSyncProblem(UrlClassLoader loader, String className, String expectedSha) {
        try {
            byte[] original = readVerified(loader, className, expectedSha);
            if (original == null) {
                return 0;
            }
            Map<String, String> labels = Map.of(
                "Try Again", "重试",
                "Open 'Build' View", "打开“构建”视图"
            );
            ClassReader reader = new ClassReader(original);
            ClassWriter writer = new ClassWriter(reader, 0);
            int[] hits = new int[2];
            reader.accept(new ClassVisitor(Opcodes.ASM9, writer) {
                @Override
                public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] exceptions) {
                    MethodVisitor out = super.visitMethod(access, name, desc, sig, exceptions);
                    return new MethodVisitor(Opcodes.ASM9, out) {
                        @Override
                        public void visitLdcInsn(Object value) {
                            if (value instanceof String s) {
                                String translated = labels.get(s);
                                if (translated != null) {
                                    value = translated;
                                    hits[0]++;
                                }
                            }
                            super.visitLdcInsn(value);
                        }

                        @Override
                        public void visitInvokeDynamicInsn(String indyName, String descriptor, Handle bsm, Object... bsmArgs) {
                            if ("makeConcatWithConstants".equals(indyName) && bsmArgs.length > 0 && "Show Log in \u0001".equals(bsmArgs[0])) {
                                Object[] updated = bsmArgs.clone();
                                updated[0] = "在 \u0001 中显示日志";
                                hits[1]++;
                                super.visitInvokeDynamicInsn(indyName, descriptor, bsm, updated);
                                return;
                            }
                            super.visitInvokeDynamicInsn(indyName, descriptor, bsm, bsmArgs);
                        }
                    };
                }
            }, 0);
            if (hits[0] != 2 || hits[1] != 1) {
                return 0;
            }
            loader.consumeClassData(className, writer.toByteArray());
            return 1;
        } catch (Exception | LinkageError e) {
            Logger.getInstance(EditorUi.class).warn("Skipping localization for " + className, e);
            return 0;
        }
    }
}
