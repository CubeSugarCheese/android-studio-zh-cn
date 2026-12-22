package local.studio.zh.patch;

import com.intellij.openapi.diagnostic.Logger;
import com.intellij.util.lang.UrlClassLoader;
import java.util.Map;

/** Localizes Device Streaming dialogs, panels, and notifications. */
public final class DirectAccessPatch {
    private static final Logger LOG = Logger.getInstance(DirectAccessPatch.class);

    private DirectAccessPatch() {}

    public static void install(UrlClassLoader loader) {
        int count = 0;
        count += BytecodePatcher.patch(
            loader,
            "com.google.gct.directaccess.ui.AddDirectAccessDeviceDialog",
            "1d08108121f5d84bc31c05c86a76b4af8e9b842c7129a4cdf4549690b62713d3",
            Map.of(
                "Model", "型号",
                "Lab", "实验室",
                "Name", "名称",
                "Select Remote Devices", "选择远程设备"
            ),
            Map.of(),
            4, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.gct.directaccess.ui.SelectProjectDialog",
            "881811e11b15229a79f0b29789d852ea964ad1b875fe22211fa7efd2cdcbff00",
            Map.ofEntries(
                Map.entry("Confirm", "确认"),
                Map.entry("Configure Device Streaming", "配置设备串流"),
                Map.entry("Android Device Streaming", "Android 设备串流"),
                Map.entry("Authorize Device Streaming", "授权设备串流"),
                Map.entry("Login and enable Device Streaming", "登录并启用设备串流"),
                Map.entry("Project Information", "项目信息"),
                Map.entry("Error fetching firebase projects", "获取 Firebase 项目时出错"),
                Map.entry("No project available", "没有可用项目"),
                Map.entry("Learn More", "了解更多"),
                Map.entry("Unable to retrieve permission", "无法获取权限"),
                Map.entry("An unknown error occurred when checking your permissions.", "检查权限时发生未知错误。"),
                Map.entry(
                    "Android Device Streaming, powered by Google Cloud, provides secure direct ADB access to a wide range of Android devices, which you can use to debug and interact with your app.  <br>Android Device Streaming is a Beta service and may encounter service disruptions or issues as performance improves. Select a Google Cloud project to get started. <a href=https://d.android.com/r/studio-ui/device-streaming/help>Learn more</a>",
                    "由 Google Cloud 提供支持的 Android 设备串流可为你提供多种 Android 设备的安全直接 ADB 访问权限，用于调试应用并与之交互。<br>Android 设备串流目前为 Beta 版服务，在性能改进期间可能会出现服务中断或问题。请选择一个 Google Cloud 项目以开始使用。<a href=https://d.android.com/r/studio-ui/device-streaming/help>了解更多</a>"
                ),
                Map.entry(
                    "Android Device Streaming, powered by Firebase, provides secure direct ADB access to a wide range of Android devices, which you can use to debug and interact with your app.  <br>Android Device Streaming is a Beta service and may encounter service disruptions or issues as performance improves. Select a Firebase Spark plan project for limited access at no cost, or select a Blaze project for pay-as-you-go access that’s billed monthly. <a href=https://d.android.com/r/studio-ui/device-streaming/help>Learn more</a>",
                    "由 Firebase 提供支持的 Android 设备串流可为你提供多种 Android 设备的安全直接 ADB 访问权限，用于调试应用并与之交互。<br>Android 设备串流目前为 Beta 版服务，在性能改进期间可能会出现服务中断或问题。请选择 Firebase Spark 方案项目获取免费有限额度，或选择按月即用即付的 Blaze 项目。<a href=https://d.android.com/r/studio-ui/device-streaming/help>了解更多</a>"
                )
            ),
            Map.of(),
            14, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.gct.directaccess.ui.ProjectInformationPanel",
            "f1e79a82a6a309616528f0c2fa9fd3cb28915534b342d6f6c059f3ca104bc930",
            Map.ofEntries(
                Map.entry("Billing information not available.", "结算信息不可用。"),
                Map.entry("Blaze Plan", "Blaze 方案"),
                Map.entry("Blaze Plan may incur charges", "Blaze 方案可能会产生费用"),
                Map.entry("Blaze plans allow extended usage and is billed monthly.", "Blaze 方案提供更多用量，并按月计费。"),
                Map.entry("Click ", "点击 "),
                Map.entry("Estimated minutes based on usage across all Firebase project members.", "根据所有 Firebase 项目成员的使用情况估算的分钟数。"),
                Map.entry("Estimated minutes based on usage across all Google Cloud project members.", "根据所有 Google Cloud 项目成员的使用情况估算的分钟数。"),
                Map.entry("Learn More...", "了解详情…"),
                Map.entry("Plan: -", "方案：-"),
                Map.entry("Spark Plan", "Spark 方案"),
                Map.entry("Spark plans provide limited usage at no cost.", "Spark 方案免费提供有限用量。"),
                Map.entry("This project is on the Blaze plan.", "此项目当前使用 Blaze 方案。"),
                Map.entry("View Pricing", "查看定价"),
                Map.entry("View Pricing Details", "查看定价详情"),
                Map.entry("dropdown in device manager to add new devices.", "设备管理器中的下拉菜单以添加新设备。"),
                Map.entry("less than 15", "少于 15"),
                Map.entry("mins used", "分钟已用")
            ),
            Map.of(
                "\u0001 Switch to a Blaze plan with monthly billing to keep using the service after Spark minutes run out.",
                "\u0001 Spark 额度用完后，可切换到按月计费的 Blaze 方案以继续使用此服务。",
                "\u0001 mins used", "已用 \u0001 分钟",
                "\u0001 mins remaining", "剩余 \u0001 分钟"
            ),
            17, 3
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.gct.directaccess.provisioner.DirectAccessNotificationManager$ReservationExpiringNotification",
            "c545b47c7ff76e557d7d2d370f22479f4d30bc96a2bdc10af6045f8d988be2db",
            Map.of(
                "Reservation ending in less than 5 mins", "预约将在不到 5 分钟后结束",
                "Extend 15 mins", "延长 15 分钟"
            ),
            Map.of(
                "\u0001 will disconnect in less than 5 mins. Extend reservation to continue access to the device.",
                "\u0001 将在不到 5 分钟后断开连接。请延长预约以继续访问该设备。"
            ),
            4, 1
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.gct.directaccess.ui.DirectAccessProjectSelectorImpl",
            "49c5ed4ce64db524129bb5ad901f00db977509dd6ad4bd66bd8d4d7ce5f4714b",
            Map.of(
                "Create a Spark Plan Project...", "创建 Spark 方案项目…",
                "Project:", "项目：",
                "Create a free spark plan to have free minutes", "创建免费的 Spark 方案以获取免费时长"
            ),
            Map.of(),
            3, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.gct.directaccess.ui.DirectAccessProjectSelectorImpl$MyComboBox",
            "1abd05908c04038def27563a4f98c7625bee681fd1b4b01a58fab73b7cb38657",
            Map.of(
                "Loading...", "正在加载…",
                "Return all devices to change projects", "归还所有设备后才能切换项目",
                "Error fetching firebase projects", "获取 Firebase 项目时出错",
                "No project available", "没有可用项目"
            ),
            Map.of(),
            6, 0
        );
        count += BytecodePatcher.patch(
            loader,
            "com.google.gct.directaccess.ui.OemEulaContent",
            "992b5830266972962155250bf229d8e6beb54c11de075641ac0eb55727431615",
            Map.of(
                "Enable Partner OEM Device Labs", "启用合作伙伴 OEM 设备实验室",
                "Checking permissions...", "正在检查权限…",
                "Warning", "警告",
                "Lab inaccessible", "无法访问实验室",
                "Contact project administrator for access.", "请联系项目管理员获取访问权限。",
                "Select a project before adding OEM Lab devices.", "添加 OEM 实验室设备前请先选择一个项目。",
                "Standard quota and pricing for Android Device Streaming also apply when using devices from a partner device lab. ", "使用合作伙伴设备实验室中的设备时，同样适用 Android Device Streaming 的标准配额与定价。",
                "Learn more", "了解详情",
                "Continue in Cloud Console...", "在 Cloud Console 中继续…"
            ),
            Map.of(
                "One or more of the selected devices is hosted by a Partner OEM Device Lab. An Owner or Editor of your Firebase project needs to enable the partner device lab\u0001 in Google Cloud Console.",
                "所选设备中有一台或多台托管在合作伙伴 OEM 设备实验室。你的 Firebase 项目的所有者或编辑者需要在 Google Cloud Console 中启用合作伙伴设备实验室\u0001。",
                "Required partner lab\u0001: \u0001",
                "所需的合作伙伴实验室\u0001：\u0001"
            ),
            11, 2
        );
        BytecodePatcher.report(LOG, "Device Streaming dialogs, panels, and notifications", count, 7);
    }
}
