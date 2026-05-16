package com.ciyuanyou.service.impl

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper
import com.ciyuanyou.dto.TemplateDTO
import com.ciyuanyou.entity.Template
import com.ciyuanyou.mapper.TemplateMapper
import com.ciyuanyou.service.TemplateService
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue
import org.springframework.stereotype.Service

@Service
class TemplateServiceImpl(
    private val templateMapper: TemplateMapper,
) : TemplateService {

    private val objectMapper = jacksonObjectMapper()

    override fun listByCategory(category: String?): List<TemplateDTO> {
        val query = QueryWrapper<Template>()
        if (!category.isNullOrBlank()) {
            query.eq("category", category)
        }
        return templateMapper.selectList(query).map { it.toDTO() }
    }

    override fun getBySlug(slug: String): TemplateDTO {
        val query = QueryWrapper<Template>()
            .eq("slug", slug)
        val entity = templateMapper.selectOne(query)
            ?: throw NoSuchElementException("模板 $slug 不存在")
        return entity.toDTO()
    }

    private fun Template.toDTO() = TemplateDTO(
        id = id!!,
        slug = slug,
        title = title,
        category = category,
        tone = tone,
        summary = summary,
        description = description,
        price = price,
        badge = badge,
        version = version,
        compatibility = compatibility,
        accent = accent,
        palette = objectMapper.readValue(palette),
        pages = objectMapper.readValue(pages),
        features = objectMapper.readValue(features),
        demoUrl = demoUrl,
        purchaseUrl = purchaseUrl,
    )
}
