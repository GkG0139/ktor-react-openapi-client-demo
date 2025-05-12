package com.example.ktor.plugins

import com.example.ktor.routes.greetingRoute
import io.ktor.server.application.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        greetingRoute()
    }
}
