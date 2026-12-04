package id.ac.itera.tebengkampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.ac.itera.tebengkampus.model.StatusTebengan

@Composable
fun LabelStatus(status: StatusTebengan) {
    val (teks, warna) = when (status) {
        StatusTebengan.Tersedia -> "Tersedia" to Color(0xFFDCEFD6)
        StatusTebengan.Penuh -> "Penuh" to Color(0xFFF6EDCF)
        is StatusTebengan.Berangkat -> "Berangkat" to Color(0xFFE6E2D6)
    }
    Text(
        text = teks,
        fontSize = 12.sp,
        modifier = Modifier
            .background(warna, RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 4.dp)
    )
}
