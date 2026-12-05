package id.ac.itera.tebengkampus.ui

import id.ac.itera.tebengkampus.data.SumberTebenganUji
import id.ac.itera.tebengkampus.data.contohTebengan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.test.UnconfinedTestDispatcher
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
class DaftarViewModelTest {
    @BeforeTest
    fun mulai() = Dispatchers.setMain(UnconfinedTestDispatcher())

    @AfterTest
    fun selesai() = Dispatchers.resetMain()

    @Test
    fun daftarBerisiMenampilkanBerhasil() = runTest {
        val vm = DaftarViewModel(SumberTebenganUji(listOf(contohTebengan(1), contohTebengan(2))))
        vm.uiState.launchIn(backgroundScope)
        vm.segarkan()
        advanceUntilIdle()
        val ui = assertIs<DaftarUiState.Berhasil>(vm.uiState.value)
        assertEquals(2, ui.tebengan.size)
    }

    @Test
    fun serverMatiDanDatabaseKosongMenampilkanGagal() = runTest {
        val vm = DaftarViewModel(SumberTebenganUji().apply { gagal = true })
        vm.uiState.launchIn(backgroundScope)
        vm.segarkan()
        advanceUntilIdle()
        assertIs<DaftarUiState.Gagal>(vm.uiState.value)
    }

    @Test
    fun serverMatiTapiAdaDataLamaMenampilkanPitaOffline() = runTest {
        val vm = DaftarViewModel(SumberTebenganUji(listOf(contohTebengan(1))).apply { gagal = true })
        vm.uiState.launchIn(backgroundScope)
        vm.segarkan()
        advanceUntilIdle()
        val ui = assertIs<DaftarUiState.Berhasil>(vm.uiState.value)
        assertEquals(PESAN_OFFLINE, ui.pesan)
    }
}
