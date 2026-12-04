package id.ac.itera.tebengkampus.model

fun StatusTebengan.label(): String = when (this) {
    StatusTebengan.Tersedia -> "Masih ada kursi"
    StatusTebengan.Penuh -> "Kursi penuh"
    is StatusTebengan.Berangkat -> "Berangkat pukul $jam"
}

fun Tebengan.ringkas(): String = "#$id $asal -> $tujuan, $waktuBerangkat (${kendaraan.jenis})"

fun Tebengan.tarifTeks(): String = if (tarif == 0) "Gratis" else "Rp$tarif"

fun Tebengan.titikJemputTeks(): String = titikJemput ?: asal
