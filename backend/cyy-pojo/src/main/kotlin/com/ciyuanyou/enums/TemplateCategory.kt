package com.ciyuanyou.enums

enum class TemplateCategory(val value: String, val label: String) {
    ENTERPRISE("enterprise", "企业站"),
    COMMERCE("commerce", "售卖页"),
    BLOG("blog", "博客"),
    SERVER("server", "游戏服务器"),
    AUTH("auth", "登录注册");
}
