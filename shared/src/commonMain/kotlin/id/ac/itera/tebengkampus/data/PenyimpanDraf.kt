package id.ac.itera.tebengkampus.data

import id.ac.itera.tebengkampus.db.DrafTebengan
import id.ac.itera.tebengkampus.ui.FormTebenganUiState

interface PenyimpanDraf {
    fun ambil(): DrafTebengan?
    fun simpan(s: FormTebenganUiState)
    fun hapus()
}
