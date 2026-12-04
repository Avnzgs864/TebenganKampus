package id.ac.itera.tebengkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.tebengkampus.data.PenyimpananTebengan
import id.ac.itera.tebengkampus.model.Tebengan
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

sealed class DetailUiState {
    data object Memuat : DetailUiState()
    data class Ada(val tebengan: Tebengan) : DetailUiState()
    data object TidakDitemukan : DetailUiState()
}

class DetailViewModel(private val id: Int) : ViewModel() {
    val uiState: StateFlow<DetailUiState> = PenyimpananTebengan.daftar
        .map { semua ->
            val tebengan = semua.find { it.id == id }
            if (tebengan == null) DetailUiState.TidakDitemukan
            else DetailUiState.Ada(tebengan)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DetailUiState.Memuat)

    fun pesanKursi() = PenyimpananTebengan.pesanKursi(id)

    fun berangkat() = PenyimpananTebengan.berangkat(id)
}
