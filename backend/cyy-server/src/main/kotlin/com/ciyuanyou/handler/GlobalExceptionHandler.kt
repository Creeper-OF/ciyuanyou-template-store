package com.ciyuanyou.handler

import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.http.converter.HttpMessageNotReadableException
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

    private val log = LoggerFactory.getLogger(GlobalExceptionHandler::class.java)

    @ExceptionHandler(NoSuchElementException::class)
    fun handleNotFound(e: NoSuchElementException): ResponseEntity<ErrorResult> {
        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(ErrorResult(message = e.message ?: "资源不存在", code = "NOT_FOUND"))
    }

    @ExceptionHandler(IllegalArgumentException::class)
    fun handleBadRequest(e: IllegalArgumentException): ResponseEntity<ErrorResult> {
        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(ErrorResult(message = e.message ?: "参数错误", code = "BAD_REQUEST"))
    }

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidation(e: MethodArgumentNotValidException): ResponseEntity<ErrorResult> {
        val message = e.bindingResult.fieldErrors
            .firstOrNull()
            ?.defaultMessage
            ?: "参数校验失败"
        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(ErrorResult(message = message, code = "VALIDATION_ERROR"))
    }

    @ExceptionHandler(HttpMessageNotReadableException::class)
    fun handleMissingBody(e: HttpMessageNotReadableException): ResponseEntity<ErrorResult> {
        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(ErrorResult(message = "请求体缺失或格式错误 — 请确认 Body 设为 raw JSON 且 Content-Type 为 application/json", code = "BODY_MISSING"))
    }

    @ExceptionHandler(Exception::class)
    fun handleGeneral(e: Exception): ResponseEntity<ErrorResult> {
        log.error("Unhandled exception", e)
        return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(ErrorResult(message = "服务器内部错误", code = "INTERNAL_ERROR"))
    }
}
