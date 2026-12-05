package id.ac.itera.tebengkampus.platform

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.location.LocationManager
import android.os.Build
import androidx.core.content.ContextCompat
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withTimeoutOrNull
import kotlin.coroutines.resume

class PenyediaLokasiAndroid(private val context: Context) : PenyediaLokasi {
    private fun punyaIzin(): Boolean = listOf(
        Manifest.permission.ACCESS_FINE_LOCATION,
        Manifest.permission.ACCESS_COARSE_LOCATION
    ).any { ContextCompat.checkSelfPermission(context, it) == PackageManager.PERMISSION_GRANTED }

    @SuppressLint("MissingPermission")
    override suspend fun ambil(): Titik? {
        if (!punyaIzin()) return null
        val lm = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
        val penyedia = lm.getProviders(true).sortedBy { if (it == LocationManager.GPS_PROVIDER) 0 else 1 }
        val terakhir = penyedia.firstNotNullOfOrNull { lm.getLastKnownLocation(it) }?.let { Titik(it.latitude, it.longitude) }
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.R) return terakhir
        val pilihan = penyedia.firstOrNull() ?: return terakhir
        val baru = withTimeoutOrNull(8_000) {
            suspendCancellableCoroutine { lanjut ->
                lm.getCurrentLocation(pilihan, null, ContextCompat.getMainExecutor(context)) { lokasi ->
                    lanjut.resume(lokasi?.let { Titik(it.latitude, it.longitude) })
                }
            }
        }
        return baru ?: terakhir
    }
}
