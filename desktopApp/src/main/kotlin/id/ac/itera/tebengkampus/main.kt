package id.ac.itera.tebengkampus

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import id.ac.itera.tebengkampus.data.DriverFactory
import id.ac.itera.tebengkampus.platform.PenyediaLokasiDesktop

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "TebengKampus",
    ) {
        App(modulPlatform(DriverFactory(), PenyediaLokasiDesktop(), System.getenv("GEMINI_API_KEY").orEmpty()))
    }
}
