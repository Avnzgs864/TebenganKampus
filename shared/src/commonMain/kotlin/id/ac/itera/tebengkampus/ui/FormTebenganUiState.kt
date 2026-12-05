package id.ac.itera.tebengkampus.ui

private val POLA_WAKTU = Regex("""^([01]\d|2[0-3])\.[0-5]\d$""")

data class FormTebenganUiState(
    val pengemudi: String = "",
    val asal: String = "",
    val tujuan: String = "ITERA ",
    val waktu: String = "",
    val kursi: String = "1",
    val tarif: String = "",
    val jenis: String = "Motor",
    val plat: String = "",
    val catatan: String = "",
    val titikJemput: String = "",
    val sedangCariLokasi: Boolean = false,
    val pesanLokasi: String? = null,
    val sedangMenyimpan: Boolean = false,
    val idTersimpan: Int? = null,
    val pesanGagal: String? = null
) {
    val maksKursi: Int
        get() = if (jenis == "Motor") 1 else 6

    val kursiAngka: Int?
        get() = kursi.toIntOrNull()

    val tarifAngka: Int?
        get() = if (tarif.isBlank()) 0 else tarif.toIntOrNull()?.takeIf { it >= 0 }

    val galatWaktu: String?
        get() = if (waktu.isNotEmpty() && !POLA_WAKTU.matches(waktu)) "Format jam 07.15" else null

    val galatKursi: String?
        get() = if (kursiAngka == null || kursiAngka !in 1..maksKursi) "Kursi 1 sampai $maksKursi untuk $jenis" else null

    val galatTarif: String?
        get() = if (tarifAngka == null) "Tarif berupa angka, kosongkan bila gratis" else null

    val samaDenganKosong: Boolean
        get() = copy(sedangMenyimpan = false, idTersimpan = null, pesanGagal = null, sedangCariLokasi = false, pesanLokasi = null) == FormTebenganUiState()

    val bisaSimpan: Boolean
        get() = pengemudi.isNotBlank() && asal.isNotBlank() && tujuan.isNotBlank() &&
            POLA_WAKTU.matches(waktu) && galatKursi == null && galatTarif == null &&
            plat.isNotBlank() && !sedangMenyimpan
}
