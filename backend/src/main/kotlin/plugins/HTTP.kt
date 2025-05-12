package com.example.ktor.plugins

import io.github.smiley4.ktoropenapi.OpenApi
import io.github.smiley4.ktoropenapi.config.OutputFormat
import io.github.smiley4.ktoropenapi.config.SchemaGenerator
import io.github.smiley4.ktoropenapi.openApi
import io.ktor.server.application.*
import io.ktor.server.routing.*

fun Application.configureHTTP() {
    install(OpenApi) {
        schemas {
            @Suppress("MISSING_DEPENDENCY_CLASS_IN_EXPRESSION_TYPE")
            generator = SchemaGenerator.kotlinx()
        }
        outputFormat = OutputFormat.YAML
    }
    routing {
        route("/openapi.json") {
            openApi()
        }
    }
}
