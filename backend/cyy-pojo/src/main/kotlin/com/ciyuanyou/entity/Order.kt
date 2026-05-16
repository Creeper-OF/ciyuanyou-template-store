package com.ciyuanyou.entity

import com.baomidou.mybatisplus.annotation.TableName
import java.time.LocalDateTime

@TableName("orders")
data class Order(
    var id: String = "",
    var templateSlug: String = "",
    var templateId: Long? = null,
    var planId: String = "",
    var projectName: String = "",
    var contact: String = "",
    var note: String? = null,
    var status: String = "pending",
    var createdAt: LocalDateTime? = null,
    var updatedAt: LocalDateTime? = null,
)
