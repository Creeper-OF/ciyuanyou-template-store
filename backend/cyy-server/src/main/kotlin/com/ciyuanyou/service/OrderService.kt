package com.ciyuanyou.service

import com.ciyuanyou.dto.OrderCreateInput
import com.ciyuanyou.dto.OrderDTO

interface OrderService {

    fun createOrder(input: OrderCreateInput): OrderDTO
}
