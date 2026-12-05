package id.ac.itera.tebengkampus

import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import id.ac.itera.tebengkampus.nav.RuteAsisten
import id.ac.itera.tebengkampus.nav.RuteBeranda
import id.ac.itera.tebengkampus.nav.RuteDetail
import id.ac.itera.tebengkampus.nav.RuteForm
import id.ac.itera.tebengkampus.nav.RuteProfil
import id.ac.itera.tebengkampus.nav.TAB
import id.ac.itera.tebengkampus.nav.pindahTab
import id.ac.itera.tebengkampus.data.DriverFactory
import id.ac.itera.tebengkampus.data.PenyimpanDraf
import id.ac.itera.tebengkampus.di.dataModule
import id.ac.itera.tebengkampus.di.uiModule
import org.koin.compose.KoinApplication
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.module.Module
import org.koin.core.parameter.parametersOf
import org.koin.dsl.koinConfiguration
import org.koin.dsl.module
import id.ac.itera.tebengkampus.platform.PenyediaLokasi
import id.ac.itera.tebengkampus.ai.AsistenGemini
import id.ac.itera.tebengkampus.ai.AsistenPalsu
import id.ac.itera.tebengkampus.ai.AsistenTebengan
import id.ac.itera.tebengkampus.ui.keForm
import id.ac.itera.tebengkampus.ui.DetailViewModel
import id.ac.itera.tebengkampus.ui.FormTebenganScreen
import id.ac.itera.tebengkampus.ui.LayarAsisten
import id.ac.itera.tebengkampus.ui.LayarDaftar
import id.ac.itera.tebengkampus.ui.LayarDetail
import id.ac.itera.tebengkampus.ui.LayarProfil

fun pilihAsisten(kunci: String): AsistenTebengan =
    if (kunci.isBlank()) AsistenPalsu() else AsistenGemini(kunci)

fun modulPlatform(driverFactory: DriverFactory, lokasi: PenyediaLokasi? = null, kunciGemini: String = "") = module {
    single { driverFactory }
    lokasi?.let { l -> single { l } }
    single { pilihAsisten(kunciGemini) }
}

@Composable
fun App(modulPlatform: Module) = MaterialTheme {
    KoinApplication(configuration = koinConfiguration { modules(dataModule, uiModule, modulPlatform) }) {
        TebengKampusApp()
    }
}

@Composable
fun TebengKampusApp(nav: NavHostController = rememberNavController()) {
    val draf = koinInject<PenyimpanDraf>()
    Scaffold(bottomBar = {
        NavigationBar {
            val entry by nav.currentBackStackEntryAsState()
            TAB.forEach { tab ->
                NavigationBarItem(
                    selected = entry?.destination?.hasRoute(tab.rute::class) == true,
                    onClick = { pindahTab(nav, tab.rute) },
                    icon = { Icon(tab.ikon, contentDescription = null) },
                    label = { Text(tab.label) }
                )
            }
        }
    }) { padding ->
        NavHost(nav, startDestination = RuteBeranda, modifier = Modifier.padding(padding)) {
            composable<RuteBeranda> {
                LayarDaftar(
                    bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                    bukaForm = { nav.navigate(RuteForm) }
                )
            }
            composable<RuteDetail> { entry ->
                val id = entry.toRoute<RuteDetail>().id
                val vm = koinViewModel<DetailViewModel> { parametersOf(id) }
                val state by vm.uiState.collectAsState()
                LayarDetail(
                    state,
                    kembali = { nav.popBackStack() },
                    pesanKursi = vm::pesanKursi,
                    berangkat = vm::berangkat,
                    cobaLagi = vm::muat
                )
            }
            composable<RuteForm> {
                FormTebenganScreen(
                    tersimpan = { idBaru ->
                        nav.navigate(RuteDetail(idBaru)) {
                            popUpTo<RuteBeranda>()
                            launchSingleTop = true
                        }
                    },
                    kembali = { nav.popBackStack() }
                )
            }
            composable<RuteAsisten> {
                LayarAsisten(
                    pakaiSaran = { saran ->
                        draf.simpan(saran.keForm())
                        nav.navigate(RuteForm)
                    }
                )
            }
            composable<RuteProfil> { LayarProfil() }
        }
    }
}
