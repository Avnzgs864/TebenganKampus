package id.ac.itera.tebengkampus.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import app.cash.sqldelight.coroutines.mapToOneOrNull
import id.ac.itera.tebengkampus.db.TebenganEntity
import id.ac.itera.tebengkampus.db.TebengKampusDb
import id.ac.itera.tebengkampus.model.Tebengan
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

fun TebenganEntity.keTebengan() = TebenganDto(
    id.toInt(), pengemudi, asal, tujuan, waktuBerangkat, kursiTersisa.toInt(), tarif.toInt(),
    jenis, platNomor, warna, catatan, titikJemput, status
).keTebengan()

class SumberTebenganOffline(
    private val db: TebengKampusDb,
    private val api: TebenganApi
) : Sumber<Tebengan>, SumberDaftar {
    private val q = db.tebenganQueries

    override fun pantauSemua(): Flow<List<Tebengan>> =
        q.semua().asFlow().mapToList(Dispatchers.Default).map { daftar -> daftar.map { it.keTebengan() } }

    override suspend fun segarkan() {
        val dariServer = api.semua()
        withContext(Dispatchers.Default) {
            db.transaction {
                q.hapusSemua()
                dariServer.forEach { simpanLokal(it) }
            }
        }
    }

    override suspend fun semua(): List<Tebengan> = pantauSemua().first()

    override suspend fun ambil(id: Int): Tebengan = try {
        api.ambil(id).also { simpanLokal(it) }.keTebengan()
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        if (e.tidakDitemukan()) throw e
        q.byId(id.toLong()).executeAsOneOrNull()?.keTebengan() ?: throw e
    }

    override fun pantau(id: Int): Flow<Tebengan> =
        q.byId(id.toLong()).asFlow().mapToOneOrNull(Dispatchers.Default).filterNotNull().map { it.keTebengan() }

    override suspend fun kirim(baru: Tebengan): Tebengan =
        api.kirim(baru.keDto()).also { simpanLokal(it) }.keTebengan()

    override suspend fun ubah(item: Tebengan): Tebengan =
        api.ubah(item.keDto()).also { simpanLokal(it) }.keTebengan()

    private fun simpanLokal(d: TebenganDto) {
        q.simpan(
            d.id.toLong(), d.pengemudi, d.asal, d.tujuan, d.waktuBerangkat, d.kursiTersisa.toLong(),
            d.tarif.toLong(), d.jenis, d.platNomor, d.warna, d.catatan, d.titikJemput, d.status
        )
    }
}
