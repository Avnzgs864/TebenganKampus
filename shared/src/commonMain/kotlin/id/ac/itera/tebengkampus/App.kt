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
import androidx.lifecycle.viewmodel.compose.viewModel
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
import androidx.compose.runtime.remember
import id.ac.itera.tebengkampus.data.DriverFactory
import id.ac.itera.tebengkampus.data.SumberDraf
import id.ac.itera.tebengkampus.data.SumberTebenganOffline
import id.ac.itera.tebengkampus.data.TebenganApi
import id.ac.itera.tebengkampus.data.buatClient
import id.ac.itera.tebengkampus.db.TebengKampusDb
import id.ac.itera.tebengkampus.platform.PenyediaLokasi
import id.ac.itera.tebengkampus.ai.AsistenGemini
import id.ac.itera.tebengkampus.ai.AsistenPalsu
import id.ac.itera.tebengkampus.ai.AsistenTebengan
import id.ac.itera.tebengkampus.ui.AsistenViewModel
import id.ac.itera.tebengkampus.ui.keForm
import id.ac.itera.tebengkampus.ui.DaftarViewModel
import id.ac.itera.tebengkampus.ui.DetailViewModel
import id.ac.itera.tebengkampus.ui.FormTebenganViewModel
import id.ac.itera.tebengkampus.ui.FormTebenganScreen
import id.ac.itera.tebengkampus.ui.LayarAsisten
import id.ac.itera.tebengkampus.ui.LayarDaftar
import id.ac.itera.tebengkampus.ui.LayarDetail
import id.ac.itera.tebengkampus.ui.LayarProfil

fun pilihAsisten(kunci: String): AsistenTebengan =
    if (kunci.isBlank()) AsistenPalsu() else AsistenGemini(kunci)

@Composable
fun App(driverFactory: DriverFactory, lokasi: PenyediaLokasi? = null, kunciGemini: String = "") = MaterialTheme {
    val db = remember { TebengKampusDb(driverFactory.createDriver()) }
    val asisten = remember { pilihAsisten(kunciGemini) }
    TebengKampusApp(db, lokasi = lokasi, asisten = asisten)
}

@Composable
fun TebengKampusApp(
    db: TebengKampusDb,
    nav: NavHostController = rememberNavController(),
    sumber: SumberTebenganOffline = remember { SumberTebenganOffline(db, TebenganApi(buatClient())) },
    draf: SumberDraf = remember { SumberDraf(db.drafQueries) },
    lokasi: PenyediaLokasi? = null,
    asisten: AsistenTebengan = remember { AsistenPalsu() }
) {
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
                    vm = viewModel { DaftarViewModel(sumber) },
                    bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                    bukaForm = { nav.navigate(RuteForm) }
                )
            }
            composable<RuteDetail> { entry ->
                val id = entry.toRoute<RuteDetail>().id
                val vm = viewModel { DetailViewModel(id, sumber) }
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
                    vm = viewModel { FormTebenganViewModel(sumber, draf, lokasi) },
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
                    vm = viewModel { AsistenViewModel(asisten) },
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
