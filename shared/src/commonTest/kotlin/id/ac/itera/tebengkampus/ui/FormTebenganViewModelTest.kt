package id.ac.itera.tebengkampus.ui

import id.ac.itera.tebengkampus.data.DrafUji
import id.ac.itera.tebengkampus.data.SumberTebenganUji
import id.ac.itera.tebengkampus.platform.PenyediaLokasiPalsu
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
import kotlin.test.assertNotNull
import kotlin.test.assertNull

@OptIn(ExperimentalCoroutinesApi::class)
class FormTebenganViewModelTest {
    private val sumber = SumberTebenganUji()
    private val draf = DrafUji()

    @BeforeTest
    fun mulai() = Dispatchers.setMain(StandardTestDispatcher())

    @AfterTest
    fun selesai() = Dispatchers.resetMain()

    private fun FormTebenganViewModel.isiLengkap() {
        ubahPengemudi("Bima")
        ubahAsal("Halte Way Hui")
        ubahTujuan("GKU 1")
        ubahWaktu("07.00")
        ubahPlat("be 1234 xy")
    }

    @Test
    fun simpanBerhasilMengosongkanFormDanMenghapusDraf() = runTest {
        val vm = FormTebenganViewModel(sumber, draf)
        vm.isiLengkap()
        vm.simpan()
        advanceUntilIdle()
        assertEquals(1, sumber.terkirim.size)
        assertEquals("BE 1234 XY", sumber.terkirim.first().kendaraan.platNomor)
        assertEquals(1, vm.uiState.value.idTersimpan)
        assertEquals("", vm.uiState.value.pengemudi)
        assertNull(draf.isi)
    }

    @Test
    fun simpanGagalTidakMenghapusIsian() = runTest {
        sumber.gagal = true
        val vm = FormTebenganViewModel(sumber, draf)
        vm.isiLengkap()
        vm.simpan()
        advanceUntilIdle()
        assertEquals("Bima", vm.uiState.value.pengemudi)
        assertNotNull(vm.uiState.value.pesanGagal)
        assertEquals(0, sumber.terkirim.size)
    }

    @Test
    fun izinLokasiDitolakMenampilkanPesan() {
        val vm = FormTebenganViewModel(sumber, draf, PenyediaLokasiPalsu())
        vm.isiDariLokasi(diizinkan = false)
        assertEquals(PESAN_IZIN_LOKASI, vm.uiState.value.pesanLokasi)
    }

    @Test
    fun drafLamaKembaliSaatFormDibuka() {
        draf.isi = id.ac.itera.tebengkampus.db.DrafTebengan(1, "Bima", "Korpri", "GKU 2", "06.30", "Mobil", "BE 1 A", "3", "10000", "")
        val vm = FormTebenganViewModel(sumber, draf)
        assertEquals("Korpri", vm.uiState.value.asal)
        assertEquals("Mobil", vm.uiState.value.jenis)
    }
}
