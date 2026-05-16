package com.ciyuanyou.service

import com.ciyuanyou.dto.TemplateDTO

interface TemplateService {

    fun listByCategory(category: String?): List<TemplateDTO>

    fun getBySlug(slug: String): TemplateDTO
}
