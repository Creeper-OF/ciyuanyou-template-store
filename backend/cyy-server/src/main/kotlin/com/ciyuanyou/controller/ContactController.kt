package com.ciyuanyou.controller

import com.ciyuanyou.dto.ContactCreateInput
import com.ciyuanyou.dto.ContactDTO
import com.ciyuanyou.service.ContactService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/contacts")
class ContactController(
    private val contactService: ContactService,
) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@Valid @RequestBody input: ContactCreateInput): ContactDTO {
        return contactService.createContact(input)
    }
}
