package id.ac.itera.tebengkampus.ui

import id.ac.itera.tebengkampus.model.Tebengan

sealed interface DaftarUiState {
    data object Memuat : DaftarUiState
    data class Berhasil(val tebengan: List<Tebengan>) : DaftarUiState
    data class Gagal(val pesan: String) : DaftarUiState
}
