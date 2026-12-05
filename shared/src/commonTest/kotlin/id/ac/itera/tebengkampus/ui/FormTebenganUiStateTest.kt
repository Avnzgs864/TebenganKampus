package id.ac.itera.tebengkampus.ui

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

private val LENGKAP = FormTebenganUiState(
    pengemudi = "Bima",
    asal = "Halte Way Hui",
    tujuan = "GKU 1",
    waktu = "07.00",
    plat = "BE 1234 XY"
)

class FormTebenganUiStateTest {
    @Test
    fun formKosongTidakBisaDisimpan() {
        val state = FormTebenganUiState()
        val hasil = state.bisaSimpan
        assertFalse(hasil)
    }

    @Test
    fun formLengkapBisaDisimpan() {
        assertTrue(LENGKAP.bisaSimpan)
    }

    @Test
    fun namaPengemudiHanyaSpasiTidakBisaDisimpan() {
        assertFalse(LENGKAP.copy(pengemudi = "   ").bisaSimpan)
    }

    @Test
    fun jamTidakValidMunculGalatDanTidakBisaDisimpan() {
        val state = LENGKAP.copy(waktu = "25.00")
        assertEquals("Format jam 07.15", state.galatWaktu)
        assertFalse(state.bisaSimpan)
    }

    @Test
    fun motorTidakBolehLebihDariSatuKursi() {
        val state = LENGKAP.copy(jenis = "Motor", kursi = "2")
        assertFalse(state.bisaSimpan)
        assertNull(LENGKAP.copy(jenis = "Mobil", kursi = "4").galatKursi)
    }

    @Test
    fun tarifKosongDianggapGratis() {
        assertEquals(0, LENGKAP.copy(tarif = "").tarifAngka)
    }

    @Test
    fun sedangMenyimpanTidakBisaDisimpanLagi() {
        assertFalse(LENGKAP.copy(sedangMenyimpan = true).bisaSimpan)
    }
}
