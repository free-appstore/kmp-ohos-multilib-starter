package {{PACKAGE_NAME}}.app.controller

import kotlinx.serialization.Serializable
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class ApiController {

    @GetMapping
    fun sayHello(): Hello {
        return Hello(
            message = {{PACKAGE_NAME}}.core.sayHello("Spring Boot"),
            framework = "Spring Boot"
        )
    }
}

@Serializable
data class Hello(
    val message: String,
    val framework: String
)