package id.ac.itera.tebengkampus.platform

import androidx.compose.runtime.Composable

@Composable
expect fun rememberMintaIzinLokasi(onHasil: (Boolean) -> Unit): () -> Unit
