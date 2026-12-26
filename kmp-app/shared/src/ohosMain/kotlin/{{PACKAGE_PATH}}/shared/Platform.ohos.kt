package {{PACKAGE_NAME}}.shared

class OhosPlatform : Platform {
    override val name: String = "Ohos"
}

actual fun getPlatform(): Platform = OhosPlatform()
