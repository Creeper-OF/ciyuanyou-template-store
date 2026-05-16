package com.ciyuanyou

import org.mybatis.spring.annotation.MapperScan
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
@MapperScan("com.ciyuanyou.mapper")
class BackendApplication

fun main(args: Array<String>) {
    runApplication<BackendApplication>(*args)
}
