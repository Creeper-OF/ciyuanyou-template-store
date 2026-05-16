package com.ciyuanyou.entity

import java.time.LocalDateTime

data class Contact(
    var id: String = "",
    var projectName: String = "",
    var templateId: Long? = null,
    var planId: String = "",
    var contact: String = "",
    var message: String = "",
    var createdAt: LocalDateTime? = null,
)
