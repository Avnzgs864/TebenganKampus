package id.ac.itera.tebengkampus.data

import id.ac.itera.tebengkampus.model.Kendaraan
import id.ac.itera.tebengkampus.model.Tebengan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flowOf

fun contohTebengan(id: Int, asal: String = "Halte Way Hui", pengemudi: String = "Bima") = Tebengan(
    id = id,
    pengemudi = pengemudi,
    asal = asal,
    tujuan = "GKU 1",
    waktuBerangkat = "07.00",
    kursiTersisa = 1,
    tarif = 5000,
    kendaraan = Kendaraan("Motor", "BE 1234 XY", null),
    catatan = null,
    titikJemput = null
)

class SumberTebenganUji(awal: List<Tebengan> = emptyList()) : Sumber<Tebengan>, SumberDaftar {
    val daftar = MutableStateFlow(awal)
    val terkirim = mutableListOf<Tebengan>()
    var gagal = false

    override fun pantauSemua() = daftar

    override suspend fun segarkan() {
        if (gagal) error("server kampus mati")
    }

    override suspend fun semua() = daftar.value
    override suspend fun ambil(id: Int) = daftar.value.first { it.id == id }
    override fun pantau(id: Int) = flowOf(daftar.value.first { it.id == id })

    override suspend fun kirim(baru: Tebengan): Tebengan {
        if (gagal) error("server kampus mati")
        val hasil = baru.copy(id = daftar.value.size + 1)
        terkirim += hasil
        daftar.value = daftar.value + hasil
        return hasil
    }

    override suspend fun ubah(item: Tebengan): Tebengan {
        if (gagal) error("server kampus mati")
        daftar.value = daftar.value.map { if (it.id == item.id) item else it }
        return item
    }
}
