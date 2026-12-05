package id.ac.itera.tebengkampus.data

import id.ac.itera.tebengkampus.db.DrafTebengan
import id.ac.itera.tebengkampus.ui.FormTebenganUiState

class DrafUji : PenyimpanDraf {
    var isi: DrafTebengan? = null

    override fun ambil() = isi

    override fun simpan(s: FormTebenganUiState) {
        isi = if (s.samaDenganKosong) null
        else DrafTebengan(1, s.pengemudi, s.asal, s.tujuan, s.waktu, s.jenis, s.plat, s.kursi, s.tarif, s.catatan)
    }

    override fun hapus() {
        isi = null
    }
}
