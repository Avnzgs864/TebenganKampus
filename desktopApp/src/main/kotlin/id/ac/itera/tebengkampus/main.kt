package id.ac.itera.tebengkampus

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "TebengKampus",
    ) {
        App()
    }
}
