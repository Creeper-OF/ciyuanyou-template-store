package com.ciyuanyou.service.impl

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper
import com.ciyuanyou.dto.OrderCreateInput
import com.ciyuanyou.dto.OrderDTO
import com.ciyuanyou.entity.Order
import com.ciyuanyou.entity.PricingPlan
import com.ciyuanyou.entity.Template
import com.ciyuanyou.mapper.OrderMapper
import com.ciyuanyou.mapper.PricingPlanMapper
import com.ciyuanyou.mapper.TemplateMapper
import com.ciyuanyou.service.OrderService
import org.springframework.stereotype.Service
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@Service
class OrderServiceImpl(
    private val orderMapper: OrderMapper,
    private val templateMapper: TemplateMapper,
    private val pricingPlanMapper: PricingPlanMapper,
) : OrderService {

    override fun createOrder(input: OrderCreateInput): OrderDTO {
        val slugExists = templateMapper.selectCount(
            QueryWrapper<Template>().eq("slug", input.templateSlug)
        ) > 0
        if (!slugExists) {
            throw IllegalArgumentException("模板 ${input.templateSlug} 不存在")
        }

        val planExists = pricingPlanMapper.selectCount(
            QueryWrapper<PricingPlan>().eq("id", input.planId)
        ) > 0
        if (!planExists) {
            throw IllegalArgumentException("定价档位 ${input.planId} 不存在")
        }

        val today = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"))
        val count = orderMapper.selectCount(null) + 1
        val id = "order_${today}${count.toString().padStart(4, '0')}"

        val entity = Order(
            id = id,
            templateSlug = input.templateSlug,
            templateId = input.templateId,
            planId = input.planId,
            projectName = input.projectName,
            contact = input.contact,
            note = input.note,
        )
        orderMapper.insert(entity)
        return OrderDTO(id = id, status = entity.status, message = "订单已创建，请等待联系确认")
    }
}
