# Sellora - Aplikasi Manajemen Pesanan dan Rekap Omzet Penjual Live Selling

Sellora adalah aplikasi Android native yang dirancang khusus untuk pelaku UMKM yang berjualan melalui live streaming di platform seperti TikTok dan Shopee. Aplikasi ini mempermudah pencatatan pesanan langsung dari komentar live, pemotongan stok secara otomatis, serta rekapitulasi omzet penjualan per sesi live.

## Teknologi yang Digunakan

- Bahasa Pemrograman: Kotlin
- User Interface: Jetpack Compose & Material 3
- Arsitektur Aplikasi: MVVM (Model-View-ViewModel) dengan StateFlow & UiState
- Navigasi: Navigation Compose (Single NavHost)
- Jaringan & API: Retrofit, Gson Converter, OkHttp Logging Interceptor
- Penyimpanan Lokal: DataStore Preferences (Penyimpanan Token JWT)
- Backend: REST API terpisah dengan database MySQL

## Progres Mingguan

| Minggu | Progres | Status |
| --- | --- | --- |
| Week 1 - Pertemuan 1 (01 Des 2026 - 07 Des 2026) | Inisialisasi project, konfigurasi Gradle, tema Material 3 kustom, komponen UI reusable, navigasi utama, serta kerangka layar aplikasi. | Selesai |
| Week 2 - Pertemuan 2 (08 Des 2026 - 14 Des 2026) | Integrasi jaringan Retrofit, autentikasi JWT login/register, interceptor & authenticator refresh token otomatis, TokenStore DataStore, serta layar Profil. | Selesai |
| Week 3 - Pertemuan 3 (15 Des 2026 - 21 Des 2026) | Implementasi fitur CRUDS Kategori lengkap beserta validasi unik nama, search, dan konfirmasi hapus. Form validasi maksimal 50 karakter, server menolak jika masih dipakai produk. (`401a93f`, `401a93f`) | Selesai |
| Week 4 - Pertemuan 4 (22 Des 2026 - 28 Des 2026) | Implementasi fitur CRUDS Produk lengkap beserta pagination, filter kategori, dan Photo Picker. Daftar 20 per halaman infinite scroll, validasi harga > 0 dan stok >= 0, unggah foto setelah simpan produk. (`d518612`, `d518612`) | Selesai |
| Week 5 - Pertemuan 5 (29 Des 2026 - 04 Jan 2027) | Implementasi fitur CRUDS Sesi Live lengkap dengan validasi tanggal/jam, filter platform & status, serta layar detail. (`commit berikutnya`) | Selesai |
| Week 6 - Pertemuan 6 (05 Jan 2027 - 11 Jan 2027) | Implementasi fitur CRUDS Pesanan lengkap dengan validasi stok, aksi cepat status pembayaran & pesanan, pagination, filter, dan ekspor. (`commit berikutnya`) | Selesai |

## Status Fitur Aplikasi

| Fitur | Status |
| --- | --- |
| Login dan Register | Tampilan dan API |
| Kategori | Selesai |
| Produk | Selesai |
| Sesi Live | Selesai |
| Pesanan | Selesai |
| Staf | Belum |
| Rekap omzet | Belum |
| File lokal (foto dan ekspor CSV) | Belum |

## Cara Menjalankan Aplikasi

1. Buka project di Android Studio.
2. Pastikan Android SDK sudah terinstal di komputer Anda.
3. Konfigurasi alamat Base URL API pada file `util/Constants.kt` (default `http://10.0.2.2:3000/api/` untuk Emulator Android).
4. Pastikan layanan backend REST API Sellora sudah berjalan pada port 3000.
5. Jalankan aplikasi pada Emulator Android atau perangkat fisik melalui tombol Run di Android Studio.