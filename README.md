# Sellora - Aplikasi Manajemen Pesanan dan Rekap Omzet Penjual Live Selling

Sellora adalah aplikasi Android native untuk pelaku UMKM yang berjualan melalui live streaming di TikTok dan Shopee. Aplikasi ini dipakai untuk mencatat pesanan dari komentar live, memotong stok secara otomatis, dan merekap omzet per sesi live.

## Teknologi yang Digunakan

- Bahasa Pemrograman: Kotlin
- User Interface: Jetpack Compose & Material 3
- Arsitektur: MVVM dengan StateFlow & UiState
- Navigasi: Navigation Compose (Single NavHost)
- Jaringan & API: Retrofit, Gson Converter, OkHttp
- Penyimpanan Lokal: DataStore Preferences (token JWT), file CSV
- Backend: REST API PHP terpisah dengan database MySQL (repository `0015_API_Sellora`)

## Progres Mingguan

### Minggu 1 (22 November 2026)
- **Setup Project** (`5894bb9`, `ab7e446`, `3dec7a3`, `f065aec`): konfigurasi Git, Gradle, modul aplikasi, kelas Application, dan konstanta.
- **Pondasi UI** (`06c5d1a`, `13e1ec8`, `597f547`, `ac3ba7e`): tema, format Rupiah dan tanggal, komponen dasar dan kartu.
- **Navigasi** (`a37101e`): rute, bottom bar, dan kerangka layar.

### Minggu 2 (22 November 2026)
- **Autentikasi** (`d0d7c3a`, `7472e7a`, `ea9abc4`, `928b04b`, `060689e`): token JWT, Retrofit, refresh token, repository, ViewModel, dan layar.
- **Integrasi dan Dokumentasi** (`d61af46`, `91b4518`): navigasi, activity utama, dan README.

### Minggu 3 (4 Desember 2026)
- **Kategori** (`401a93f`): CRUDS, validasi nama unik, dan konfirmasi hapus.

### Minggu 4 (4 Desember 2026)
- **Produk** (`d518612`, `6979d6f`, `c3237b5`): CRUDS, pagination, filter, upload foto, otorisasi peran, dan README.

### Minggu 5 (16 Desember 2026)
- **Sesi Live** (`4a7bab0`, `3bbca53`): repository, validasi form, dan layar CRUDS.

### Minggu 6 (16 Desember 2026)
- **Pesanan** (`e120133`, `6593e0f`, `6b13f0e`): validasi stok, aksi cepat status, form edit, dan navigasi peran.

### Minggu 7 (30 Desember 2026)
- **Penyempurnaan** (`fdfd484`, `f29abef`, `21de2a6`, `eb1751e`): finalisasi awal, filter Staf, SearchBar, dan pesan error.
- **Tampilan dan Navigasi** (`7278ccb`, `dde47b4`): tema gelap dan deep link.

### Minggu 8 (30 Desember 2026)
- **Fitur Tambahan** (`e90294d`, `a6f16de`, `400c450`): log aktivitas, detail produk, dan undo snackbar.
- **Dokumentasi dan Refactoring** (`40e0c68`, `ffd4ac4`): README dan KDoc.

### Final (1 Januari 2027)
- **Versi Akhir** (`ed151e3`): perbaikan bug, upload foto, status pembayaran, dan redesign UI.

## Status Fitur Aplikasi

| Fitur | Status |
| --- | --- |
| Login dan Register | Selesai |
| Kategori | Selesai |
| Produk | Selesai |
| Sesi Live | Selesai |
| Pesanan | Selesai |
| Staf | Selesai |
| Rekap Omzet | Selesai |
| File lokal (foto dan ekspor CSV) | Selesai |

## Hak Akses

- **Owner**: akses penuh.
- **Staf**: melihat produk dan sesi live; mencatat, melihat, dan mengubah pesanan. Staf tidak dapat menghapus pesanan.

## Desain Antarmuka

- Warna utama indigo, latar putih hangat, permukaan kartu putih.
- Tata letak tiap layar disesuaikan dengan isinya.
- Nilai uang ditampilkan dalam format Rupiah.

## Cara Menjalankan Aplikasi

1. Jalankan Apache dan MySQL (misalnya lewat Laragon).
2. Letakkan API di `C:\laragon\www\0015_API_Sellora` dan siapkan database `sellora`.
3. Buka project di Android Studio.
4. Periksa Base URL di `util/Constants.kt` (default emulator: `http://10.0.2.2/0015_API_Sellora/api/`). Untuk HP fisik, ganti `10.0.2.2` dengan IP komputer.
5. Jalankan lewat tombol Run.
