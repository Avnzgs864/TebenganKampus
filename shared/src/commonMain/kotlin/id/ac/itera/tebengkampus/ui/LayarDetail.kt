package id.ac.itera.tebengkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.ac.itera.tebengkampus.model.StatusTebengan
import id.ac.itera.tebengkampus.model.label
import id.ac.itera.tebengkampus.model.tarifTeks
import id.ac.itera.tebengkampus.model.titikJemputTeks

@Composable
fun LayarDetail(
    state: DetailUiState,
    kembali: () -> Unit,
    pesanKursi: () -> Unit = {},
    berangkat: () -> Unit = {},
    cobaLagi: () -> Unit = {}
) {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        TextButton(onClick = kembali) { Text("Kembali") }
        when (state) {
            DetailUiState.Memuat -> CircularProgressIndicator()
            DetailUiState.TidakDitemukan -> Text("Tebengan tidak ditemukan")
            is DetailUiState.Gagal -> PesanGagal(state.pesan, cobaLagi)
            is DetailUiState.Ada -> {
                val t = state.tebengan
                Text("Tebengan #${t.id}", color = Color.Gray)
                Text("${t.asal} → ${t.tujuan}", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.DateRange, contentDescription = "Jam berangkat")
                    Text(" ${t.waktuBerangkat}")
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Place, contentDescription = "Titik jemput")
                    Text(" ${t.titikJemputTeks()}")
                }
                Text("Pengemudi: ${t.pengemudi}")
                Text("Kendaraan: ${t.kendaraan.jenis} ${t.kendaraan.platNomor}${t.kendaraan.warna?.let { ", $it" } ?: ""}")
                Text("Tarif: ${t.tarifTeks()}")
                Text("Sisa kursi: ${t.kursiTersisa}")
                t.catatan?.let { Text("Catatan: $it", color = Color.Gray) }
                LabelStatus(t.status)
                Text(t.status.label())
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = pesanKursi, enabled = t.status == StatusTebengan.Tersedia) {
                        Text("Pesan 1 kursi")
                    }
                    OutlinedButton(onClick = berangkat, enabled = t.status !is StatusTebengan.Berangkat) {
                        Text("Tandai berangkat")
                    }
                }
                state.pesan?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            }
        }
    }
}
