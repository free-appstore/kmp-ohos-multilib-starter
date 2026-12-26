package {{PROJECT_ID}}.app

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import {{PROJECT_ID}}.shared.App

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "{{PROJECT_NAME}}",
    ) {
        App()
    }
}
