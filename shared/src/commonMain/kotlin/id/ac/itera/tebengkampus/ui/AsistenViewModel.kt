package id.ac.itera.tebengkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.tebengkampus.ai.AsistenTebengan
import id.ac.itera.tebengkampus.ai.SaranTebengan
import id.ac.itera.tebengkampus.ai.pesanAsisten
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AsistenViewModel(private val asisten: AsistenTebengan) : ViewModel() {
    private val _uiState = MutableStateFlow<AsistenUiState>(AsistenUiState.Kosong)
    val uiState = _uiState.asStateFlow()

    private val _tawaran = MutableStateFlow("")
    val tawaran = _tawaran.asStateFlow()

    val namaAsisten: String get() = asisten.nama

    fun ubahTawaran(teks: String) {
        _tawaran.value = teks.take(300)
    }

    fun minta() {
        val teks = _tawaran.value
        if (teks.isBlank() || _uiState.value == AsistenUiState.Memuat) return
        viewModelScope.launch {
            _uiState.value = AsistenUiState.Memuat
            _uiState.value = asisten.sarankan(teks).fold(
                onSuccess = { AsistenUiState.Saran(it) },
                onFailure = { AsistenUiState.Gagal(pesanAsisten(it)) }
            )
        }
    }

    fun abaikan() {
        _uiState.value = AsistenUiState.Kosong
    }

    fun pakai(simpan: (SaranTebengan) -> Unit) {
        val s = _uiState.value as? AsistenUiState.Saran ?: return
        simpan(s.saran)
        _tawaran.value = ""
        _uiState.value = AsistenUiState.Kosong
    }
}

fun SaranTebengan.keForm(): FormTebenganUiState = FormTebenganUiState(
    asal = asal,
    tujuan = tujuan.ifBlank { "ITERA " },
    waktu = waktu,
    jenis = if (jenis == "Mobil") "Mobil" else "Motor",
    kursi = (if (jenis == "Mobil") kursi.coerceIn(1, 6) else 1).toString(),
    tarif = if (tarif <= 0) "" else tarif.toString(),
    catatan = catatan
)
