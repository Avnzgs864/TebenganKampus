# TebengKampus

Aplikasi Kotlin Multiplatform (Android dan Desktop) untuk mencari dan menawarkan tebengan ke kampus ITERA.
Proyek kelompok mata kuliah IF25-22017 Pengembangan Aplikasi Mobile.

## Anggota dan pembagian kerja

| Nama | NIM | Bagian |
|---|---|---|
| Refin Agus Saaputra | 124140126 | Model data, sumber palsu, penyimpanan, navigasi (`model/`, `data/`, `App.kt`, `nav/Rute.kt`, `EksperimenTebengan.kt`) |
| Yowen Daniel | 124140120 | Layar daftar dan detail (`KartuTebengan.kt`, `LabelStatus.kt`, `LayarDaftar.kt`, `LayarDetail.kt`, `DetailViewModel.kt`) |
| Hania Syakira | 124140114 | Form dan ViewModel (`KolomTeks.kt`, `FormTebenganUiState.kt`, `FormTebenganViewModel.kt`, `FormTebenganScreen.kt`, `LayarLain.kt`) |

## Checkpoint minggu 2: model data dan sumber palsu

- Entitas utama `Tebengan` dan entitas pendukung `Kendaraan` di `shared/src/commonMain/.../model/Tebengan.kt`.
- Sealed class `StatusTebengan`: `Tersedia`, `Penuh`, `Berangkat(jam)`.
- Kolom nullable hanya yang memang boleh kosong: `Tebengan.catatan`, `Tebengan.titikJemput`, `Kendaraan.warna`.
- `SumberTebenganPalsu : Sumber<Tebengan>` dengan `delay` dan `Flow` perubahan status.
- `EksperimenTebengan.kt` (jvmMain) mencetak perubahan status:

```
Ambil: #1 Way Hui -> ITERA Gedung E, 07.15 (Motor)
Status #1: Masih ada kursi (kursi tersisa 1)
Status #1: Kursi penuh (kursi tersisa 0)
Status #1: Berangkat pukul 07.15 (kursi tersisa 0)
```

## Checkpoint minggu 3: layar daftar

- `KartuTebengan` dengan `LabelStatus` dari sealed class.
- `LazyColumn` berisi 12 data contoh.
- Hanya tebengan yang belum berangkat, diurutkan dari jam paling pagi (`filter` dan `sortedBy`).
- FAB "Tawarkan tebengan baru".

<img src="docs/screenshots/1-daftar.png" width="260">

## Checkpoint minggu 4: form dan ViewModel

- `FormTebenganScreen` memakai `KolomTeks` tanpa state untuk semua kolom.
- `FormTebenganUiState` dengan `bisaSimpan` yang dihitung: jam harus format `07.15`, kursi 1 untuk motor dan 1 sampai 6 untuk mobil, tarif angka (kosong berarti gratis).
- `FormTebenganViewModel` dengan `MutableStateFlow` private dan `StateFlow` publik.
- Data baru masuk `PenyimpananTebengan` dan langsung tampil di daftar.

| Form | Daftar setelah data ditambah |
|---|---|
| <img src="docs/screenshots/3-form.png" width="260"> | <img src="docs/screenshots/6-daftar-setelah-tambah.png" width="260"> |

## Checkpoint minggu 5: navigasi

Lima rute bertipe di `nav/Rute.kt`, tiga tab memakai `pindahTab` (popUpTo + saveState, launchSingleTop, restoreState).

### Peta navigasi

```
                 ┌──────────────── NavigationBar ────────────────┐
                 │                                               │
          ┌──────▼──────┐        ┌──────────────┐        ┌───────▼──────┐
          │ RuteBeranda │        │ RuteAsisten  │        │  RuteProfil  │
          │ daftar      │        │ fitur AI     │        │ profil       │
          └──┬───────┬──┘        └──────────────┘        └──────────────┘
   ketuk kartu│       │FAB +
   bawa id    │       │tanpa data
     ┌────────▼───┐ ┌─▼─────────┐
     │ RuteDetail │ │ RuteForm  │
     │ (id: Int)  │◄┤ simpan    │  setelah simpan: navigate(RuteDetail(idBaru))
     └────────────┘ └───────────┘  dengan popUpTo<RuteBeranda>, form dibuang dari back stack
```

| Rute | Layar | Dibuka dari | Data yang dibawa |
|---|---|---|---|
| `RuteBeranda` | Daftar tebengan | Tab Beranda, layar pertama | - |
| `RuteDetail(id)` | Detail satu tebengan | Ketuk kartu di daftar, atau setelah simpan form | `id: Int` |
| `RuteForm` | Tawarkan tebengan | FAB di daftar | - |
| `RuteAsisten` | Fitur AI (Modul 9) | Tab Asisten | - |
| `RuteProfil` | Profil | Tab Profil | - |

