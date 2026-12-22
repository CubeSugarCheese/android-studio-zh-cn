package local.studio.zh.patch;

import com.intellij.openapi.diagnostic.Logger;
import com.intellij.util.lang.UrlClassLoader;
import java.util.Map;

/** Localizes Gemini actions, settings, agent tools, and Compose UI. */
public final class GeminiPatch {
    private static final Logger LOG = Logger.getInstance(GeminiPatch.class);

    private GeminiPatch() {}

    public static void install(UrlClassLoader loader) {
        int count = 0;
        count += BytecodePatcher.patch(
            loader,
            "com.android.studio.ml.analysis.ResumeMigrationAction",
            "481e8a9f0d252db7b11f689ebc755fe73215645d3e7fc2899e260c6ca0a87fd1",
            Map.of(
                "Resume Migration", "恢复迁移",
                "Instantly loads the migration agent configured for resumption from disk artifacts.",
                "立即加载已配置为从磁盘工件恢复的迁移智能体。"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.studio.ml.bot.permissions.PermissionSettingsUi",
            "36bd943ab0e41b1a22b2d58aa3683087128422e76e17ee3ff87c93d8dab001d9",
            Map.ofEntries(
                Map.entry("Always allowed files and folders", "始终允许的文件和文件夹"),
                Map.entry("Blocked folders", "已阻止的文件夹"),
                Map.entry("Always allowed URLs", "始终允许的 URL"),
                Map.entry("Blocked URLs", "已阻止的 URL"),
                Map.entry("Always allowed shell commands", "始终允许的 Shell 命令"),
                Map.entry("Blocked shell commands", "已阻止的 Shell 命令"),
                Map.entry("Allowed tools", "允许的工具"),
                Map.entry("Strict", "严格"),
                Map.entry("Supervised", "受监督"),
                Map.entry("Unrestricted", "无限制"),
                Map.entry("<html><i>Locked by administrator</i></html>", "<html><i>已由管理员锁定</i></html>"),
                Map.entry("Mode:", "模式："),
                Map.entry("Used in new conversations", "用于新对话"),
                Map.entry("Customize...", "自定义…"),
                Map.entry(
                    "<html>Safe commands and operations are automatically performed; for accessing URLs or files outside the project you will be asked and you can approve individually or permanently additional locations.</html>",
                    "<html>安全命令和操作将自动执行；访问 URL 或项目外部文件时会询问你，你可以单次或永久批准其他位置。</html>"
                ),
                Map.entry(
                    "<html>The agent is generally allowed to perform actions. But we'll use a separate supervisor agent to evaluate whether each new command is safe or should be reviewed by the user.</html>",
                    "<html>通常允许智能体执行操作，但会使用独立的监督智能体评估每条新命令是否安全，或是否需要用户审阅。</html>"
                ),
                Map.entry(
                    "<html>No permissions are checked. Only do this on machines without sensitive data or resources.</html>",
                    "<html>不检查任何权限。请仅在不含敏感数据或资源的机器上启用此模式。</html>"
                ),
                Map.entry("Always allow", "始终允许"),
                Map.entry("Ask every time", "每次询问"),
                Map.entry("Don't allow", "不允许"),
                Map.entry("Locked by administrator", "已由管理员锁定")
            ),
            Map.of(),
            22, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.studio.ml.bot.sandbox.ShellSandboxSettingsUi",
            "dcd12e482beb06a9776877b6dfa2f75f9104e098ef993708c515b828ecfe8198",
            Map.of(
                "Sandbox Launch Command", "沙箱启动命令",
                "Close", "关闭",
                "Save edits", "保存编辑",
                "Save edits as Custom Command", "将编辑保存为自定义命令",
                "Error", "错误",
                " (Not available on this operating system)", "（当前操作系统不支持）",
                "Show Command...", "显示命令…",
                "Sandbox", "沙箱"
            ),
            Map.of(),
            13, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.studio.ml.GeminiLoginFeature$onboardingWizardEntry$1",
            "7d458f0bb45ee65da2d6af54f64ba6ea42dbc301ec218dde45fa3a7a827188f0",
            Map.of(
                "<b>Gemini in Android Studio:</b> Enable AI-based developer assistance", "<b>Android Studio 中的 Gemini：</b>启用基于 AI 的开发辅助",
                "Gemini in Android Studio:", "Android Studio 中的 Gemini：",
                " Enable AI-based developer assistance", " 启用基于 AI 的开发辅助",
                "Gemini in Android Studio is your coding companion for Android development. It's powered by artificial intelligence and can understand natural language. It helps you be more productive by answering your Android development queries. Gemini can help Android developers generate code, find relevant resources, learn best practices, and save time.",
                "Android Studio 中的 Gemini 是你的 Android 开发编程伙伴，由人工智能驱动，能够理解自然语言，通过解答 Android 开发问题帮助你提升效率，协助生成代码、查找相关资源、学习最佳实践并节省时间。"
            ),
            Map.of(),
            4, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.studio.ml.gradle.updatedeps.DependencyUpdateDialog",
            "e0e9799a45cd8ee873da859b5a0353b3a8e2e6e6b00d67affdc486fe2bb40fb2",
            Map.of(
                "Update Dependencies", "更新依赖项",
                "Start Update", "开始更新"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.studio.ml.bot.ui.compose.timeline.messages.ExpandableWarningsListKt",
            "09493bb2218107dd07e476250b0700a348591bbc704b8033a59c16b39e8ea730",
            Map.of(
                "Fixed", "已修复",
                "Error", "错误",
                "Warning", "警告",
                "Still present", "仍存在",
                "Fixed: ", "已修复：",
                "New error: ", "新增错误：",
                "New warning: ", "新增警告：",
                "Still present: ", "仍存在：",
                "Checked", "已检查",
                "Note", "注意"
            ),
            Map.of(
                "\u0001Line \u0001: \u0001", "\u0001第 \u0001 行：\u0001",
                "Line \u0001: \u0001", "第 \u0001 行：\u0001",
                "Fixed line \u0001: \u0001", "已修复第 \u0001 行：\u0001",
                "Fixed: \u0001", "已修复：\u0001",
                "Still present on line \u0001: \u0001", "第 \u0001 行仍存在：\u0001",
                "Still present: \u0001", "仍存在：\u0001"
            ),
            14, 6
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.studio.ml.bot.ui.compose.timeline.agent.experimental.changesdrawer.AgentChangesDrawerKt$HeaderRow$1$1",
            "18fb19b465459f9e0adc696b605f7e368e6461f83abd0ac7bf7cb97aac23d22c",
            Map.of("Changes (", "更改（"),
            Map.of(
                "\u0001 artifact", "\u0001 个工件",
                "\u0001 file", "\u0001 个文件"
            ),
            1, 2
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.studio.ml.bot.permissions.CustomizeSupervisedModeDialog",
            "ca4c0aaaca81d5da1ecfe0789ee6e3da103e19a2e415838314d0a1cb8a71bf93",
            Map.of(
                "<html>These instructions are provided to the supervisor in addition to the standard system prompt. Use them to describe actions that should receive extra scrutiny.<br><br>For example: \"Never approve altering commits unless I specifically asked for it.\"</html>",
                "<html>这些指令会在标准系统提示之外额外提供给监督者。可用它们来描述需要重点审查的操作。<br><br>例如：“除非我明确要求，否则绝不批准修改提交记录。”</html>",
                "Custom instructions", "自定义指令",
                "Customize Supervised Mode", "自定义监督模式",
                "System prompt preview", "系统提示预览"
            ),
            Map.of(),
            4, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.studio.ml.backends.local.gemma.GemmaModelProviderInfoPanel",
            "7bad338c1642e768ea83e366c1b842e7d9f09f849aa537d5c78fc66b4b8ae58d",
            Map.ofEntries(
                Map.entry("Warning", "警告"),
                Map.entry("Delete Model", "删除模型"),
                Map.entry("Download", "下载"),
                Map.entry("Cancel", "取消"),
                Map.entry("Update", "更新"),
                Map.entry("Delete", "删除"),
                Map.entry("Name", "名称"),
                Map.entry("Actions", "操作"),
                Map.entry("State", "状态"),
                Map.entry("Never", "从不"),
                Map.entry("After this time, models will be automatically unloaded <br> from memory to save system resources.", "超过此时间后，模型将自动从内存中卸载<br>以节省系统资源。"),
                Map.entry("Select Model Storage Location", "选择模型存储位置"),
                Map.entry("Choose a directory to store downloaded Gemma models", "选择用于存储已下载 Gemma 模型的目录"),
                Map.entry("Save location for downloaded models.", "已下载模型的保存位置。"),
                Map.entry("Click 'Apply' to save this path before initiating downloads.", "开始下载前，请点击“应用”保存此路径。"),
                Map.entry(
                    "For local AI workloads, Android Studio provides Gemma, an open-weight family of models from Google. These models are capable of many tasks hosted models are, however, the performance will vary based on the hardware capabilities of your device. Gemma can make mistakes, use code with caution. <a href='https://deepmind.google/models/gemma/gemma-4/'>More info</a>",
                    "对于本地 AI 工作负载，Android Studio 提供了 Google 的开源权重模型系列 Gemma。这些模型可以胜任许多托管模型的任务，但性能会因设备硬件能力而异。Gemma 可能会出错，请谨慎使用其生成的代码。<a href='https://deepmind.google/models/gemma/gemma-4/'>更多信息</a>"
                ),
                Map.entry("Stop Server", "停止服务器"),
                Map.entry("Show Gemma in the model picker when no models are downloaded", "未下载模型时在模型选择器中显示 Gemma"),
                Map.entry("When enabled, Gemma is always visible in the model picker, prompting to download if no models are downloaded.", "启用后，Gemma 将始终显示在模型选择器中；若尚未下载模型，则会提示下载。"),
                Map.entry("Idle Time-To-Live:", "空闲存活时间："),
                Map.entry("Model Storage Folder:", "模型存储文件夹："),
                Map.entry("Available Models", "可用模型"),
                Map.entry("Host Configuration", "主机配置")
            ),
            Map.of(
                "Are you sure you want to delete the downloaded model files for \u0001 (\u0001)?",
                "确定要删除已下载的模型文件 \u0001（\u0001）吗？",
                "\u0001 minutes of no requests",
                "\u0001 分钟无请求后"
            ),
            23, 2
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.studiobot.ui.tools.RunShellCommandToolUiKt",
            "ec551f583b6fe27d91a5a24c2cbe991ebe3e17c6135746b4480d08b3df1ed3c2",
            Map.ofEntries(
                Map.entry("User rejected running command", "用户拒绝运行命令"),
                Map.entry("Run terminal command", "运行终端命令"),
                Map.entry("see details", "查看详情"),
                Map.entry("Auto approved (", "已自动批准（"),
                Map.entry("same operation was already approved", "相同操作此前已获批准"),
                Map.entry("Previously approved (", "此前已批准（"),
                Map.entry("Agent supervision approved:", "智能体监督已批准："),
                Map.entry("via supervision", "经由监督批准"),
                Map.entry("Approved by supervisor (", "已由监督者批准（"),
                Map.entry("Running in background (sandbox)…", "正在后台运行（沙箱）…"),
                Map.entry("Running in background…", "正在后台运行…"),
                Map.entry("Waiting for permission...", "正在等待权限…"),
                Map.entry("Running in sandbox…", "正在沙箱中运行…"),
                Map.entry("Interrupted.", "已中断。"),
                Map.entry("Failed (may be due to sandbox).", "失败（可能与沙箱限制有关）。"),
                Map.entry("Failed.", "失败。"),
                Map.entry("Ran in sandbox (may be related to failure).", "已在沙箱中运行（可能与失败有关）。"),
                Map.entry("Finished with non-standard result.", "已完成，但返回非标准结果。"),
                Map.entry("Ran terminal command.", "已运行终端命令。"),
                Map.entry("Failed", "失败"),
                Map.entry("(see reason)", "（查看原因）"),
                Map.entry("Supervisor approved", "监督者已批准"),
                Map.entry("Supervisor Approval", "监督者批准"),
                Map.entry("Copy output", "复制输出")
            ),
            Map.of(
                "Exit code \u0001", "退出代码 \u0001"
            ),
            31, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.studiobot.ui.tools.ToolCallContentKt",
            "f4a3f79fda0bd41c2ca90c5bef4ee6994acd2ebe1f3bc477e8314ecc85afec47",
            Map.of(
                "Agent checking permissions...", "智能体正在检查权限…",
                "Tool call", "工具调用",
                "Response", "响应",
                "Manually approved", "已手动批准",
                "Approve now", "立即批准",
                "Nothing to show", "没有可显示的内容"
            ),
            Map.of(
                "Agent checking permission: \u0001", "智能体正在检查权限：\u0001",
                "Tool Call: \u0001", "工具调用：\u0001"
            ),
            6, 3
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.studiobot.ui.trajectory.ModelPickerKt$ModelPicker$2$2",
            "aaa065d28e3f24e0d8130da025388c16409cf4351f31f9f3e8327a8fdc634506",
            Map.of(
                "No model selected", "未选择模型",
                "Select Model", "选择模型"
            ),
            Map.of(),
            2, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.studiobot.ui.trajectory.RecentConversationsMenuKt",
            "e78a3fd539c6be31e444dddc29a5c6c6f940a11c8f5bc635e12bbae480b1fda9",
            Map.of(
                "Responding...", "正在回复…",
                "Waiting for user input...", "正在等待用户输入…",
                "Waiting for authentication...", "正在等待身份验证…",
                "Stopped due to an error", "因错误而停止",
                "Done", "已完成",
                "Done. Plan available for review", "已完成。计划可供审查"
            ),
            Map.of("Done. With \u0001 tool calls", "已完成，共 \u0001 次工具调用"),
            6, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.tools.aiplugin.editor.changereview.commands.ChangeReviewSlashCommandProvider",
            "b7c5f45e7f3e1b961ecc115e3490b38ce2b4c6b6fc87fbbc7dbd60150fcd8608",
            Map.of(
                "Unable to load this conversation.", "无法加载此对话。",
                "Could not find model id.", "找不到模型 ID。",
                "There are no changes in this conversation to review.", "此对话中没有可审查的更改。"
            ),
            Map.of("Started change review. [Show agent conversation](conversation://\u0001)", "已启动变更审查。[查看智能体对话](conversation://\u0001)"),
            3, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.tools.aiplugin.editor.changereview.session.LaunchParameters$Companion",
            "3e4502aa1475fd5ba5fb445a83bc45a58b554f9f7a835c42552c3b1a28fd51a7",
            Map.of(
                "There are no currently edited files or pending changes to review.", "当前没有已编辑的文件或待处理的更改可供审查。",
                "VCS Log is not available for this project.", "此项目无法使用 VCS 日志。",
                "No VCS roots found for this project.", "未找到此项目的 VCS 根目录。",
                "No commits found to review.", "未找到可审查的提交。"
            ),
            Map.of(
                "No local changes found matching the specified path(s): \u0001", "未找到与指定路径匹配的本地更改：\u0001",
                "No local changes found matching: \u0001", "未找到匹配的本地更改：\u0001",
                "No commits found in range '\u0001'.", "在范围“\u0001”中未找到提交。",
                "Could not resolve commit or reference '\u0001' in VCS.", "无法在 VCS 中解析提交或引用“\u0001”。",
                "Could not resolve commit range '\u0001' in VCS.", "无法在 VCS 中解析提交范围“\u0001”。"
            ),
            5, 5
        );
        count += BytecodePatcher.patch(
            loader,
            "com.android.studio.ml.bot.commands.BuiltinSlashCommandProvider",
            "9c80a7dff50ae5a4752bf018009c1d4ea29e2cbe39c12e75c10e9b422deb5b59",
            Map.of(
                "Available tools:\n", "可用工具：\n",
                "Copied conversation to clipboard", "已将对话复制到剪贴板",
                "No active session", "没有活动会话",
                "Import Chat Thread", "导入聊天主题",
                "Choose a previously exported JSON thread file", "选择先前导出的 JSON 聊天主题文件",
                "Failed to import thread", "导入主题失败"
            ),
            Map.of(
                "No available tools match: \u0001\n", "没有与 \u0001 匹配的可用工具\n",
                "Exported conversation to \u0001", "已将对话导出到 \u0001",
                "Failed to export conversation: \u0001", "导出对话失败：\u0001",
                "Saved thread to \u0001", "已将主题保存到 \u0001",
                "Failed to save thread: \u0001", "保存主题失败：\u0001",
                "File not found: \u0001", "找不到文件：\u0001",
                "Failed to import: \u0001", "导入失败：\u0001",
                "No MCP servers configured in \u0001.\nYou can add MCP servers directly in the [Settings](settings://com.android.studio.ml.McpConfigurable).",
                "\u0001 中未配置 MCP 服务器。\n你可以直接在[设置](settings://com.android.studio.ml.McpConfigurable)中添加 MCP 服务器。",
                "Available tools matching \u0001:\n", "匹配 \u0001 的可用工具：\n"
            ),
            6, 9
        );
        BytecodePatcher.report(LOG, "Gemini actions, settings, agent tools, and Compose UI", count, 16);
    }
}
