package com.ciyuanyou.service

import com.ciyuanyou.dto.ContactCreateInput
import com.ciyuanyou.dto.ContactDTO

interface ContactService {

    fun createContact(input: ContactCreateInput): ContactDTO
}
