package com.ciyuanyou.dto

data class PricingPlanDTO(
    val id: String,
    val name: String,
    val price: String,
    val subtitle: String,
    val features: List<String>,
    val featured: Boolean,
)
