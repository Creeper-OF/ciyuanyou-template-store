package com.ciyuanyou.service.impl

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper
import com.ciyuanyou.dto.PricingPlanDTO
import com.ciyuanyou.entity.PricingPlan
import com.ciyuanyou.mapper.PricingPlanMapper
import com.ciyuanyou.service.PricingPlanService
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue
import org.springframework.stereotype.Service

@Service
class PricingPlanServiceImpl(
    private val pricingPlanMapper: PricingPlanMapper,
) : PricingPlanService {

    private val objectMapper = jacksonObjectMapper()

    override fun listAll(): List<PricingPlanDTO> {
        val query = QueryWrapper<PricingPlan>()
            .orderByAsc("sort_order")
        return pricingPlanMapper.selectList(query).map { it.toDTO() }
    }

    private fun PricingPlan.toDTO() = PricingPlanDTO(
        id = id,
        name = name,
        price = price,
        subtitle = subtitle,
        features = objectMapper.readValue(features),
        featured = featured,
    )
}
