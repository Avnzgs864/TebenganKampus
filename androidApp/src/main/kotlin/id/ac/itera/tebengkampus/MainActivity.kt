package id.ac.itera.tebengkampus

import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import id.ac.itera.tebengkampus.data.DriverFactory
import id.ac.itera.tebengkampus.platform.PenyediaLokasiAndroid

private const val IZIN_JARINGAN_LOKAL = "android.permission.ACCESS_LOCAL_NETWORK"

class MainActivity : ComponentActivity() {
    private val mintaIzin = registerForActivityResult(ActivityResultContracts.RequestPermission()) { }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        if (Build.VERSION.SDK_INT >= 37 && checkSelfPermission(IZIN_JARINGAN_LOKAL) != PackageManager.PERMISSION_GRANTED) {
            mintaIzin.launch(IZIN_JARINGAN_LOKAL)
        }

        setContent {
            App(modulPlatform(DriverFactory(applicationContext), PenyediaLokasiAndroid(applicationContext), BuildConfig.GEMINI_API_KEY))
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App(modulPlatform(DriverFactory(LocalContext.current)))
}
