package id.ac.itera.tebengkampus.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.ac.itera.tebengkampus.data.contoh
import id.ac.itera.tebengkampus.model.Tebengan
import id.ac.itera.tebengkampus.model.tarifTeks

@Composable
fun KartuTebengan(
    tebengan: Tebengan,
    onKlik: () -> Unit = {}
) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onKlik() },
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(tebengan.waktuBerangkat, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.width(16.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    "${tebengan.asal} → ${tebengan.tujuan}",
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    "${tebengan.pengemudi} · ${tebengan.kendaraan.jenis} · ${tebengan.tarifTeks()}",
                    color = Color.Gray
                )
                Text("Sisa kursi: ${tebengan.kursiTersisa}", color = Color.Gray, fontSize = 12.sp)
            }
            LabelStatus(tebengan.status)
        }
    }
}

@Preview(widthDp = 360)
@Composable
fun PratinjauKartuTebengan() = MaterialTheme {
    KartuTebengan(contoh[0])
}
