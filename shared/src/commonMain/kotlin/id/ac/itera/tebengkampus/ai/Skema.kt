package id.ac.itera.tebengkampus.ai

import kotlinx.serialization.Serializable

@Serializable
data class Skema(
    val type: String,
    val description: String? = null,
    val enum: List<String>? = null,
    val properties: Map<String, Skema>? = null,
    val required: List<String>? = null
)

private fun teks(keterangan: String, pilihan: List<String>? = null) = Skema("STRING", keterangan, pilihan)
private fun angka(keterangan: String) = Skema("INTEGER", keterangan)

val SKEMA_SARAN = Skema(
    type = "OBJECT",
    properties = mapOf(
        "asal" to teks("tempat berangkat"),
        "tujuan" to teks("tujuan di kampus"),
        "waktu" to teks("jam berangkat format HH.mm"),
        "jenis" to teks("jenis kendaraan", listOf("Motor", "Mobil")),
        "kursi" to angka("jumlah kursi penumpang"),
        "tarif" to angka("tarif rupiah, 0 bila gratis"),
        "catatan" to teks("catatan tambahan, boleh kosong"),
        "kurang" to teks("kolom yang belum jelas, kosong bila lengkap")
    ),
    required = listOf("asal", "tujuan", "waktu", "jenis", "kursi", "tarif", "catatan", "kurang")
)
