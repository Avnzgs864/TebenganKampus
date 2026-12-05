package id.ac.itera.tebengkampus

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import id.ac.itera.tebengkampus.data.DriverFactory

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "TebengKampus",
    ) {
        App(DriverFactory())
    }
}
