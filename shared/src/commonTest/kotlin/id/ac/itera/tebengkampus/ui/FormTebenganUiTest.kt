package id.ac.itera.tebengkampus.ui

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.runComposeUiTest
import id.ac.itera.tebengkampus.data.DrafUji
import id.ac.itera.tebengkampus.data.SumberTebenganUji
import kotlin.test.Test

@OptIn(ExperimentalTestApi::class)
class FormTebenganUiTest {
    @Test
    fun tombolSimpanAktifSetelahFormDiisi() = runComposeUiTest {
        setContent {
            FormTebenganScreen(tersimpan = {}, kembali = {}, vm = FormTebenganViewModel(SumberTebenganUji(), DrafUji()))
        }
        onNodeWithText("Simpan tebengan").performScrollTo().assertIsNotEnabled()
        onNodeWithText("Nama pengemudi").performScrollTo().performTextInput("Bima")
        onNodeWithText("Berangkat dari").performScrollTo().performTextInput("Halte Way Hui")
        onNodeWithText("Jam berangkat").performScrollTo().performTextInput("07.00")
        onNodeWithText("Plat nomor").performScrollTo().performTextInput("BE 1234 XY")
        onNodeWithText("Simpan tebengan").performScrollTo().assertIsEnabled()
    }
}
