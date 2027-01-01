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

| Minggu | Tanggal Commit | Progres | Status |
| --- | --- | --- | --- |
| Week 1 | 22 Nov 2026 | Konfigurasi Git, Gradle, dan modul aplikasi; kelas Application dan konstanta; palet warna, tipografi, dan tema; utilitas format Rupiah dan tanggal; komponen UI dasar dan kartu domain; rute navigasi, bottom bar, dan kerangka layar. | Selesai |
| Week 2 | 22 Nov 2026 | DataStore untuk token JWT; DTO dan ApiService Retrofit; interceptor dan authenticator refresh token; repository autentikasi dan kontainer dependensi; ViewModel dan layar autentikasi; integrasi navigasi; dokumentasi README. | Selesai |
| Week 3 | 4 Des 2026 | CRUDS Kategori dengan validasi nama unik, pencarian, konfirmasi hapus, dan penolakan hapus jika masih dipakai produk. | Selesai |
| Week 4 | 4 Des 2026 | CRUDS Produk dengan pagination, filter kategori, Photo Picker, dan validasi harga serta stok; perbaikan ViewModel dan otorisasi peran; update README. | Selesai |
| Week 5 | 16 Des 2026 | Endpoint detail, repository, dan wiring Sesi Live; validasi form dan layar CRUDS Sesi Live. | Selesai |
| Week 6 | 16 Des 2026 | DTO, repository, dan wiring Pesanan; ViewModel dengan validasi stok dan aksi cepat status; form edit, dropdown status, dan navigasi peran. | Selesai |
| Week 7 | 30 Des 2026 | Finalisasi awal aplikasi; clear search dan filter Staf; optimasi SearchBar; validasi dan pesan error StafRepository; tema gelap; deep link navigasi. | Selesai |
| Week 8 | 30 Des 2026 | Log aktivitas pengguna; perbaikan UI detail produk; konfirmasi hapus dengan undo snackbar; update README; refactoring dan dokumentasi KDoc. | Selesai |
| Final | 1 Jan 2027 | Perbaikan error build dan bug CRUD, upload foto produk, ubah status pembayaran, dan redesign UI. | Selesai |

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
