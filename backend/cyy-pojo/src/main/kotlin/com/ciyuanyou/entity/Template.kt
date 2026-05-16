package com.ciyuanyou.entity

import com.baomidou.mybatisplus.annotation.IdType
import com.baomidou.mybatisplus.annotation.TableId
import java.time.LocalDateTime

data class Template(
    @TableId(type = IdType.AUTO)
    var id: Long? = null,
    var slug: String = "",
    var title: String = "",
    var category: String = "",
    var tone: String = "",
    var summary: String = "",
    var description: String = "",
    var price: Int = 0,
    var badge: String = "",
    var version: String = "",
    var compatibility: String = "",
    var accent: String = "",
    var palette: String = "[]",
    var pages: String = "[]",
    var features: String = "[]",
    var demoUrl: String? = null,
    var purchaseUrl: String? = null,
    var createdAt: LocalDateTime? = null,
    var updatedAt: LocalDateTime? = null,
)
