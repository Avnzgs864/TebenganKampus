package id.ac.itera.tebengkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.tebengkampus.data.Sumber
import id.ac.itera.tebengkampus.data.pesanUntuk
import id.ac.itera.tebengkampus.data.tidakDitemukan
import id.ac.itera.tebengkampus.model.StatusTebengan
import id.ac.itera.tebengkampus.model.Tebengan
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class DetailUiState {
    data object Memuat : DetailUiState()
    data class Ada(val tebengan: Tebengan, val pesan: String? = null) : DetailUiState()
    data object TidakDitemukan : DetailUiState()
    data class Gagal(val pesan: String) : DetailUiState()
}

class DetailViewModel(private val id: Int, private val sumber: Sumber<Tebengan>) : ViewModel() {
    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Memuat)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    init { muat() }

    fun muat() {
        viewModelScope.launch {
            _uiState.value = DetailUiState.Memuat
            _uiState.value = try {
                DetailUiState.Ada(sumber.ambil(id))
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                if (e.tidakDitemukan()) DetailUiState.TidakDitemukan else DetailUiState.Gagal(pesanUntuk(e))
            }
        }
    }

    fun pesanKursi() = ubah { t ->
        if (t.status != StatusTebengan.Tersedia) t
        else {
            val sisa = t.kursiTersisa - 1
            t.copy(kursiTersisa = sisa, status = if (sisa <= 0) StatusTebengan.Penuh else StatusTebengan.Tersedia)
        }
    }

    fun berangkat() = ubah { it.copy(status = StatusTebengan.Berangkat(it.waktuBerangkat)) }

    private fun ubah(perubahan: (Tebengan) -> Tebengan) {
        val sekarang = _uiState.value as? DetailUiState.Ada ?: return
        viewModelScope.launch {
            _uiState.value = try {
                DetailUiState.Ada(sumber.ubah(perubahan(sekarang.tebengan)))
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                sekarang.copy(pesan = pesanUntuk(e))
            }
        }
    }
}
