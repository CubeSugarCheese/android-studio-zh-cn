package local.studio.zh;
/** Only translate display labels. Template identifiers, generated files and field values stay untouched. */
public final class TemplateText {
    public static String label(String value) {
        if(value==null)return null;
        if (value.startsWith("Kotlin Multiplatform") && value.contains("安装插件")) return "Kotlin 跨平台（安装插件）";
        return switch(value){
            case "Templates" -> "项目模板";
            case "Create with AI…","Create with AI...","Create with AI" -> "使用 AI 创建…";
            case "Phone and large screens" -> "手机和大屏设备";
            case "Wear OS" -> "智能手表（Wear OS）";
            case "Television" -> "电视";
            case "Car" -> "车载设备";
            case "XR" -> "扩展现实（XR）";
            case "Intelligent Eyewear" -> "智能眼镜";
            case "Generic" -> "通用";
            case "No Activity" -> "不创建界面";
            case "Empty Activity" -> "空白界面（Compose）";
            case "Gemini API" -> "Gemini API 示例";
            case "Navigation UI Activity" -> "导航界面（Compose）";
            case "Basic Views Activity" -> "基础界面（Views）";
            case "Empty Views Activity" -> "空白界面（Views）";
            case "Responsive Views Activity" -> "响应式界面（Views）";
            case "Game Activity (C++)" -> "游戏界面（C++）";
            case "Native C++" -> "原生 C++";
            case "Kotlin Multiplatform" -> "Kotlin 跨平台";
            case "Kotlin Multiplatform (Install Plugin)" -> "Kotlin 跨平台（安装插件）";
            case "Empty Wear App" -> "空白手表应用";
            case "Empty Wear App With Tile And Complication" -> "手表应用（含磁贴和表盘数据）";
            case "Basic Watch Face" -> "基础表盘";
            case "Android TV Blank Views Activity" -> "电视空白界面（Views）";
            case "Empty Car App Library App" -> "空白车载应用";
            case "Media Service" -> "媒体服务";
            case "Messaging Service" -> "消息服务";
            case "Basic Headset Activity" -> "基础头显界面";
            case "Basic Display Glasses Activity" -> "基础眼镜显示界面";
            case "AI Starter" -> "AI 入门示例";
            case "KMP AI Starter" -> "KMP AI 入门示例";
            case "Bottom Navigation Views Activity" -> "底部导航界面（Views）";
            case "Fullscreen Views Activity" -> "全屏界面（Views）";
            case "Login Views Activity" -> "登录界面（Views）";
            case "Scrolling Views Activity" -> "滚动界面（Views）";
            case "Settings Views Activity" -> "设置界面（Views）";
            case "Tabbed Views Activity" -> "标签页界面（Views）";
            case "Navigation Drawer Views Activity" -> "抽屉导航界面（Views）";
            default -> value;
        };
    }
}
