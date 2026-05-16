package com.ciyuanyou.controller

import com.ciyuanyou.dto.TemplateDTO
import com.ciyuanyou.dto.TemplateQueryInput
import com.ciyuanyou.service.TemplateService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/templates")
class TemplateController(
    private val templateService: TemplateService,
) {

    @GetMapping
    fun list(@Valid query: TemplateQueryInput): List<TemplateDTO> {
        return templateService.listByCategory(query.category)
    }

    @GetMapping("/{slug}")
    fun getBySlug(@PathVariable slug: String): TemplateDTO {
        return templateService.getBySlug(slug)
    }
}
