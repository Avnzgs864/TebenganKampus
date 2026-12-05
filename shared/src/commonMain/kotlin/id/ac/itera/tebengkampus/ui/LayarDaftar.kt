package id.ac.itera.tebengkampus.ui

import org.koin.compose.viewmodel.koinViewModel
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.ac.itera.tebengkampus.model.StatusTebengan
import id.ac.itera.tebengkampus.model.Tebengan

fun urutkanUntukBeranda(semua: List<Tebengan>): List<Tebengan> = semua
    .filter { it.status !is StatusTebengan.Berangkat }
    .sortedBy { it.waktuBerangkat }

@Composable
fun DaftarTebengan(
    semua: List<Tebengan>,
    onPilih: (Tebengan) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(semua, key = { it.id }) { tebengan ->
            KartuTebengan(tebengan, onKlik = { onPilih(tebengan) })
        }
    }
}

@Composable
fun LayarDaftar(bukaDetail: (Int) -> Unit, bukaForm: () -> Unit, vm: DaftarViewModel = koinViewModel()) {
    val state by vm.uiState.collectAsState()
    LaunchedEffect(Unit) { vm.segarkan() }
    Scaffold(
        contentWindowInsets = WindowInsets(0),
        floatingActionButton = {
            FloatingActionButton(onClick = bukaForm) {
                Icon(Icons.Default.Add, contentDescription = "Tawarkan tebengan baru")
            }
        }
    ) { padding ->
        Column(Modifier.padding(padding)) {
            Text("TebengKampus", fontSize = 28.sp, modifier = Modifier.padding(start = 16.dp, top = 16.dp))
            when (val s = state) {
                DaftarUiState.Memuat -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        CircularProgressIndicator()
                        Text("Mengambil tebengan dari server", modifier = Modifier.padding(top = 12.dp))
                    }
                }
                is DaftarUiState.Berhasil -> {
                    s.pesan?.let { PitaOffline(it, vm::segarkan) }
                    Text(
                        "${s.tebengan.size} tebengan belum berangkat, tersimpan di perangkat",
                        color = Color.Gray,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                    DaftarTebengan(s.tebengan, onPilih = { bukaDetail(it.id) })
                }
                is DaftarUiState.Gagal -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    PesanGagal(s.pesan, vm::segarkan)
                }
            }
        }
    }
}

@Composable
fun PitaOffline(teks: String, onCobaLagi: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().background(Color(0xFFF6EDCF)).padding(horizontal = 12.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(teks, Modifier.weight(1f))
        TextButton(onClick = onCobaLagi) { Text("Coba lagi") }
    }
}

@Composable
fun PesanGagal(pesan: String, onCobaLagi: () -> Unit) {
    Column(
        modifier = Modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(pesan, textAlign = TextAlign.Center)
        Button(onClick = onCobaLagi) { Text("Coba lagi") }
    }
}
