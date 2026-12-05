package id.ac.itera.tebengkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.tebengkampus.data.Sumber
import id.ac.itera.tebengkampus.data.SumberDraf
import id.ac.itera.tebengkampus.data.pesanUntuk
import id.ac.itera.tebengkampus.model.Kendaraan
import id.ac.itera.tebengkampus.model.Tebengan
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@OptIn(FlowPreview::class)
class FormTebenganViewModel(
    private val sumber: Sumber<Tebengan>,
    private val draf: SumberDraf? = null
) : ViewModel() {
    private val _uiState = MutableStateFlow(FormTebenganUiState())
    val uiState = _uiState.asStateFlow()

    init {
        draf?.let { d ->
            d.ambil()?.let { x ->
                _uiState.update {
                    it.copy(
                        pengemudi = x.pengemudi, asal = x.asal, tujuan = x.tujuan, waktu = x.waktu,
                        jenis = x.jenis, plat = x.plat, kursi = x.kursi, tarif = x.tarif, catatan = x.catatan
                    )
                }
            }
            viewModelScope.launch {
                _uiState
                    .map { it.copy(sedangMenyimpan = false, idTersimpan = null, pesanGagal = null) }
                    .distinctUntilChanged()
                    .debounce(500)
                    .collect { d.simpan(it) }
            }
        }
    }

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
            _uiState.update { it.copy(sedangMenyimpan = true, pesanGagal = null) }
            try {
                val tersimpan = sumber.kirim(
                    Tebengan(
                        id = 0,
                        pengemudi = s.pengemudi.trim(),
                        asal = s.asal.trim(),
                        tujuan = s.tujuan.trim(),
                        waktuBerangkat = s.waktu,
                        kursiTersisa = s.kursiAngka ?: 1,
                        tarif = s.tarifAngka ?: 0,
                        kendaraan = Kendaraan(s.jenis, s.plat.trim(), null),
                        catatan = s.catatan.trim().ifBlank { null },
                        titikJemput = null
                    )
                )
                draf?.hapus()
                _uiState.value = FormTebenganUiState(idTersimpan = tersimpan.id)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update { it.copy(sedangMenyimpan = false, pesanGagal = pesanUntuk(e)) }
            }
        }
    }
}
