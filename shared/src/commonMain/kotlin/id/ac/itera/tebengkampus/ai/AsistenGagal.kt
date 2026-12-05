package id.ac.itera.tebengkampus.ai

class AsistenGagal(private val pesan: String = "Asisten sedang tidak bisa dihubungi.") : AsistenTebengan {
    override val nama = "Asisten gagal"

    override suspend fun sarankan(tawaran: String): Result<SaranTebengan> =
        Result.failure(IllegalStateException(pesan))
}
