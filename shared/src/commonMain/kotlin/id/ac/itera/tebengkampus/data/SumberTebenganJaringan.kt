package id.ac.itera.tebengkampus.data

import id.ac.itera.tebengkampus.model.Tebengan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class SumberTebenganJaringan(private val api: TebenganApi) : Sumber<Tebengan> {
    override suspend fun semua(): List<Tebengan> = api.semua().map { it.keTebengan() }

    override suspend fun ambil(id: Int): Tebengan = api.ambil(id).keTebengan()

    override fun pantau(id: Int): Flow<Tebengan> = flow { emit(ambil(id)) }

    override suspend fun kirim(baru: Tebengan): Tebengan = api.kirim(baru.keDto()).keTebengan()

    override suspend fun ubah(item: Tebengan): Tebengan = api.ubah(item.keDto()).keTebengan()
}
