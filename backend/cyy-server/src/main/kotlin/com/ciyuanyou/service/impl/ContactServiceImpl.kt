package com.ciyuanyou.service.impl

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper
import com.ciyuanyou.dto.ContactCreateInput
import com.ciyuanyou.dto.ContactDTO
import com.ciyuanyou.entity.Contact
import com.ciyuanyou.entity.PricingPlan
import com.ciyuanyou.entity.Template
import com.ciyuanyou.mapper.ContactMapper
import com.ciyuanyou.mapper.PricingPlanMapper
import com.ciyuanyou.mapper.TemplateMapper
import com.ciyuanyou.service.ContactService
import org.springframework.stereotype.Service
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@Service
class ContactServiceImpl(
    private val contactMapper: ContactMapper,
    private val pricingPlanMapper: PricingPlanMapper,
    private val templateMapper: TemplateMapper,
) : ContactService {

    override fun createContact(input: ContactCreateInput): ContactDTO {
        val planExists = pricingPlanMapper.selectCount(
            QueryWrapper<PricingPlan>().eq("id", input.planId)
        ) > 0
        if (!planExists) {
            throw IllegalArgumentException("定价档位 ${input.planId} 不存在")
        }

        if (input.templateId != null) {
            val templateExists = templateMapper.selectCount(
                QueryWrapper<Template>().eq("id", input.templateId)
            ) > 0
            if (!templateExists) {
                throw IllegalArgumentException("模板 ID ${input.templateId} 不存在")
            }
        }

        val today = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"))
        val count = contactMapper.selectCount(null) + 1
        val id = "contact_${today}${count.toString().padStart(4, '0')}"

        val entity = Contact(
            id = id,
            projectName = input.projectName,
            templateId = input.templateId,
            planId = input.planId,
            contact = input.contact,
            message = input.message,
        )
        contactMapper.insert(entity)
        return ContactDTO(id = id)
    }
}
