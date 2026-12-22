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
        count += patchEmptyStatePanel(
            loader,
            "com.android.tools.idea.streaming.core.EmptyStatePanel",
            "7cfd3414e7db3f07c72abfff1d52c8e2cdbef78a658ac1161a3f6ccf4459f411"
        );
        count += patchLdc(
            loader,
            "com.android.tools.idea.flags.ExperimentalSettingsConfigurable",
            "5b09106c31aa7e1fa80a9e2893ffbe90a0a261f0b4d574d3df3889981997df18",
            Map.of(
                "Experimental", "实验性功能",
                "Android (Experimental)", "Android（实验性）",
                "<html><b>Note:</b> These settings are for features that are considered <b>experimental</b>.</html>",
                "<html><b>注意：</b>以下设置对应仍处于<b>实验性</b>阶段的功能。</html>",
                "Restart", "重启",
                "Shutdown", "关闭",
                "Android Studio must be restarted for changes to take effect.", "必须重启 Android Studio 才能使更改生效。",
                "Restart Required", "需要重启",
                "Cancel", "取消"
            ),
            8
        );
        count += patchLdc(
            loader,
            "com.android.tools.idea.gradle.project.GradleExperimentalSettingsConfigurable",
            "f2dba50740eb0e756856869f78dc4489561d05d5b6b3f7a0ba8d564dabc74148",
            Map.of(
                "Enable support for multi-variant Javadocs and Sources", "启用多变体 Javadoc 和源码支持",
                "Configure all Gradle tasks during Gradle Sync (this can make Gradle Sync slower)", "在 Gradle 同步期间配置所有 Gradle 任务（可能会导致 Gradle 同步变慢）",
                "Enable parallel Gradle Sync", "启用并行 Gradle 同步",
                "Optimize build for target device API level only", "仅针对目标设备 API 级别优化构建",
                "Derive runtime classpaths for libraries from application modules", "从应用模块推导库的运行时类路径",
                "Show Android Gradle plugin version dropdown in the New Project Wizard", "在新建项目向导中显示 Android Gradle 插件版本下拉框"
            ),
            6
        );
        count += patchLdc(
            loader,
            "com.android.tools.idea.projectsystem.gradle.GradleTaskEmptyContributor",
            "2cbc3312b9e05c8c509868b56080a82cf06250c7de8d5c39f7f1b224be3ec18b",
            Map.of(
                "\n      Only test tasks are configured during Gradle Sync. Configuring all tasks can impact Gradle Sync performance on large projects.\n    ",
                "\n      Gradle 同步期间仅配置了测试任务。配置所有任务可能会影响大型项目的 Gradle 同步性能。\n    ",
                "Show experimental settings...", "显示实验性设置…",
                "<html><a href='change.experimental.settings'>Task list not built...<a></html>",
                "<html><a href='change.experimental.settings'>任务列表尚未构建…</a></html>"
            ),
            3
        );
        count += patchLdc(
            loader,
            "com.android.tools.studio.labs.StudioLabsSettingsConfigurable",
            "c568d41d38a26764ce900da444a483f89a9badda02214d0f85d31987d65ee10a",
            Map.of(
                "Studio Labs", "Studio 实验室",
                "Opt in to Studio Labs to get early access to experimental features.", "加入 Studio 实验室以抢先体验实验性功能。"
            ),
            2
        );
        count += patchLdc(
            loader,
            "com.android.tools.studio.labs.StudioLabsFeaturePanelUi",
            "289e16c870ea4714db7da9955d9b577ca12d9226da460bf2b62ea5e85b8266f2",
            Map.of(
                "Enable", "启用",
                "Disable", "停用"
            ),
            2
        );
        count += patchLdc(
            loader,
            "com.android.tools.studio.labs.StudioLabsSettingsConfigurable$Companion",
            "2a974d5d34a9cc762f8f20f5bb431486d491250a1f661405fc8f7b612f90e736",
            Map.of(
                "Use the vision and reasoning capabilities of AI to convert natural language instructions into automated tests.\n\nAn IDE restart is required for this change to take effect.",
                "利用 AI 的视觉与推理能力，将自然语言指令转换为自动化测试。\n\n此更改需要重启 IDE 才能生效。",
                "(Test only) Prompt Library", "（仅测试）提示词库",
                "Allows to store frequently used prompts for quick access. Optionally share prompts with other people working on a same project.",
                "允许保存常用提示词以便快速访问，并可选择与同一项目的协作者共享提示词。",
                "Prompt Library settings", "提示词库设置"
            ),
            4
        );
        if (count == 18) {
            Logger.getInstance(EditorUi.class).info("Localized editor sync banners and What's New tab");
        }
    }

    static void installDirectAccess(UrlClassLoader loader) {
        int count = 0;
        count += patchDirectAccessSelectProject(
            loader,
            "com.google.gct.directaccess.ui.actions.SelectProjectAction",
            "126def28b197f32cfca23b7ea4ae2a01365090aecceb81bf3899112be0d12973"
        );
        count += patchLdc(
            loader,
            "com.google.gct.directaccess.provisioner.DirectAccessDeviceProvisionerPlugin$createDeviceTemplateAction$1",
            "0ef09115dd1862423061d70a6500e234dac7261fdab7ea4f33cf185e75526338",
            Map.of("Select Remote Devices", "选择远程设备"),
            1
        );
        if (count == 2) {
            Logger.getInstance(EditorUi.class).info("Localized Device Streaming actions");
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

    private static int patchEmptyStatePanel(UrlClassLoader loader, String className, String expectedSha) {
        try {
            byte[] original = readVerified(loader, className, expectedSha);
            if (original == null) {
                return 0;
            }
            Map<String, String> concats = Map.of(
                "To launch a&nbsp;virtual device, click \u0001 and select the device from the list, or use the&nbsp;<font color = \u0001><a href='DeviceManager'>Device&nbsp;Manager</a></font>.",
                "要启动虚拟设备，请点击 \u0001 并从列表中选择设备，或使用 <font color = \u0001><a href='DeviceManager'>设备管理器</a></font>。",
                "To launch a&nbsp;virtual device, click \u0001 and select a virtual device, or select the&nbsp;<b>Launch in the&nbsp;Running&nbsp;Devices tool window</b> option in&nbsp;the&nbsp;<font color = \u0001><a href='EmulatorSettings'>Emulator&nbsp;settings</a></font> and use the&nbsp;<font color = \u0001><a href='DeviceManager'>Device&nbsp;Manager</a></font>.",
                "要启动虚拟设备，请点击 \u0001 并选择虚拟设备，或在 <font color = \u0001><a href='EmulatorSettings'>模拟器设置</a></font> 中勾选<b>在“正在运行的设备”工具窗口中启动</b>，然后使用 <font color = \u0001><a href='DeviceManager'>设备管理器</a></font>。",
                "To mirror a&nbsp;physical device, connect it via USB cable or over WiFi, click \u0001 and select the&nbsp;device from the&nbsp;list. You may also select the&nbsp;<b>Activate mirroring when a&nbsp;new physical device is connected</b> option in&nbsp;the&nbsp;<font color = \u0001><a href='DeviceMirroringSettings'>Device&nbsp;Mirroring&nbsp;settings</a></font>.",
                "要镜像实体设备，请通过 USB 数据线或 Wi-Fi 连接设备，点击 \u0001 并从列表中选择设备。也可以在 <font color = \u0001><a href='DeviceMirroringSettings'>设备镜像设置</a></font> 中勾选<b>连接新的实体设备时启用镜像</b>。"
            );
            String plainMirror = "To mirror a&nbsp;physical device, connect it via USB cable or over WiFi.";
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
                            if (plainMirror.equals(value)) {
                                value = "要镜像实体设备，请通过 USB 数据线或 Wi-Fi 连接设备。";
                                hits[0]++;
                            }
                            super.visitLdcInsn(value);
                        }

                        @Override
                        public void visitInvokeDynamicInsn(String indyName, String descriptor, Handle bsm, Object... bsmArgs) {
                            if ("makeConcatWithConstants".equals(indyName) && bsmArgs.length > 0 && bsmArgs[0] instanceof String recipe) {
                                String translated = concats.get(recipe);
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
            if (hits[0] != 1 || hits[1] != 3) {
                return 0;
            }
            loader.consumeClassData(className, writer.toByteArray());
            return 1;
        } catch (Exception | LinkageError e) {
            Logger.getInstance(EditorUi.class).warn("Skipping localization for " + className, e);
            return 0;
        }
    }

    private static int patchDirectAccessSelectProject(UrlClassLoader loader, String className, String expectedSha) {
        try {
            byte[] original = readVerified(loader, className, expectedSha);
            if (original == null) {
                return 0;
            }
            Map<String, String> labels = Map.of(
                "Configure Device Streaming Project", "配置设备串流项目",
                "Device Streaming is no longer compatible with this version of Android Studio.", "设备串流不再兼容当前版本的 Android Studio。",
                "Firebase Device Streaming is no longer compatible with this version of Android Studio.", "Firebase 设备串流不再兼容当前版本的 Android Studio。",
                "Unsupported version: update required", "版本不受支持：需要更新"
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
                            if ("makeConcatWithConstants".equals(indyName) && bsmArgs.length > 0
                                    && "Open the Device Streaming dialog to select \u0001 project and devices".equals(bsmArgs[0])) {
                                Object[] updated = bsmArgs.clone();
                                updated[0] = "打开设备串流对话框以选择 \u0001 项目和设备";
                                hits[1]++;
                                super.visitInvokeDynamicInsn(indyName, descriptor, bsm, updated);
                                return;
                            }
                            super.visitInvokeDynamicInsn(indyName, descriptor, bsm, bsmArgs);
                        }
                    };
                }
            }, 0);
            if (hits[0] != 4 || hits[1] != 1) {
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
