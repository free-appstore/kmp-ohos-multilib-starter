package {{PACKAGE_NAME}}.shared

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
