package id.ac.itera.tebengkampus.data

import id.ac.itera.tebengkampus.alamatServer
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

val BASE_URL = alamatServer()

class TebenganApi(private val client: HttpClient, private val baseUrl: String = BASE_URL) {
    suspend fun semua(): List<TebenganDto> =
        client.get("$baseUrl/tebengan").body()

    suspend fun ambil(id: Int): TebenganDto =
        client.get("$baseUrl/tebengan/$id").body()

    suspend fun kirim(baru: TebenganDto): TebenganDto =
        client.post("$baseUrl/tebengan") {
            contentType(ContentType.Application.Json)
            setBody(baru)
        }.body()

    suspend fun ubah(tebengan: TebenganDto): TebenganDto =
        client.put("$baseUrl/tebengan/${tebengan.id}") {
            contentType(ContentType.Application.Json)
            setBody(tebengan)
        }.body()
}
