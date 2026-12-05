package id.ac.itera.tebengkampus.ai

interface AsistenTebengan {
    val nama: String
    suspend fun sarankan(tawaran: String): Result<SaranTebengan>
}
