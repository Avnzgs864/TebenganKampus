package id.ac.itera.tebengkampus.di

import id.ac.itera.tebengkampus.ai.AsistenGagal
import id.ac.itera.tebengkampus.ai.AsistenTebengan
import id.ac.itera.tebengkampus.data.DrafUji
import id.ac.itera.tebengkampus.data.PenyimpanDraf
import id.ac.itera.tebengkampus.data.Sumber
import id.ac.itera.tebengkampus.data.SumberDaftar
import id.ac.itera.tebengkampus.data.SumberTebenganUji
import id.ac.itera.tebengkampus.model.Tebengan
import id.ac.itera.tebengkampus.ui.AsistenViewModel
import id.ac.itera.tebengkampus.ui.DaftarViewModel
import id.ac.itera.tebengkampus.ui.DetailViewModel
import id.ac.itera.tebengkampus.ui.FormTebenganViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.core.parameter.parametersOf
import org.koin.dsl.binds
import org.koin.dsl.module
import org.koin.test.KoinTest
import org.koin.test.get
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertSame

val modulUji = module {
    single { SumberTebenganUji() } binds arrayOf(Sumber::class, SumberDaftar::class)
    single<PenyimpanDraf> { DrafUji() }
    single<AsistenTebengan> { AsistenGagal() }
}

@OptIn(ExperimentalCoroutinesApi::class)
class ModulAplikasiTest : KoinTest {
    @BeforeTest
    fun mulai() {
        Dispatchers.setMain(StandardTestDispatcher())
        startKoin { modules(uiModule, modulUji) }
    }

    @AfterTest
    fun selesai() {
        stopKoin()
        Dispatchers.resetMain()
    }

    @Test
    fun semuaViewModelDirakitKoin() {
        assertFalse(get<FormTebenganViewModel>().uiState.value.bisaSimpan)
        assertIs<DaftarViewModel>(get<DaftarViewModel>())
        assertEquals("Asisten gagal", get<AsistenViewModel>().namaAsisten)
        assertIs<DetailViewModel>(get<DetailViewModel> { parametersOf(3) })
    }

    @Test
    fun sumberDanDaftarMemakaiObjekYangSama() {
        assertSame<Any>(get<Sumber<Tebengan>>(), get<SumberDaftar>())
    }
}
