package com.binhai.zhanhui.config;

import java.util.*;

/**
 * 菜单权限配置
 * 根据功能需求文档定义各角色可访问的菜单
 */
public class MenuConfig {

    /**
     * 管理员菜单
     */
    public static final List<Map<String, Object>> ADMIN_MENUS = Arrays.asList(
        menu("dashboard", "数据看板", "DataAnalysis"),
        menu("exhibitions", "展会信息", "Calendar"),
        menu("booths", "展位资源", "Grid"),
        menu("applications", "入驻审批", "Document"),
        menu("users", "用户管理", "User"),
        menu("tickets", "票务管理", "Ticket"),
        menu("feedbacks", "留言反馈", "ChatDotRound"),
        menu("announcements", "公告管理", "Bell"),
        menu("profile", "个人中心", "UserFilled")
    );

    /**
     * 参展商菜单
     */
    public static final List<Map<String, Object>> EXHIBITOR_MENUS = Arrays.asList(
        menu("dashboard", "数据看板", "DataAnalysis"),
        menu("exhibitions", "展会信息", "Calendar"),
        menu("booths", "展位状态", "Grid"),
        menu("applications", "入驻申请", "Document"),
        menu("products", "展品管理", "Goods"),
        menu("appointments", "预约管理", "Clock"),
        menu("profile", "个人中心", "UserFilled")
    );

    /**
     * 客户菜单
     */
    public static final List<Map<String, Object>> CUSTOMER_MENUS = Arrays.asList(
        menu("dashboard", "推荐主页", "DataAnalysis"),
        menu("exhibitions", "展会信息", "Calendar"),
        menu("appointments", "预约洽谈", "Clock"),
        menu("favorites", "我的收藏", "Star"),
        menu("tickets", "我的门票", "Ticket"),
        menu("feedbacks", "留言反馈", "ChatDotRound"),
        menu("profile", "个人中心", "UserFilled")
    );

    /**
     * 创建菜单项
     */
    private static Map<String, Object> menu(String path, String title, String icon) {
        Map<String, Object> menu = new LinkedHashMap<>();
        menu.put("path", path);
        menu.put("title", title);
        menu.put("icon", icon);
        return menu;
    }

    /**
     * 根据角色获取菜单
     */
    public static List<Map<String, Object>> getMenusByRole(String role) {
        switch (role.toUpperCase()) {
            case "ADMIN":
                return ADMIN_MENUS;
            case "EXHIBITOR":
                return EXHIBITOR_MENUS;
            case "CUSTOMER":
                return CUSTOMER_MENUS;
            default:
                return Collections.emptyList();
        }
    }
}
