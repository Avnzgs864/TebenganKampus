package id.ac.itera.tebengkampus.data

import id.ac.itera.tebengkampus.model.Tebengan
import kotlinx.coroutines.flow.Flow

interface SumberDaftar {
    fun pantauSemua(): Flow<List<Tebengan>>
    suspend fun segarkan()
}
