package id.ac.itera.tebengkampus.platform

import kotlin.math.cos
import kotlin.math.sqrt

data class Titik(val lat: Double, val lon: Double)

data class TitikJemput(val nama: String, val titik: Titik)

interface PenyediaLokasi {
    suspend fun ambil(): Titik?
}

val DAFTAR_TITIK_JEMPUT = listOf(
    TitikJemput("Gerbang Utama ITERA", Titik(-5.3582, 105.3118)),
    TitikJemput("Halte Way Hui", Titik(-5.3712, 105.3051)),
    TitikJemput("Bundaran Korpri", Titik(-5.3825, 105.2975)),
    TitikJemput("Pasar Sukarame", Titik(-5.3880, 105.2830)),
    TitikJemput("Terminal Rajabasa", Titik(-5.3780, 105.2470)),
    TitikJemput("Simpang Natar", Titik(-5.3200, 105.2160)),
)

fun jarakKm(a: Titik, b: Titik): Double {
    val dLat = (a.lat - b.lat) * 111.0
    val dLon = (a.lon - b.lon) * 111.0 * cos(a.lat * kotlin.math.PI / 180)
    return sqrt(dLat * dLat + dLon * dLon)
}

fun titikJemputTerdekat(posisi: Titik, daftar: List<TitikJemput> = DAFTAR_TITIK_JEMPUT): TitikJemput? =
    daftar.minByOrNull { jarakKm(posisi, it.titik) }
