package id.ac.itera.tebengkampus.platform

import androidx.compose.runtime.Composable

@Composable
actual fun rememberMintaIzinLokasi(onHasil: (Boolean) -> Unit): () -> Unit = { onHasil(true) }
