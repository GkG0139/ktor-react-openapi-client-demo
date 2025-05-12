package com.example.ktor

import com.example.ktor.plugins.configureCORS
import com.example.ktor.plugins.configureHTTP
import com.example.ktor.plugins.configureRouting
import com.example.ktor.plugins.configureSerialization
import io.ktor.server.application.*

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {
    configureCORS()
    configureHTTP()
    configureSerialization()
    configureRouting()
}
