package local.studio.zh.patch;

import com.intellij.openapi.diagnostic.Logger;
import com.intellij.util.lang.UrlClassLoader;
import java.util.Map;
import org.jetbrains.org.objectweb.asm.ClassReader;
import org.jetbrains.org.objectweb.asm.ClassVisitor;
import org.jetbrains.org.objectweb.asm.ClassWriter;
import org.jetbrains.org.objectweb.asm.Label;
import org.jetbrains.org.objectweb.asm.MethodVisitor;
import org.jetbrains.org.objectweb.asm.Opcodes;
import org.jetbrains.org.objectweb.asm.Type;

/** Localizes Firebase onboarding and Crashlytics insights UI. */
public final class FirebasePatch {
    private static final Logger LOG = Logger.getInstance(FirebasePatch.class);

    private FirebasePatch() {}

    public static void install(UrlClassLoader loader) {
        int count = 0;
        count += BytecodePatcher.patch(
            loader,
            "com.google.services.firebase.FirebaseLoginFeature$onboardingWizardEntry$1",
            "e59f4784eec9acfd9557689e15452c4392d36565970891b16e2e2f763b18c66e",
            Map.of(
                "<b>Firebase:</b> Enable Android Device Streaming", "<b>Firebase：</b>启用 Android 设备串流",
                "Firebase:", "Firebase：",
                " Enable Android Device Streaming", " 启用 Android 设备串流"
            ),
            Map.of(
                "Enable Android Device Streaming, powered by Firebase, to start accessing real Android devices to test your app—at no cost. Firebase also provides additional services you can access directly from the IDE, such as Crashlytics crash reporting.\u0001",
                "启用由 Firebase 提供支持的 Android 设备串流，即可免费访问真实 Android 设备来测试你的应用。Firebase 还提供可直接从 IDE 访问的其他服务，例如 Crashlytics 崩溃报告。\u0001"
            ),
            3, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.services.firebase.insights.ui.CrashlyticsTabProvider",
            "39e0f32a1be85002126a1a91b6483a809b9e7923170eba3b6fa246a2c4bb86b1",
            Map.of(
                "See real-world app quality insights here", "在此查看真实世界的应用质量洞察",
                "Authorize", "授权",
                " Android Studio to connect to your Firebase Account", " Android Studio 连接到你的 Firebase 账号",
                "Log in", "登录",
                " to Android Studio to connect to your Firebase Account", " Android Studio 以连接到你的 Firebase 账号",
                "More Info", "更多信息",
                "Could not detect Firebase apps due to Gradle Sync failure at startup", "由于启动时 Gradle 同步失败，无法检测到 Firebase 应用",
                "Please fix the error and re-sync to view Crashlytics", "请修复错误并重新同步以查看 Crashlytics"
            ),
            Map.of(),
            8, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.services.firebase.insights.ui.CrashlyticsTabProvider$placeholderContent$1",
            "8573b48f23d17ec572e764d14bc61cdab714b8ec9adf4f153de3de1f64a9b71b",
            Map.of(
                "Waiting for initial sync...", "正在等待初始同步…"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.services.firebase.insights.ui.CrashlyticsContentPanel",
            "c9385ede9e2096dc3859894c004e3077c13e86bb1a248c2da496850e07188443",
            Map.of(
                "Not connected", "未连接",
                "This module is not connected to a Firebase project.", "此模块尚未连接到 Firebase 项目。",
                "To see data, ", "要查看数据，请",
                "get started with Firebase.", "开始使用 Firebase。"
            ),
            Map.of(),
            4, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.services.firebase.insights.ui.CrashlyticsEventDetailsPanel",
            "6f526690e975f1d767bae9a6c62ac543d49abd5e85c0d343296fc0dbb8a3f3db",
            Map.of(
                "Event ID", "事件 ID",
                "View on Firebase", "在 Firebase 中查看",
                "Affected Device", "受影响的设备",
                "Affected API Level", "受影响的 API 级别",
                "Event Timestamp", "事件时间戳",
                "Failed to get event details.", "无法获取事件详情。",
                "Stack trace", "堆栈跟踪",
                "Keys", "键",
                "Logs", "日志"
            ),
            Map.of(
                "Event \u0001", "事件 \u0001"
            ),
            9, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.services.firebase.insights.ui.CrashlyticsIssueDetailsPanel",
            "ba3df30b1ad7e4f502d78f821ec7526e66012aa51475ff9a11e8592bfc48cc5a",
            Map.of(
                "Versions affected", "受影响的版本",
                "Select an issue.", "选择一个问题。",
                "Select an issue to view the stacktrace.", "选择一个问题以查看堆栈跟踪。"
            ),
            Map.of(
                "<html>Versions affected: \u0001</html>", "<html>受影响的版本：\u0001</html>"
            ),
            3, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.services.firebase.insights.ui.CrashlyticsNotesView",
            "0db4db7701470659787126ad80161a0cfbbecebc3f9a75814f23338d0069ec65",
            Map.of(
                "Select an issue", "选择一个问题",
                "Select an issue to view the notes.", "选择一个问题以查看备注。",
                "Loading", "正在加载"
            ),
            Map.of(),
            3, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.services.firebase.insights.ui.CrashlyticsNotesView$5$2",
            "310fd7baaebca822575b0f72cb2dd75625a749a34c06c4910fec182fdacc7038",
            Map.of(
                "No notes", "暂无备注",
                "You can create one above.", "你可以在上方创建一条备注。",
                "Request failed", "请求失败"
            ),
            Map.of(),
            3, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.services.firebase.insights.ui.CrashlyticsNotesView$DetailedNotesTableView",
            "d9f95891e97490dc78595633b500da813929ed9a4ec897915ad2e39047d4783f",
            Map.of(
                "No notes", "暂无备注",
                "You can create one above.", "你可以在上方创建一条备注。"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.services.firebase.insights.ui.NotesToolWindow",
            "866db1af48af5f1929a0c4f19afd3db5fd355db94bbd48c8700b4462f75949fa",
            Map.of(
                "Notes", "备注"
            ),
            Map.of(),
            1, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.services.firebase.insights.ui.IssueDetailTable",
            "7f4a5e7a7d7baa315412b2139f27a59143ec8efbe5cae34e2a4b142839cc4581",
            Map.of(
                "No data available.", "暂无可用数据。",
                "Copy", "复制"
            ),
            Map.of(),
            2, 0
        );
        count += patchTutorialBundleStream(loader);
        BytecodePatcher.report(LOG, "Firebase onboarding and Crashlytics insights UI", count, 12);
    }

    private static int patchTutorialBundleStream(UrlClassLoader loader) {
        String className = "com.google.services.firebase.FirebaseTutorialBundleCacheManager";
        try {
            byte[] original = loader.getResourceAsBytes(className.replace('.', '/') + ".class", false);
            if (original == null) {
                return 0;
            }
            ClassReader reader = new ClassReader(original);
            ClassWriter writer = new ClassWriter(reader, ClassWriter.COMPUTE_FRAMES) {
                @Override
                protected ClassLoader getClassLoader() {
                    return loader;
                }
            };
            int[] hits = new int[1];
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
                    if (!"getTutorialStream".equals(name) || !"()Ljava/io/InputStream;".equals(desc)) {
                        return out;
                    }
                    hits[0]++;
                    return new MethodVisitor(Opcodes.ASM9, out) {
                        @Override
                        public void visitCode() {
                            super.visitCode();
                            Label fallback = new Label();
                            super.visitLdcInsn(Type.getObjectType(className.replace('.', '/')));
                            super.visitLdcInsn("/firebase_tutorial_bundle_zh.xml");
                            super.visitMethodInsn(
                                Opcodes.INVOKEVIRTUAL,
                                "java/lang/Class",
                                "getResourceAsStream",
                                "(Ljava/lang/String;)Ljava/io/InputStream;",
                                false
                            );
                            super.visitInsn(Opcodes.DUP);
                            super.visitJumpInsn(Opcodes.IFNULL, fallback);
                            super.visitInsn(Opcodes.ARETURN);
                            super.visitLabel(fallback);
                            super.visitInsn(Opcodes.POP);
                        }
                    };
                }
            }, 0);
            if (hits[0] != 1) {
                return 0;
            }
            loader.consumeClassData(className, writer.toByteArray());
            return 1;
        } catch (Exception | LinkageError e) {
            LOG.warn("Skipping Firebase tutorial bundle localization", e);
            return 0;
        }
    }
}
