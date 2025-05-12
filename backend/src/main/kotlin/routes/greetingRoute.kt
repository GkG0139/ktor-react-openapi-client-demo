package com.example.ktor.routes

import io.github.smiley4.ktoropenapi.get
import io.ktor.http.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.serialization.Serializable

@Serializable
data class GreetingResponse(val message: String)

fun Routing.greetingRoute() {
    get("/greeting", {
        tags = listOf("Greeting")
        description = "Returns a greeting message"
        response {
            HttpStatusCode.OK to {
                description = "Greeting message"
                body<GreetingResponse> {
                    description = "Greeting message"
                    example("default") {
                        GreetingResponse("Hello, World!")
                    }
                }
            }
        }
    }) {
        call.respond(
            HttpStatusCode.OK,
            GreetingResponse("Hello, World!")
        )
    }
}