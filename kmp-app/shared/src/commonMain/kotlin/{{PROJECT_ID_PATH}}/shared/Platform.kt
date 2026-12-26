package {{PROJECT_ID}}.shared

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
