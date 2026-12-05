package id.ac.itera.tebengkampus

import id.ac.itera.tebengkampus.ai.AsistenGagal
import id.ac.itera.tebengkampus.ai.AsistenGemini
import id.ac.itera.tebengkampus.ai.AsistenPalsu
import id.ac.itera.tebengkampus.ai.SaranTebengan
import id.ac.itera.tebengkampus.ai.pesanAsisten
import id.ac.itera.tebengkampus.ai.susunPrompt
import id.ac.itera.tebengkampus.ui.keForm
import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.client.engine.mock.toByteArray
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class AsistenTebenganTest {
    private var body = ""

    private fun client(status: HttpStatusCode, isi: String) = HttpClient(MockEngine { req ->
        body = req.body.toByteArray().decodeToString()
        respond(isi, status, headersOf(HttpHeaders.ContentType, "application/json"))
    }) { expectSuccess = true }

    @Test
    fun jawabanGeminiDibaca() = runBlocking {
        val isi = """{"candidates":[{"content":{"parts":[{"text":"{\"asal\":\"Way Hui\",\"tujuan\":\"ITERA GKU 1\",\"waktu\":\"07.00\",\"jenis\":\"Motor\",\"kursi\":1,\"tarif\":5000,\"catatan\":\"\",\"kurang\":\"\"}"}]}}]}"""
        val saran = AsistenGemini("k", client(HttpStatusCode.OK, isi)).sarankan("jam 7 dari way hui ke gku 1 motor 5rb").getOrThrow()
        assertEquals("07.00", saran.waktu)
        assertEquals(5000, saran.tarif)
        assertTrue("\"responseMimeType\":\"application/json\"" in body)
        assertTrue("\"INTEGER\"" in body)
    }

    @Test
    fun kuotaHabisTidakCrash() = runBlocking {
        val hasil = AsistenGemini("k", client(HttpStatusCode.TooManyRequests, "{}")).sarankan("apa saja")
        assertEquals("Kuota AI sedang habis. Coba lagi beberapa saat lagi.", pesanAsisten(hasil.exceptionOrNull()!!))
    }

    @Test
    fun gagalDanPalsu() = runBlocking {
        assertTrue(AsistenGagal().sarankan("x").isFailure)
        val saran = AsistenPalsu(0).sarankan("jam 7 dari way hui ke gku 1 motor 5rb").getOrThrow()
        assertEquals("07.00", saran.waktu)
        assertEquals(5000, saran.tarif)
        assertEquals("Way hui", saran.asal)
    }

    @Test
    fun saranMotorSelaluSatuKursi() {
        val form = SaranTebengan("Korpri", "ITERA GKU 2", "07.00", "Motor", 3, 0).keForm()
        assertEquals("1", form.kursi)
        assertEquals("", form.tarif)
    }

    @Test
    fun nomorHpDisamarkan() {
        val prompt = susunPrompt("hubungi 0800-0000-0000 ya, plat BE 1234 XY")
        assertFalse("0800" in prompt)
        assertTrue("BE 1234 XY" in prompt)
    }
}
