package id.ac.itera.tebengkampus.ai

import kotlinx.serialization.Serializable

@Serializable
data class SaranTebengan(
    val asal: String,
    val tujuan: String,
    val waktu: String,
    val jenis: String,
    val kursi: Int,
    val tarif: Int,
    val catatan: String = "",
    val kurang: String = ""
)
