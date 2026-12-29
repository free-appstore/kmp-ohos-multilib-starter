package {{PROJECT_ID}}.app

import com.example.kmp.core.sayHello
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.serialization.Serializable

fun Application.configureRouting() {
    routing {
        get("/") {
            call.respond(
                Hello(
                    message = sayHello("Ktor"),
                    framework = "Ktor"
                )
            )
        }
    }
}

@Serializable
data class Hello(
    val message: String,
    val framework: String
)