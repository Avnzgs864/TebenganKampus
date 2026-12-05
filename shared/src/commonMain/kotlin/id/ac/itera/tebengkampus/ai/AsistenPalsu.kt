package id.ac.itera.tebengkampus.ai

import kotlinx.coroutines.delay

class AsistenPalsu(private val jeda: Long = 800) : AsistenTebengan {
    override val nama = "Asisten palsu"
    val riwayat = mutableListOf<String>()

    override suspend fun sarankan(tawaran: String): Result<SaranTebengan> {
        riwayat += tawaran
        delay(jeda)
        val kecil = tawaran.lowercase()
        val jam = Regex("""jam\s*(\d{1,2})(?:[.:](\d{2}))?""").find(kecil)
        val waktu = jam?.let { "${it.groupValues[1].padStart(2, '0')}.${it.groupValues[2].ifEmpty { "00" }}" }.orEmpty()
        val asal = Regex("""dari\s+([a-z ]+?)(?=\s+ke\s|$)""").find(kecil)?.groupValues?.get(1)?.trim().orEmpty()
        val tujuan = Regex("""ke\s+([a-z0-9 ]+?)(?=\s+(motor|mobil|jam)|,|$)""").find(kecil)?.groupValues?.get(1)?.trim().orEmpty()
        val jenis = if ("mobil" in kecil) "Mobil" else "Motor"
        val tarif = Regex("""(\d+)\s*rb""").find(kecil)?.groupValues?.get(1)?.toInt()?.times(1000) ?: 0
        val kurang = listOfNotNull("asal".takeIf { asal.isEmpty() }, "tujuan".takeIf { tujuan.isEmpty() }, "waktu".takeIf { waktu.isEmpty() })
        return Result.success(
            SaranTebengan(
                asal = asal.replaceFirstChar { it.uppercase() },
                tujuan = tujuan.uppercase().let { if (it.startsWith("ITERA")) it else "ITERA $it" }.takeIf { tujuan.isNotEmpty() }.orEmpty(),
                waktu = waktu,
                jenis = jenis,
                kursi = 1,
                tarif = tarif,
                catatan = "",
                kurang = kurang.joinToString(", ")
            )
        )
    }
}
