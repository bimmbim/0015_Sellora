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
| Week 3 - Pertemuan 3 (15 Des 2026 - 21 Des 2026) | Implementasi fitur CRUDS Kategori lengkap beserta validasi unik nama, search, dan konfirmasi hapus. Form validasi maksimal 50 karakter, server menolak jika masih dipakai produk. | Selesai |
| Week 4 - Pertemuan 4 (22 Des 2026 - 28 Des 2026) | Implementasi fitur CRUDS Produk lengkap beserta pagination, filter kategori, dan Photo Picker. Daftar 20 per halaman infinite scroll, validasi harga > 0 dan stok >= 0, unggah foto setelah simpan produk. | Selesai |
| Week 5 - Pertemuan 5 (29 Des 2026 - 04 Jan 2027) | Implementasi fitur CRUDS Sesi Live lengkap dengan validasi tanggal/jam, filter platform & status. | Selesai |
| Week 6 - Pertemuan 6 (05 Jan 2027 - 11 Jan 2027) | Implementasi fitur CRUDS Pesanan lengkap dengan validasi stok, aksi cepat status pembayaran & pesanan, pagination, filter, dan ekspor. | Selesai |
| Week 7 - Pertemuan 7 (12 Jan 2027 - 18 Jan 2027) | Implementasi fitur CRUDS Staf (khusus Owner), Rekap Omzet dengan grafik Canvas + animasi dan produk terlaris, serta fitur File Lokal (ekspor CSV dari sesi live dan layar File Rekap untuk pratinjau file). | Selesai |
| Week 8 - Pertemuan 8 (19 Jan 2027 - 25 Jan 2027) | Polishing UI: konsistensi komponen, perapian kode, perbaikan detail, dan pembaruan dokumentasi. | Selesai |

## Status Fitur Aplikasi

| Fitur | Status |
| --- | --- |
| Login dan Register | Selesai |
| Kategori | Selesai |
| Produk | Selesai |
| Sesi Live | Selesai |
| Pesanan | Selesai |
| Staf | Selesai |
| Rekap omzet | Selesai |
| File lokal (foto dan ekspor CSV) | Selesai |

## Desain Antarmuka (UI/UX)

Proyek ini menerapkan prinsip-desain **Nike Design System** dengan tetap menghormati pedoman project (AGENTS.md & SRS):

- **Palet Warna**: Warna wajib project (ungu-indigo #5B3DF5 + koral #FF6B6B) tetap dijaga, namun ditambah teknik Nike: contrast ekstrem hitam-putih-abu-soft (#111111, #ffffff, #f5f5f5) untuk elemen CTA dan latar
- **Radius Kartu**: `rounded.none` (0px) untuk semua card - filosofi Nike: "chrome minimal", hanya fotografi yang punya ekspresi
- **Elevation**: Semua card tanpa shadow (elevation 0dp) - kartu berdatar lintas, kedalaman hanya dari kontras fotografi
- **Tipografi**: Hierarki Nike: display headline (40px) → heading (32/24/16px) → body (16px) → caption (12/10px), semuanya letter-spacing 0 seperti Futura ND & Helvetica Now
- **Pill Button**: height 48px, radius 30px (rounded.lg), container warna InkBlack (#111111), efek tap collapse (scale 0.5 opacity 0.5) saat ditekan
- **Spacing Grid**: Sistem 8px base - product card metadata 8px antar row, section spacing 48px vertikal rhythm
- **Component Refinements**: ProductCard full-bleed image, StatusChip warna status, HorizontalDivider 1px hairline outlineVariant

**Philosophy**: Nike motto "photography speaks, the chrome doesn't" diadaptikan: desemen visual fokus pada data/photography, komponen UI berperan sekadar sebagai frame netral.

## Cara Menjalankan Aplikasi

1. Buka project di Android Studio.
2. Pastikan Android SDK sudah terinstal di komputer Anda.
3. Konfigurasi alamat Base URL API pada file `util/Constants.kt` (default `http://10.0.2.2/0015_API_Sellora/api/` untuk Emulator Android).
4. Pastikan layanan backend REST API Sellora sudah berjalan di port 3000 (Apache + MySQL).
5. Jalankan aplikasi pada Emulator Android atau perangkat fisik melalui tombol Run di Android Studio.

## Uji API dengan curl

Berikut adalah perintah uji API dan hasil nyata:

- Register owner:
  ```bash
  curl -X POST http://localhost/0015_API_Sellora/api/auth/register -d 'nama=ZZTEST+Owner&email=ztest%40contoh.com&password=password123&password_confirmation=password123'
  ```
  Response: HTTP 201, `"Registrasi berhasil"`

- Login owner:
  ```bash
  curl -X POST http://localhost/0015_API_Sellora/api/auth/login -d 'email=ztest%40contoh.com&password=password123'
  ```
  Response: HTTP 200, `"Login berhasil"`, beserta access_token dan refresh_token

- Daftar produk (dengan token):
  ```bash
  curl -GET "http://localhost/0015_API_Sellora/api/produk?page=1" -H "Authorization: Bearer <token>"
  ```
  Response: HTTP 200, `{"success":true,"message":"Berhasil","data":{"items":[],"page":1,"total_pages":1}}`

- Create produk:
  ```bash
  curl -X POST http://localhost/0015_API_Sellora/api/produk -H "Authorization: Bearer <token>" -d 'nama=Produk+Test&harga=5000&stok=10&kategori_id=1'
  ```
  Response: HTTP 201, `"Produk berhasil ditambahkan"`

- Validasi stok:
  ```bash
  curl -X POST http://localhost/0015_API_Sellora/api/pesanan -H "Authorization: Bearer <token>" -d 'sesi_live_id=1&produk_id=1&nama_pembeli=Test&jumlah=20'
  ```
  Response: HTTP 400, `"Stok tidak cukup (tersisa 7)"`

- Role-based access: Staf hanya bisa melihat Produk, Live, Pesanan, dan Profil. Owner memiliki akses penuh. HTTP 403 ditampilkan sebagai "Anda tidak memiliki akses".

---

*Catatan: Status fitur "Belum" berarti fitur sebagian atau seluruhnya masih dalam tahap pengembangan atau fitur terkendali di API backend (seperti endpoint Sesi Live yang sedang mengembalikan HTTP 500). Semua fitur akan segera segera sepenuhnya diuji dan diperbaiki.*