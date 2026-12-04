package id.ac.itera.tebengkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.tebengkampus.data.PenyimpananTebengan
import id.ac.itera.tebengkampus.model.Kendaraan
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FormTebenganViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(FormTebenganUiState())
    val uiState = _uiState.asStateFlow()

    fun ubahPengemudi(teks: String) = _uiState.update { it.copy(pengemudi = teks.take(30)) }
    fun ubahAsal(teks: String) = _uiState.update { it.copy(asal = teks.take(40)) }
    fun ubahTujuan(teks: String) = _uiState.update { it.copy(tujuan = teks.take(40)) }
    fun ubahWaktu(teks: String) = _uiState.update { it.copy(waktu = teks.take(5)) }
    fun ubahKursi(teks: String) = _uiState.update { it.copy(kursi = teks.filter(Char::isDigit).take(1)) }
    fun ubahTarif(teks: String) = _uiState.update { it.copy(tarif = teks.filter(Char::isDigit).take(6)) }
    fun ubahPlat(teks: String) = _uiState.update { it.copy(plat = teks.uppercase().take(12)) }
    fun ubahCatatan(teks: String) = _uiState.update { it.copy(catatan = teks.take(80)) }

    fun pilihJenis(jenis: String) = _uiState.update {
        it.copy(jenis = jenis, kursi = if (jenis == "Motor") "1" else it.kursi)
    }

    fun simpan() {
        val s = _uiState.value
        if (!s.bisaSimpan) return
        viewModelScope.launch {
            _uiState.update { it.copy(sedangMenyimpan = true) }
            delay(800)
            val id = PenyimpananTebengan.tambah(
                pengemudi = s.pengemudi.trim(),
                asal = s.asal.trim(),
                tujuan = s.tujuan.trim(),
                waktu = s.waktu,
                kursi = s.kursiAngka ?: 1,
                tarif = s.tarifAngka ?: 0,
                kendaraan = Kendaraan(s.jenis, s.plat.trim(), null),
                catatan = s.catatan.trim().ifBlank { null }
            )
            _uiState.value = FormTebenganUiState(idTersimpan = id)
        }
    }
}
