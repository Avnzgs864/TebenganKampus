package id.ac.itera.tebengkampus.data

import id.ac.itera.tebengkampus.model.Kendaraan
import id.ac.itera.tebengkampus.model.StatusTebengan
import id.ac.itera.tebengkampus.model.Tebengan

private val motorDimas = Kendaraan("Motor", "BE 1234 AB", "Hitam")
private val mobilSinta = Kendaraan("Mobil", "BE 1717 CD", "Putih")
private val motorRaka = Kendaraan("Motor", "BE 4521 EF", null)
private val mobilBima = Kendaraan("Mobil", "BE 8080 GH", "Abu-abu")

val contoh = listOf(
    Tebengan(1, "Dimas", "Way Hui", "ITERA Gedung E", "07.15", 1, 5000, motorDimas, null, "Depan Indomaret Way Hui"),
    Tebengan(2, "Sinta", "Kedaton", "ITERA GKU 1", "06.45", 3, 10000, mobilSinta, "Bisa titip galon", null),
    Tebengan(3, "Raka", "Sukarame", "ITERA Labtek 3", "07.30", 1, 0, motorRaka, "Gratis, searah", "Gerbang Perumahan Korpri"),
    Tebengan(4, "Bima", "Rajabasa", "ITERA GKU 2", "08.00", 0, 8000, mobilBima, null, "Terminal Rajabasa", StatusTebengan.Penuh),
    Tebengan(5, "Nadia", "Jati Agung", "ITERA Gedung F", "09.10", 1, 4000, Kendaraan("Motor", "BE 3030 IJ", "Merah"), null, null),
    Tebengan(6, "Fajar", "Korpri", "ITERA Masjid", "06.30", 0, 5000, Kendaraan("Motor", "BE 2210 KL", null), null, null, StatusTebengan.Berangkat("06.30")),
    Tebengan(7, "Laras", "Way Kandis", "ITERA GKU 3", "07.50", 2, 7000, Kendaraan("Mobil", "BE 5656 MN", "Silver"), "Ber-AC", "Alfamart Way Kandis"),
    Tebengan(8, "Yoga", "Natar", "ITERA Gedung E", "06.15", 1, 6000, Kendaraan("Motor", "BE 9191 OP", "Biru"), "Bawa helm sendiri", null),
    Tebengan(9, "Citra", "Antasari", "ITERA Labtek 1", "10.00", 4, 12000, Kendaraan("Mobil", "BE 7007 QR", "Hitam"), null, "Mall Boemi Kedaton"),
    Tebengan(10, "Hendra", "Way Halim", "ITERA GKU 1", "12.30", 1, 5000, Kendaraan("Motor", "BE 1122 ST", null), null, null),
    Tebengan(11, "Putri", "Kemiling", "ITERA Gedung F", "13.00", 2, 9000, Kendaraan("Mobil", "BE 3344 UV", "Merah"), null, null),
    Tebengan(12, "Galih", "Sukabumi", "ITERA Perpustakaan", "15.45", 1, 0, Kendaraan("Motor", "BE 5566 WX", "Hijau"), "Pulang kuliah", null)
)
