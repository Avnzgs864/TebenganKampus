package id.ac.itera.tebengkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.ac.itera.tebengkampus.data.PenyimpananTebengan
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
fun LayarDaftar(bukaDetail: (Int) -> Unit, bukaForm: () -> Unit) {
    val semua by PenyimpananTebengan.daftar.collectAsState()
    val tampil = urutkanUntukBeranda(semua)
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
            Text(
                "${tampil.size} tebengan belum berangkat, paling pagi di atas",
                color = Color.Gray,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            DaftarTebengan(tampil, onPilih = { bukaDetail(it.id) })
        }
    }
}
