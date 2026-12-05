package id.ac.itera.tebengkampus.data

import id.ac.itera.tebengkampus.model.Kendaraan
import id.ac.itera.tebengkampus.model.StatusTebengan
import id.ac.itera.tebengkampus.model.Tebengan
import kotlinx.serialization.Serializable

@Serializable
data class TebenganDto(
    val id: Int = 0,
    val pengemudi: String,
    val asal: String,
    val tujuan: String,
    val waktuBerangkat: String,
    val kursiTersisa: Int,
    val tarif: Int,
    val jenis: String,
    val platNomor: String,
    val warna: String? = null,
    val catatan: String? = null,
    val titikJemput: String? = null,
    val status: String = "Tersedia"
)

fun TebenganDto.keTebengan() = Tebengan(
    id = id,
    pengemudi = pengemudi,
    asal = asal,
    tujuan = tujuan,
    waktuBerangkat = waktuBerangkat,
    kursiTersisa = kursiTersisa,
    tarif = tarif,
    kendaraan = Kendaraan(jenis, platNomor, warna),
    catatan = catatan,
    titikJemput = titikJemput,
    status = when (status) {
        "Penuh" -> StatusTebengan.Penuh
        "Berangkat" -> StatusTebengan.Berangkat(waktuBerangkat)
        else -> StatusTebengan.Tersedia
    }
)

fun Tebengan.keDto() = TebenganDto(
    id = id,
    pengemudi = pengemudi,
    asal = asal,
    tujuan = tujuan,
    waktuBerangkat = waktuBerangkat,
    kursiTersisa = kursiTersisa,
    tarif = tarif,
    jenis = kendaraan.jenis,
    platNomor = kendaraan.platNomor,
    warna = kendaraan.warna,
    catatan = catatan,
    titikJemput = titikJemput,
    status = when (status) {
        StatusTebengan.Tersedia -> "Tersedia"
        StatusTebengan.Penuh -> "Penuh"
        is StatusTebengan.Berangkat -> "Berangkat"
    }
)
