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

## Menjalankan

- Android: pilih konfigurasi `androidApp` di Android Studio lalu Run.
- Desktop: `./gradlew :desktopApp:run`
