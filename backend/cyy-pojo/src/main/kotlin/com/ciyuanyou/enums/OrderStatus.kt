package com.ciyuanyou.enums

enum class OrderStatus(val value: String) {
    PENDING("pending"),
    PAID("paid"),
    DELIVERED("delivered"),
    CANCELLED("cancelled");
}
