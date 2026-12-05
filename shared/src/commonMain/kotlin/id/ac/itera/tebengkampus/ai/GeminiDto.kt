package id.ac.itera.tebengkampus.ai

import kotlinx.serialization.Serializable

@Serializable
data class Bagian(val text: String? = null)

@Serializable
data class Konten(val parts: List<Bagian>, val role: String? = null)

@Serializable
data class KonfigurasiGenerasi(
    val responseMimeType: String = "application/json",
    val responseSchema: Skema? = null,
    val temperature: Double = 0.2
)

@Serializable
data class GeminiRequest(
    val contents: List<Konten>,
    val systemInstruction: Konten? = null,
    val generationConfig: KonfigurasiGenerasi = KonfigurasiGenerasi()
)

@Serializable
data class Kandidat(val content: Konten? = null, val finishReason: String? = null)

@Serializable
data class GeminiResponse(val candidates: List<Kandidat> = emptyList())
