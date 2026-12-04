package id.ac.itera.tebengkampus.model

data class Tebengan(
    val id: Int,
    val pengemudi: String,
    val asal: String,
    val tujuan: String,
    val waktuBerangkat: String,
    val kursiTersisa: Int,
    val tarif: Int,
    val kendaraan: Kendaraan,
    val catatan: String?,
    val titikJemput: String?,
    val status: StatusTebengan = StatusTebengan.Tersedia
)

data class Kendaraan(
    val jenis: String,
    val platNomor: String,
    val warna: String?
)

sealed class StatusTebengan {
    data object Tersedia : StatusTebengan()
    data object Penuh : StatusTebengan()
    data class Berangkat(val jam: String) : StatusTebengan()
}
