package id.ac.itera.tebengkampus.ui

import org.koin.compose.viewmodel.koinViewModel
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.ac.itera.tebengkampus.ai.SaranTebengan

@Composable
fun LayarAsisten(pakaiSaran: (SaranTebengan) -> Unit, vm: AsistenViewModel = koinViewModel()) {
    val state by vm.uiState.collectAsState()
    val tawaran by vm.tawaran.collectAsState()
    Column(
        Modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Asisten Tebengan", fontSize = 24.sp)
        Text(
            "Tulis tawaranmu dengan bahasa santai, AI mengisikan form. Jangan tulis nomor HP atau data pribadi.",
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        OutlinedTextField(
            value = tawaran,
            onValueChange = vm::ubahTawaran,
            label = { Text("Contoh: besok jam 7 dari way hui ke gku 1 motor 5rb") },
            minLines = 3,
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = vm::minta,
            enabled = tawaran.isNotBlank() && state != AsistenUiState.Memuat,
            modifier = Modifier.fillMaxWidth()
        ) { Text("Isikan form dengan AI") }
        Text(vm.namaAsisten, fontSize = 12.sp, color = MaterialTheme.colorScheme.outline)
        when (val s = state) {
            AsistenUiState.Kosong -> Text("Saran AI akan muncul di sini dan tetap bisa kamu ubah di form.")
            AsistenUiState.Memuat -> Row(verticalAlignment = Alignment.CenterVertically) {
                CircularProgressIndicator(Modifier.size(24.dp))
                Text("AI sedang membaca tawaranmu", modifier = Modifier.padding(start = 12.dp))
            }
            is AsistenUiState.Saran -> KartuSaran(s.saran, pakai = { vm.pakai(pakaiSaran) }, abaikan = vm::abaikan)
            is AsistenUiState.Gagal -> Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(s.pesan, color = MaterialTheme.colorScheme.error)
                OutlinedButton(onClick = vm::minta) { Text("Coba lagi") }
            }
        }
    }
}

@Composable
fun KartuSaran(saran: SaranTebengan, pakai: () -> Unit, abaikan: () -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text("Saran AI", fontWeight = FontWeight.Bold)
            Text("${saran.asal.ifBlank { "?" }} → ${saran.tujuan.ifBlank { "?" }}", fontSize = 20.sp)
            Text("Jam ${saran.waktu.ifBlank { "?" }} · ${saran.jenis} · ${saran.kursi} kursi")
            Text(if (saran.tarif <= 0) "Gratis" else "Rp${saran.tarif}")
            if (saran.catatan.isNotBlank()) Text("Catatan: ${saran.catatan}")
            if (saran.kurang.isNotBlank()) Text("Belum jelas: ${saran.kurang}", color = MaterialTheme.colorScheme.error)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = pakai) { Text("Pakai") }
                OutlinedButton(onClick = abaikan) { Text("Abaikan") }
            }
        }
    }
}
