package com.ciyuanyou.dto

import jakarta.validation.constraints.NotBlank

data class ContactCreateInput(
    @field:NotBlank(message = "项目名称不能为空")
    val projectName: String,
    val templateId: Long? = null,
    @field:NotBlank(message = "授权档位不能为空")
    val planId: String,
    @field:NotBlank(message = "联系方式不能为空")
    val contact: String,
    @field:NotBlank(message = "咨询内容不能为空")
    val message: String,
)
