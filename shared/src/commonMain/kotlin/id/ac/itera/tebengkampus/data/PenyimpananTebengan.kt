package id.ac.itera.tebengkampus.data

import id.ac.itera.tebengkampus.model.Kendaraan
import id.ac.itera.tebengkampus.model.StatusTebengan
import id.ac.itera.tebengkampus.model.Tebengan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object PenyimpananTebengan {
    private val _daftar = MutableStateFlow(contoh)
    val daftar: StateFlow<List<Tebengan>> = _daftar.asStateFlow()

    fun tambah(
        pengemudi: String,
        asal: String,
        tujuan: String,
        waktu: String,
        kursi: Int,
        tarif: Int,
        kendaraan: Kendaraan,
        catatan: String?
    ): Int {
        var idBaru = 0
        _daftar.update { lama ->
            idBaru = (lama.maxOfOrNull { it.id } ?: 0) + 1
            lama + Tebengan(idBaru, pengemudi, asal, tujuan, waktu, kursi, tarif, kendaraan, catatan, null)
        }
        return idBaru
    }

    fun ganti(tebengan: Tebengan): Tebengan {
        _daftar.update { lama -> lama.map { if (it.id == tebengan.id) tebengan else it } }
        return tebengan
    }

    fun pesanKursi(id: Int) = _daftar.update { lama ->
        lama.map {
            if (it.id != id || it.status != StatusTebengan.Tersedia) it
            else {
                val sisa = it.kursiTersisa - 1
                it.copy(
                    kursiTersisa = sisa,
                    status = if (sisa <= 0) StatusTebengan.Penuh else StatusTebengan.Tersedia
                )
            }
        }
    }

    fun berangkat(id: Int) = _daftar.update { lama ->
        lama.map { if (it.id == id) it.copy(status = StatusTebengan.Berangkat(it.waktuBerangkat)) else it }
    }
}
