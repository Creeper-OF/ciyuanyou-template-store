package com.ciyuanyou.service

import com.ciyuanyou.dto.PricingPlanDTO

interface PricingPlanService {

    fun listAll(): List<PricingPlanDTO>
}
