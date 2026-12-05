package id.ac.itera.tebengkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.tebengkampus.data.Sumber
import id.ac.itera.tebengkampus.data.pesanUntuk
import id.ac.itera.tebengkampus.model.Tebengan
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DaftarViewModel(private val sumber: Sumber<Tebengan>) : ViewModel() {
    private val _uiState = MutableStateFlow<DaftarUiState>(DaftarUiState.Memuat)
    val uiState: StateFlow<DaftarUiState> = _uiState.asStateFlow()

    fun muat() {
        viewModelScope.launch {
            _uiState.value = DaftarUiState.Memuat
            _uiState.value = try {
                DaftarUiState.Berhasil(urutkanUntukBeranda(sumber.semua()))
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                DaftarUiState.Gagal(pesanUntuk(e))
            }
        }
    }
}
