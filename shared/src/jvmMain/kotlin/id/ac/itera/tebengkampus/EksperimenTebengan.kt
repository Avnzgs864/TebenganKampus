package id.ac.itera.tebengkampus

import id.ac.itera.tebengkampus.data.SumberTebenganPalsu
import id.ac.itera.tebengkampus.model.label
import id.ac.itera.tebengkampus.model.ringkas
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    val sumber = SumberTebenganPalsu()
    println("Ambil: ${sumber.ambil(1).ringkas()}")
    sumber.pantau(1).collect {
        println("Status #${it.id}: ${it.status.label()} (kursi tersisa ${it.kursiTersisa})")
    }
}
