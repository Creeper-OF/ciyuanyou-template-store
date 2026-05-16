package com.ciyuanyou.controller

import com.ciyuanyou.dto.OrderCreateInput
import com.ciyuanyou.dto.OrderDTO
import com.ciyuanyou.service.OrderService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/orders")
class OrderController(
    private val orderService: OrderService,
) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@Valid @RequestBody input: OrderCreateInput): OrderDTO {
        return orderService.createOrder(input)
    }
}
