package id.ac.itera.tebengkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LayarAsisten() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Asisten Tebengan", fontSize = 24.sp)
        Text("Nanti di Modul 9: tanya \"ada tebengan dari Way Hui jam 7?\" lalu AI mencarikan.", color = Color.Gray)
    }
}

@Composable
fun LayarProfil() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Profil", fontSize = 24.sp)
        Text("Nama, NIM, kendaraan, dan riwayat tebengan diisi nanti.", color = Color.Gray)
    }
}
