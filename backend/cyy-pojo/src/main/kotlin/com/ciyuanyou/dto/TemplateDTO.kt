package com.ciyuanyou.dto

data class TemplateDTO(
    val id: Long,
    val slug: String,
    val title: String,
    val category: String,
    val tone: String,
    val summary: String,
    val description: String,
    val price: Int,
    val badge: String,
    val version: String,
    val compatibility: String,
    val accent: String,
    val palette: List<String>,
    val pages: List<String>,
    val features: List<String>,
    val demoUrl: String?,
    val purchaseUrl: String?,
)
