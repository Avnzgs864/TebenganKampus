package id.ac.itera.tebengkampus.ui

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.runComposeUiTest
import androidx.compose.ui.test.waitUntilAtLeastOneExists
import id.ac.itera.tebengkampus.data.SumberTebenganUji
import id.ac.itera.tebengkampus.data.contohTebengan
import kotlin.test.Test

@OptIn(ExperimentalTestApi::class)
class LayarDaftarUiTest {
    @Test
    fun daftarMenampilkanTebenganDariFake() = runComposeUiTest {
        val sumber = SumberTebenganUji(
            listOf(contohTebengan(1, asal = "Halte Way Hui"), contohTebengan(2, asal = "Bundaran Korpri"))
        )
        setContent {
            LayarDaftar(bukaDetail = {}, bukaForm = {}, vm = DaftarViewModel(sumber))
        }
        waitUntilAtLeastOneExists(hasText("Halte Way Hui → GKU 1"))
        onNodeWithText("Halte Way Hui → GKU 1").assertIsDisplayed()
        onNodeWithText("Bundaran Korpri → GKU 1").assertIsDisplayed()
        onNodeWithText("2 tebengan belum berangkat, tersimpan di perangkat").assertIsDisplayed()
    }
}
