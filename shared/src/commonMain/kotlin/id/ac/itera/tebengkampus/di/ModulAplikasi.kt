package id.ac.itera.tebengkampus.di

import id.ac.itera.tebengkampus.data.DriverFactory
import id.ac.itera.tebengkampus.data.PenyimpanDraf
import id.ac.itera.tebengkampus.data.Sumber
import id.ac.itera.tebengkampus.data.SumberDaftar
import id.ac.itera.tebengkampus.data.SumberDraf
import id.ac.itera.tebengkampus.data.SumberTebenganOffline
import id.ac.itera.tebengkampus.data.TebenganApi
import id.ac.itera.tebengkampus.data.buatClient
import id.ac.itera.tebengkampus.db.TebengKampusDb
import id.ac.itera.tebengkampus.ui.AsistenViewModel
import id.ac.itera.tebengkampus.ui.DaftarViewModel
import id.ac.itera.tebengkampus.ui.DetailViewModel
import id.ac.itera.tebengkampus.ui.FormTebenganViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.binds
import org.koin.dsl.module

val dataModule = module {
    single { TebengKampusDb(get<DriverFactory>().createDriver()) }
    single { buatClient() }
    single { TebenganApi(get()) }
    single { SumberTebenganOffline(get(), get()) } binds arrayOf(Sumber::class, SumberDaftar::class)
    single<PenyimpanDraf> { SumberDraf(get<TebengKampusDb>().drafQueries) }
}

val uiModule = module {
    viewModel { DaftarViewModel(get()) }
    viewModel { FormTebenganViewModel(get(), get(), getOrNull()) }
    viewModel { AsistenViewModel(get()) }
    viewModel { (id: Int) -> DetailViewModel(id, get()) }
}
