package id.ac.itera.tebengkampus.data

import id.ac.itera.tebengkampus.db.DrafQueries
import id.ac.itera.tebengkampus.db.DrafTebengan
import id.ac.itera.tebengkampus.ui.FormTebenganUiState

class SumberDraf(private val q: DrafQueries) : PenyimpanDraf {
    override fun ambil(): DrafTebengan? = q.ambilDraf().executeAsOneOrNull()

    override fun simpan(s: FormTebenganUiState) {
        if (s.samaDenganKosong) q.hapusDraf()
        else q.simpanDraf(s.pengemudi, s.asal, s.tujuan, s.waktu, s.jenis, s.plat, s.kursi, s.tarif, s.catatan)
    }

    override fun hapus() {
        q.hapusDraf()
    }
}
