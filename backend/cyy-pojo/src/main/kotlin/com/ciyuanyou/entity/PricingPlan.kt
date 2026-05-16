package com.ciyuanyou.entity

data class PricingPlan(
    var id: String = "",
    var name: String = "",
    var price: String = "",
    var subtitle: String = "",
    var features: String = "[]",
    var featured: Boolean = false,
    var sortOrder: Int = 0,
)
