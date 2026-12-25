package {{PACKAGE_NAME}}

class OhosPlatform : Platform {
    override val name: String = "Ohos"
}

actual fun getPlatform(): Platform = OhosPlatform()
