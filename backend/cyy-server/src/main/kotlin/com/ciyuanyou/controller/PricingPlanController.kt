package com.ciyuanyou.controller

import com.ciyuanyou.dto.PricingPlanDTO
import com.ciyuanyou.service.PricingPlanService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/pricing-plans")
class PricingPlanController(
    private val pricingPlanService: PricingPlanService,
) {

    @GetMapping
    fun list(): List<PricingPlanDTO> {
        return pricingPlanService.listAll()
    }
}
