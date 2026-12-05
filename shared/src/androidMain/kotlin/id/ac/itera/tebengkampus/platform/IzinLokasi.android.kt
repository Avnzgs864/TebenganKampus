package id.ac.itera.tebengkampus.platform

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable

@Composable
actual fun rememberMintaIzinLokasi(onHasil: (Boolean) -> Unit): () -> Unit {
    val peluncur = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { hasil ->
        onHasil(hasil.values.any { it })
    }
    return {
        peluncur.launch(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION))
    }
}