`DetailViewModel(id)` memuat datanya sendiri dari `PenyimpananTebengan` dengan `map` dan `stateIn`, dengan tiga keadaan `Memuat`, `Ada`, dan `TidakDitemukan`. Tombol "Pesan 1 kursi" mengurangi kursi, dan status berubah menjadi Penuh saat kursi habis.

### Tangkapan layar kelima layar

| Daftar | Detail | Form | Asisten | Profil |
|---|---|---|---|---|
| <img src="docs/screenshots/1-daftar.png" width="150"> | <img src="docs/screenshots/2-detail.png" width="150"> | <img src="docs/screenshots/3-form.png" width="150"> | <img src="docs/screenshots/4-asisten.png" width="150"> | <img src="docs/screenshots/5-profil.png" width="150"> |

## Checkpoint minggu 6: jaringan dan REST API

Data tebengan sekarang diambil dari mock server Ktor di modul [`server`](server), bukan lagi dari daftar di memori.

### Alamat API

| Dijalankan dari | Alamat |
|---|---|
| Emulator Android | `http://10.0.2.2:8081/tebengan` |
| Desktop | `http://localhost:8081/tebengan` (bisa diganti lewat variabel `TEBENGKAMPUS_URL`) |

Server dijalankan dengan `./gradlew :server:run`. Variabel `PORT` mengganti port, dan `JEDA_MS=4000` memberi jeda supaya keadaan memuat kelihatan.

| Method | Path | Fungsi | Respons |
|---|---|---|---|
| GET | /tebengan | ambil semua tebengan | 200 |
| GET | /tebengan/{id} | ambil satu tebengan | 200 atau 404 |
| POST | /tebengan | tawarkan tebengan baru | 201 atau 400 |
| PUT | /tebengan/{id} | ubah tebengan, dipakai untuk pesan kursi dan tandai berangkat | 200 atau 404 |
| DELETE | /tebengan/{id} | hapus tebengan | 204 atau 404 |

### Bagian kode

- `TebenganDto` (`@Serializable`) dengan `keTebengan()` dan `keDto()`. Status dikirim sebagai teks `Tersedia`, `Penuh`, atau `Berangkat`.
- `buatClient()` memakai ContentNegotiation dengan `ignoreUnknownKeys`, HttpTimeout 10 detik, dan `expectSuccess`. Engine OkHttp di Android dan CIO di desktop.
- `TebenganApi` berisi GET semua, GET satu, POST, dan PUT.
- `SumberTebenganJaringan : Sumber<Tebengan>`, sedangkan `SumberTebenganPalsu` tetap ada untuk percobaan.
- `DaftarUiState` berupa sealed interface dengan tiga keadaan, `Memuat`, `Berhasil`, dan `Gagal`. Pesan error berasal dari `pesanUntuk(e)`, lengkap dengan tombol Coba lagi.
- Form dan detail juga lewat server. Kalau kirim gagal, isi form tetap ada dan pesan error tampil.
- Manifest berisi izin INTERNET, `network_security_config` untuk HTTP ke 10.0.2.2, dan izin `ACCESS_LOCAL_NETWORK` yang diminta saat aplikasi dibuka (wajib di Android 17).

| Memuat | Berhasil | Gagal (mode pesawat) | Setelah Coba lagi | Detail, pesan kursi lewat PUT |
|---|---|---|---|---|
| <img src="docs/screenshots/7-memuat.png" width="150"> | <img src="docs/screenshots/8-berhasil-dari-server.png" width="150"> | <img src="docs/screenshots/9-gagal-mode-pesawat.png" width="150"> | <img src="docs/screenshots/10-coba-lagi-berhasil.png" width="150"> | <img src="docs/screenshots/11-detail-pesan-kursi.png" width="150"> |

## Checkpoint minggu 7: penyimpanan lokal dan offline-first

Daftar tebengan sekarang disimpan di database SQLite lewat SQLDelight, jadi aplikasi tetap bisa dipakai dalam mode pesawat.

### Data aplikasi dan rencana tempat simpannya

| Data | Tempat | Alasan |
|---|---|---|
| Daftar tebengan dari server | Database (SQLDelight) | banyak baris, perlu diurutkan dan dicari per id |
| Draf form tawarkan tebengan | Database (tabel `DrafTebengan`) | isinya beberapa kolom dan harus selamat walau aplikasi ditutup |
| Nama pengemudi terakhir | Preferensi (DataStore) | satu nilai kecil |
| Pilihan tema dan filter jenis kendaraan | Preferensi (DataStore) | pengaturan sederhana berupa kunci dan nilai |
| Foto profil pengemudi | Berkas | data biner yang besar, cukup simpan path-nya |

### Bagian kode

