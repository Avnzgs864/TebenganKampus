package id.ac.itera.tebengkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.tebengkampus.data.SumberTebenganOffline
import id.ac.itera.tebengkampus.data.pesanUntuk
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

const val PESAN_OFFLINE = "Offline. Menampilkan tebengan terakhir."

class DaftarViewModel(private val sumber: SumberTebenganOffline) : ViewModel() {
    private val galat = MutableStateFlow<String?>(null)
    private val menyegarkan = MutableStateFlow(false)

    val uiState: StateFlow<DaftarUiState> =
        combine(sumber.pantauSemua(), galat, menyegarkan) { semua, pesan, segar ->
            when {
                semua.isNotEmpty() -> DaftarUiState.Berhasil(urutkanUntukBeranda(semua), pesan?.let { PESAN_OFFLINE })
                segar -> DaftarUiState.Memuat
                pesan != null -> DaftarUiState.Gagal(pesan)
                else -> DaftarUiState.Berhasil(emptyList())
            }
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DaftarUiState.Memuat)

    fun segarkan() {
        viewModelScope.launch {
            menyegarkan.value = true
            galat.value = try {
                sumber.segarkan()
                null
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                pesanUntuk(e)
            }
            menyegarkan.value = false
        }
    }
}
