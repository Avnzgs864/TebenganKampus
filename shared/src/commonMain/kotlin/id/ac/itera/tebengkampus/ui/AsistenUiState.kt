package id.ac.itera.tebengkampus.ui

import id.ac.itera.tebengkampus.ai.SaranTebengan

sealed interface AsistenUiState {
    data object Kosong : AsistenUiState
    data object Memuat : AsistenUiState
    data class Saran(val saran: SaranTebengan) : AsistenUiState
    data class Gagal(val pesan: String) : AsistenUiState
}