- `Tebengan.sq` berisi tabel `TebenganEntity` dengan query `semua`, `byId`, `simpan` (INSERT OR REPLACE), dan `hapusSemua`.
- `Draf.sq` berisi tabel `DrafTebengan` dengan satu baris tetap (id 1).
- `DriverFactory` dibuat dengan expect/actual. Android memakai `AndroidSqliteDriver` (berkas `tebengkampus.db`), desktop memakai `JdbcSqliteDriver` ke berkas `~/.tebengkampus/tebengkampus.db`.
- `SumberTebenganOffline` menjadikan database sebagai satu-satunya sumber data untuk layar. `pantauSemua()` mengembalikan Flow dari database, sedangkan `segarkan()` mengambil dari server dulu, baru menghapus dan menulis ulang tabel dalam satu transaksi. Kalau server gagal, isi database tidak tersentuh.
- `DaftarViewModel` menggabungkan Flow database dengan status segarkan. Kalau gagal tapi data lokal ada, layar tetap menampilkan daftar dengan pita kuning "Offline. Menampilkan tebengan terakhir."
- `FormTebenganViewModel` menyimpan draf otomatis dengan `debounce(500)`, memuat draf saat form dibuka, dan menghapusnya setelah tebengan berhasil terkirim.

| Online | Mode pesawat, aplikasi dibuka ulang | Draf diketik | Draf kembali setelah aplikasi ditutup paksa |
|---|---|---|---|
| <img src="docs/screenshots/m7-a-online-daftar.png" width="150"> | <img src="docs/screenshots/m7-b-mode-pesawat-daftar-tetap-tampil.png" width="150"> | <img src="docs/screenshots/m7-c-draf-diketik.png" width="150"> | <img src="docs/screenshots/m7-d-draf-kembali-setelah-dibuka-ulang.png" width="150"> |

## Checkpoint minggu 8: fitur khusus platform

Fitur yang dipilih kelompok adalah lokasi untuk mengisi titik jemput. Pengemudi menekan "Pakai lokasi saya", aplikasi membaca posisi, lalu memilih titik jemput terdekat dari daftar titik jemput di sekitar ITERA.

### Ketersediaan fitur per platform

| Fitur | Android | iOS | Desktop |
|---|---|---|---|
| Lokasi (GPS) | ada, lewat `LocationManager` dan izin `ACCESS_FINE_LOCATION` / `ACCESS_COARSE_LOCATION` | ada, lewat Core Location (belum dibuat karena butuh Mac) | tidak ada GPS, pengguna memilih titik jemput dari daftar |
| Izin runtime | dialog izin sistem, bisa ditolak | dialog izin sistem | tidak perlu izin |
| Notifikasi tebengan | ada, lewat `NotificationManager` | ada | ada, lewat notifikasi tray |
| Kamera foto kendaraan | ada | ada | tidak umum, diganti pilih berkas |

### Pola yang dipakai

| Kebutuhan | Pola | Alasan |
|---|---|---|
| Membaca lokasi | interface `PenyediaLokasi` + implementasi per platform yang disuntik dari `MainActivity` dan `main.kt` | butuh `Context` di Android dan perlu versi palsu untuk percobaan |
| Versi palsu | `PenyediaLokasiPalsu(hasil)` yang mencatat jumlah panggilan | menguji logika titik jemput tanpa GPS |
| Minta izin lokasi | `expect fun rememberMintaIzinLokasi()` | butuh composable launcher yang hanya ada di Android, desktop langsung mengembalikan izin |
| Hitung titik jemput terdekat | fungsi biasa di commonMain (`titikJemputTerdekat`) | murni hitungan, sama di semua platform |

### Alur izin

1. Izin diberikan: kolom "Berangkat dari" dan titik jemput langsung terisi titik terdekat.
2. Izin ditolak: muncul pesan "Izin lokasi ditolak. Pilih titik jemput dari daftar.", lalu pengguna memilih chip titik jemput secara manual.
3. Desktop: `PenyediaLokasiDesktop` mengembalikan `null`, jadi pengguna memilih titik jemput dari daftar.

| Dialog izin | Diizinkan, terisi otomatis | Ditolak | Pilih manual |
|---|---|---|---|
| <img src="docs/screenshots/m8-a-minta-izin-lokasi.png" width="150"> | <img src="docs/screenshots/m8-b-lokasi-diizinkan-titik-jemput-terdekat.png" width="150"> | <img src="docs/screenshots/m8-c-izin-lokasi-ditolak-pilih-manual.png" width="150"> | <img src="docs/screenshots/m8-d-titik-jemput-dipilih-manual.png" width="150"> |

Klip rekaman layar: [izin diberikan](docs/screenshots/m8-klip-lokasi-diizinkan.mp4) dan [izin ditolak](docs/screenshots/m8-klip-lokasi-ditolak.mp4).

## Menjalankan

- Server: `./gradlew :server:run`
- Android: pilih konfigurasi `androidApp` di Android Studio lalu Run.
- Desktop: `./gradlew :desktopApp:run`
