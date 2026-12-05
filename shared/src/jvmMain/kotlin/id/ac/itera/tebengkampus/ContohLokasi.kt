package id.ac.itera.tebengkampus

import id.ac.itera.tebengkampus.platform.PenyediaLokasiPalsu
import id.ac.itera.tebengkampus.platform.Titik
import id.ac.itera.tebengkampus.platform.titikJemputTerdekat
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    val palsu = PenyediaLokasiPalsu(Titik(-5.3800, 105.2990))
    val posisi = palsu.ambil()
    println("Posisi palsu: $posisi")
    println("Titik jemput terdekat: ${posisi?.let { titikJemputTerdekat(it)?.nama }}")
    palsu.hasil = null
    println("Lokasi mati: ${palsu.ambil()}, dipanggil ${palsu.dipanggil} kali")
}
