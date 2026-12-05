package id.ac.itera.tebengkampus

actual fun alamatServer(): String = System.getenv("TEBENGKAMPUS_URL") ?: "http://localhost:8081"
