package id.ac.itera.tebengkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import id.ac.itera.tebengkampus.data.SumberTebenganPalsu
import id.ac.itera.tebengkampus.platform.DAFTAR_TITIK_JEMPUT
import id.ac.itera.tebengkampus.platform.rememberMintaIzinLokasi

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FormTebenganScreen(
    tersimpan: (Int) -> Unit,
    kembali: () -> Unit,
    vm: FormTebenganViewModel = viewModel { FormTebenganViewModel(SumberTebenganPalsu()) }
) {
    val state by vm.uiState.collectAsState()
    val mintaIzinLokasi = rememberMintaIzinLokasi(vm::isiDariLokasi)
    LaunchedEffect(state.idTersimpan) {
        state.idTersimpan?.let(tersimpan)
    }
    Column(
        Modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TextButton(onClick = kembali) { Text("Kembali") }
        Text("Tawarkan tebengan", fontSize = 24.sp)
        KolomTeks("Nama pengemudi", state.pengemudi, onValueChange = vm::ubahPengemudi)
        KolomTeks("Berangkat dari", state.asal, onValueChange = vm::ubahAsal)
        OutlinedButton(onClick = mintaIzinLokasi, enabled = !state.sedangCariLokasi) {
            Text(if (state.sedangCariLokasi) "Mencari lokasi" else "Pakai lokasi saya")
        }
        state.pesanLokasi?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        Text("Titik jemput${if (state.titikJemput.isBlank()) "" else ": " + state.titikJemput}")
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            DAFTAR_TITIK_JEMPUT.forEach { t ->
                FilterChip(
                    selected = state.titikJemput == t.nama,
                    onClick = { vm.pilihTitikJemput(t.nama) },
                    label = { Text(t.nama) }
                )
            }
        }
        KolomTeks("Tujuan di kampus", state.tujuan, onValueChange = vm::ubahTujuan)
        KolomTeks("Jam berangkat", state.waktu, state.galatWaktu, onValueChange = vm::ubahWaktu)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Motor", "Mobil").forEach { jenis ->
                FilterChip(
                    selected = state.jenis == jenis,
                    onClick = { vm.pilihJenis(jenis) },
                    label = { Text(jenis) }
                )
            }
        }
        KolomTeks("Plat nomor", state.plat, onValueChange = vm::ubahPlat)
        KolomTeks("Jumlah kursi", state.kursi, state.galatKursi, angka = true, onValueChange = vm::ubahKursi)
        KolomTeks("Tarif (Rp, kosongkan bila gratis)", state.tarif, state.galatTarif, angka = true, onValueChange = vm::ubahTarif)
        KolomTeks("Catatan (boleh kosong)", state.catatan, onValueChange = vm::ubahCatatan)
        Button(
            onClick = vm::simpan,
            enabled = state.bisaSimpan,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (state.sedangMenyimpan) "Menyimpan" else "Simpan tebengan")
        }
        state.pesanGagal?.let { Text(it, color = MaterialTheme.colorScheme.error) }
    }
}
