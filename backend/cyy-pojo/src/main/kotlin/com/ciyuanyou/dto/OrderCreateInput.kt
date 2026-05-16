package com.ciyuanyou.dto

import jakarta.validation.constraints.NotBlank

data class OrderCreateInput(
    @field:NotBlank(message = "模板标识不能为空")
    val templateSlug: String,
    val templateId: Long? = null,
    @field:NotBlank(message = "授权档位不能为空")
    val planId: String,
    @field:NotBlank(message = "项目名称不能为空")
    val projectName: String,
    @field:NotBlank(message = "联系方式不能为空")
    val contact: String,
    val note: String? = null,
)
