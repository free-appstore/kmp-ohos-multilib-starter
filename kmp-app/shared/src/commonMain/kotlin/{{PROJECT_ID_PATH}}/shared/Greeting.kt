package {{PROJECT_ID}}.shared

import {{PROJECT_ID}}.core.sayHello

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        return sayHello(platform.name)
    }
}
