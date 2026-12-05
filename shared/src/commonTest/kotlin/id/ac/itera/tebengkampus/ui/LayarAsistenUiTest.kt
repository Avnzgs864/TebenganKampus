package id.ac.itera.tebengkampus.ui

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.runComposeUiTest
import androidx.compose.ui.test.waitUntilAtLeastOneExists
import id.ac.itera.tebengkampus.ai.AsistenGagal
import kotlin.test.Test

@OptIn(ExperimentalTestApi::class)
class LayarAsistenUiTest {
    @Test
    fun asistenGagalMenampilkanPesanDiLayar() = runComposeUiTest {
        setContent {
            LayarAsisten(pakaiSaran = {}, vm = AsistenViewModel(AsistenGagal("Kuota AI sedang habis")))
        }
        onNodeWithText("Contoh: besok jam 7 dari way hui ke gku 1 motor 5rb").performTextInput("jam 7 dari way hui ke gku 1 motor 5rb")
        onNodeWithText("Isikan form dengan AI").performClick()
        waitUntilAtLeastOneExists(hasText("Kuota AI sedang habis"))
        onNodeWithText("Kuota AI sedang habis").assertIsDisplayed()
        onNodeWithText("Coba lagi").assertIsDisplayed()
    }
}
