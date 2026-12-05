package id.ac.itera.tebengkampus.server

import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.install
import io.ktor.server.cio.CIO
import io.ktor.server.engine.embeddedServer
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.put
import io.ktor.server.routing.route
import io.ktor.server.routing.routing
import kotlinx.coroutines.delay
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class TebenganServer(
    val id: Int = 0,
    val pengemudi: String,
    val asal: String,
    val tujuan: String,
    val waktuBerangkat: String,
    val kursiTersisa: Int,
    val tarif: Int,
    val jenis: String,
    val platNomor: String,
    val warna: String? = null,
    val catatan: String? = null,
    val titikJemput: String? = null,
    val status: String = "Tersedia",
    val dibuatOleh: String = "server"
)

@Serializable
data class Galat(val pesan: String)

private val daftar = mutableListOf(
    TebenganServer(1, "Dimas", "Way Hui", "ITERA Gedung E", "07.15", 1, 5000, "Motor", "BE 1234 AB", "Hitam", titikJemput = "Depan Indomaret Way Hui"),
    TebenganServer(2, "Sinta", "Kedaton", "ITERA GKU 1", "06.45", 3, 10000, "Mobil", "BE 1717 CD", "Putih", catatan = "Bisa titip galon"),
    TebenganServer(3, "Raka", "Sukarame", "ITERA Labtek 3", "07.30", 1, 0, "Motor", "BE 4521 EF", catatan = "Gratis, searah", titikJemput = "Gerbang Perumahan Korpri"),
    TebenganServer(4, "Bima", "Rajabasa", "ITERA GKU 2", "08.00", 0, 8000, "Mobil", "BE 8080 GH", "Abu-abu", titikJemput = "Terminal Rajabasa", status = "Penuh"),
    TebenganServer(5, "Nadia", "Jati Agung", "ITERA Gedung F", "09.10", 1, 4000, "Motor", "BE 3030 IJ", "Merah"),
    TebenganServer(6, "Fajar", "Korpri", "ITERA Masjid", "06.30", 0, 5000, "Motor", "BE 2210 KL", status = "Berangkat"),
    TebenganServer(7, "Laras", "Way Kandis", "ITERA GKU 3", "07.50", 2, 7000, "Mobil", "BE 5656 MN", "Silver", "Ber-AC", "Alfamart Way Kandis"),
    TebenganServer(8, "Yoga", "Natar", "ITERA Gedung E", "06.15", 1, 6000, "Motor", "BE 9191 OP", "Biru", "Bawa helm sendiri"),
    TebenganServer(9, "Citra", "Antasari", "ITERA Labtek 1", "10.00", 4, 12000, "Mobil", "BE 7007 QR", "Hitam", titikJemput = "Mall Boemi Kedaton"),
    TebenganServer(10, "Hendra", "Way Halim", "ITERA GKU 1", "12.30", 1, 5000, "Motor", "BE 1122 ST")
)

fun main() {
    val port = System.getenv("PORT")?.toIntOrNull() ?: 8081
    val jeda = System.getenv("JEDA_MS")?.toLongOrNull() ?: 0L
    println("Server TebengKampus jalan di http://localhost:$port/tebengan")
    embeddedServer(CIO, port = port, host = "0.0.0.0") {
        install(ContentNegotiation) {
            json(Json { prettyPrint = true; encodeDefaults = true; explicitNulls = false; ignoreUnknownKeys = true })
        }
        routing {
            get("/") { call.respond(Galat("Server TebengKampus, buka /tebengan")) }
            route("/tebengan") {
                get {
                    delay(jeda)
                    call.respond(synchronized(daftar) { daftar.toList() })
                }
                post {
                    val baru = call.receive<TebenganServer>()
                    if (baru.pengemudi.isBlank() || baru.asal.isBlank() || baru.tujuan.isBlank() || baru.platNomor.isBlank()) {
                        call.respond(HttpStatusCode.BadRequest, Galat("pengemudi, asal, tujuan, dan plat wajib diisi"))
                        return@post
                    }
                    val tersimpan = synchronized(daftar) {
                        baru.copy(id = (daftar.maxOfOrNull { it.id } ?: 0) + 1, dibuatOleh = "server").also { daftar += it }
                    }
                    call.respond(HttpStatusCode.Created, tersimpan)
                }
                get("/{id}") {
                    delay(jeda)
                    val id = call.parameters["id"]?.toIntOrNull()
                    val tebengan = synchronized(daftar) { daftar.find { it.id == id } }
                    if (tebengan == null) call.respond(HttpStatusCode.NotFound, Galat("tebengan tidak ditemukan"))
                    else call.respond(tebengan)
                }
                put("/{id}") {
                    val id = call.parameters["id"]?.toIntOrNull()
                    val isi = call.receive<TebenganServer>()
                    val hasil = synchronized(daftar) {
                        val i = daftar.indexOfFirst { it.id == id }
                        if (i < 0) null else isi.copy(id = daftar[i].id).also { daftar[i] = it }
                    }
                    if (hasil == null) call.respond(HttpStatusCode.NotFound, Galat("tebengan tidak ditemukan"))
                    else call.respond(hasil)
                }
                delete("/{id}") {
                    val id = call.parameters["id"]?.toIntOrNull()
                    val terhapus = synchronized(daftar) { daftar.removeIf { it.id == id } }
                    call.respond(if (terhapus) HttpStatusCode.NoContent else HttpStatusCode.NotFound)
                }
            }
        }
    }.start(wait = true)
}
