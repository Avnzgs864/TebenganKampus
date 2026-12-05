package id.ac.itera.tebengkampus.ui

import id.ac.itera.tebengkampus.ai.AsistenGagal
import id.ac.itera.tebengkampus.ai.AsistenPalsu
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

@OptIn(ExperimentalCoroutinesApi::class)
class AsistenViewModelTest {
    @BeforeTest
    fun mulai() = Dispatchers.setMain(StandardTestDispatcher())

    @AfterTest
    fun selesai() = Dispatchers.resetMain()

    @Test
    fun awalnyaKosong() {
        val vm = AsistenViewModel(AsistenPalsu())
        assertEquals(AsistenUiState.Kosong, vm.uiState.value)
    }

    @Test
    fun asistenBerhasilMenampilkanSaran() = runTest {
        val vm = AsistenViewModel(AsistenPalsu())
        vm.ubahTawaran("jam 7 dari way hui ke gku 1 motor 5rb")
        vm.minta()
        advanceUntilIdle()
        assertIs<AsistenUiState.Saran>(vm.uiState.value)
    }

    @Test
    fun asistenGagalMenampilkanPesan() = runTest {
        val vm = AsistenViewModel(AsistenGagal("kuota habis"))
        vm.ubahTawaran("jam 7 dari way hui ke gku 1 motor 5rb")
        vm.minta()
        advanceUntilIdle()
        val ui = assertIs<AsistenUiState.Gagal>(vm.uiState.value)
        assertEquals("kuota habis", ui.pesan)
    }
}
