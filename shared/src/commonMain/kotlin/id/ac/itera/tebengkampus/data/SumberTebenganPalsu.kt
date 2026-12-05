package id.ac.itera.tebengkampus.data

import id.ac.itera.tebengkampus.model.StatusTebengan
import id.ac.itera.tebengkampus.model.Tebengan
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class SumberTebenganPalsu : Sumber<Tebengan> {
    override suspend fun semua(): List<Tebengan> {
        delay(1000)
        return PenyimpananTebengan.daftar.value
    }

    override suspend fun ambil(id: Int): Tebengan {
        delay(1000)
        return contoh.find { it.id == id } ?: contoh.first().copy(id = id)
    }

    override fun pantau(id: Int): Flow<Tebengan> = flow {
        val awal = ambil(id).copy(kursiTersisa = 1, status = StatusTebengan.Tersedia)
        emit(awal)
        delay(1500)
        emit(awal.copy(kursiTersisa = 0, status = StatusTebengan.Penuh))
        delay(2000)
        emit(awal.copy(kursiTersisa = 0, status = StatusTebengan.Berangkat(awal.waktuBerangkat)))
    }

    override suspend fun kirim(baru: Tebengan): Tebengan {
        val id = PenyimpananTebengan.tambah(
            baru.pengemudi, baru.asal, baru.tujuan, baru.waktuBerangkat,
            baru.kursiTersisa, baru.tarif, baru.kendaraan, baru.catatan
        )
        return baru.copy(id = id)
    }

    override suspend fun ubah(item: Tebengan): Tebengan = PenyimpananTebengan.ganti(item)
}
