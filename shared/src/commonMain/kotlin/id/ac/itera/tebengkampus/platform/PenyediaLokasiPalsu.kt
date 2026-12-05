package id.ac.itera.tebengkampus.platform

class PenyediaLokasiPalsu(var hasil: Titik? = null) : PenyediaLokasi {
    var dipanggil = 0
        private set

    override suspend fun ambil(): Titik? {
        dipanggil++
        return hasil
    }
}
