# AGENTS.md - ProjectAkhirPAM (Sellora, repo mobile)

Baca seluruh file ini sebelum mengerjakan apa pun. Ketentuan dosen (bagian 2) bersifat WAJIB, karena pelanggarannya bisa membuat nilai 0 atau dikurangi 50%.

## 1. Identitas project
- Project Android Studio: ProjectAkhirPAM. Nama aplikasi yang tampil: Sellora.
- Application ID: com.bimabaraja.sellora. Bahasa Kotlin. minSdk 26, targetSdk dan compileSdk terbaru yang stabil.
- Seluruh teks aplikasi memakai Bahasa Indonesia.
- Pemilik: Bima Baraja (NIM 20240140015), mahasiswa Teknologi Informasi UMY. Project individu untuk mata kuliah Pengembangan Aplikasi Mobile (project akhir).
- Dua repository GitHub terpisah: mobile = 0015_Sellora (repo INI), API = 0015_API_Sellora. Backend REST API dan MySQL ada di repo API, jangan membuat kode backend di repo ini.
- Ringkasan: Sellora adalah aplikasi untuk pelaku UMKM yang berjualan lewat live streaming (TikTok atau Shopee). Aplikasi mencatat pesanan dari kolom komentar live, mengurangi stok otomatis, dan merekap omzet per sesi live. Setiap pesanan terikat ke satu Sesi Live. Tema G'Form: UMKM.

## 2. Ketentuan dosen (WAJIB)
1. UI hanya Jetpack Compose. Dilarang layout XML, Fragment, ViewBinding, atau View system. XML yang boleh ada hanya yang tidak terhindarkan (AndroidManifest, theme dasar).
2. Perpindahan layar hanya memakai Navigation Compose (satu NavHost).
3. Arsitektur wajib MVVM. State terpisah dari UI: ViewModel + StateFlow + UiState. Composable tidak boleh memanggil API langsung.
4. DILARANG memakai Room. Jangan memakai SQLite atau database lokal lain untuk data bisnis. Penyimpanan lokal hanya untuk token (DataStore) dan file (foto dan CSV).
5. Data berasal dari REST API buatan sendiri (database MySQL di backend). Aplikasi melakukan request dan parsing JSON dengan Retrofit.
6. Autentikasi: login, register, access token JWT, dan refresh token.
7. Otorisasi: role-based UI. Dua peran: Owner dan Staf.
8. Minimal 4 entitas data yang saling terhubung dan tampil di UI. Di project ini ada 5: User, Kategori, Produk, Sesi Live, Pesanan.
9. Wajib 5 fitur dengan CRUDS penuh (Create, Read, Update, Delete, Search): Kategori, Produk, Sesi Live, Pesanan, Staf.
10. File storage: aplikasi harus menyimpan DAN membaca file lokal (foto produk dari galeri, ekspor CSV rekap, dan layar File Rekap untuk membacanya).
11. UI/UX matang dan hanya memakai Jetpack Compose.
12. Tidak boleh hardcode data. Semua data bisnis berasal dari API. Boleh ada label dan teks antarmuka tetap.
13. Penilaian: fitur wajib berjalan, navigasi dan alur jelas, form punya validasi, tidak crash saat demo, MVVM benar, kode rapi dan konsisten.
14. Project HARUS sama dengan SRS dan spesifikasi di bagian 4. JANGAN menambah fitur di luar daftar (payment gateway, chat, notifikasi, keuntungan bersih, stok menipis, multi-toko). Kualitas dicapai lewat desain dan kerapian, bukan fitur baru. Jika ada ide fitur tambahan, tanyakan dulu dan jangan dikerjakan sendiri.

## 3. Aturan kerja agent
- Kerjakan HANYA yang diminta di pesan saat ini. Jangan lompat ke tahap berikutnya sendiri.
- Git: boleh perintah yang hanya MEMBACA (git log, git status, git diff, git show). DILARANG perintah yang mengubah (add, commit, push, pull, checkout, switch, reset, rebase, merge, stash, init, dan sejenisnya). Saya commit manual lewat Android Studio.
- Jangan menghapus atau mengubah file di luar cakupan tugas. Jika ragu, tanya dulu.
- Setiap tugas selesai harus bisa di-build tanpa error. Jika ada error, perbaiki dulu sebelum melapor.
- Dependency lewat version catalog (gradle/libs.versions.toml). Pakai Compose BOM + Material 3, Navigation Compose, lifecycle-viewmodel-compose, Retrofit + Gson converter + OkHttp (logging interceptor), DataStore Preferences, Coil Compose, kotlinx-coroutines. Dependency injection MANUAL lewat satu AppContainer. Jangan memakai Hilt, KSP, atau Room.
- Kode rapi: nama deskriptif, tiap fitur punya Screen, ViewModel, UiState, dan Repository sendiri. Komentar singkat berbahasa Indonesia pada logika penting.
- Jawaban dan laporan dalam Bahasa Indonesia, singkat. Di akhir tiap tugas tulis: file yang dibuat atau diubah (path), hasil build, dan cara mengujinya.
- Saya harus bisa menjelaskan kode ini saat wawancara dosen. Hindari trik yang rumit dan pilih solusi yang mudah dipahami.
- Jangan mengarang fakta (hash commit, tanggal, hasil pengujian). Jika tidak tahu atau tidak bisa memverifikasi, tulis apa adanya.

## 4. Spesifikasi fungsional
PERAN
- Owner: semua fitur.
- Staf: lihat dan cari Produk, lihat dan cari Sesi Live, buat, lihat, cari, dan ubah Pesanan, serta Profil. Staf TIDAK boleh menghapus pesanan, mengelola kategori, produk, sesi live, staf, atau melihat rekap.
- Register publik hanya membuat akun Owner. Akun Staf hanya dibuat Owner lewat menu Staf.
- Backend juga memeriksa peran. Aplikasi menampilkan menu sesuai peran dan menangani HTTP 403 dengan pesan "Anda tidak memiliki akses".

NAVIGASI
- Setelah login: bottom navigation. Owner: Produk, Live, Pesanan, Rekap, Profil. Staf: Produk, Live, Pesanan, Profil.
- Kategori, Staf, dan File Rekap (khusus Owner) dibuka dari halaman Profil, bagian "Kelola".
- Bottom bar disembunyikan di layar form dan detail.
- Jika token ada, langsung ke layar utama sesuai peran. Jika refresh gagal, kembali ke Login.

AUTENTIKASI
- Register: nama, email, password (minimal 8), konfirmasi password. Jika email sudah ada: "Email sudah terdaftar".
- Login: email dan password. Jika salah: "Email atau password salah".
- Access token (berlaku 15 menit) dikirim lewat header "Authorization: Bearer ...". Refresh token berlaku 7 hari. Jika menerima 401, OkHttp Authenticator memanggil auth/refresh satu kali (aman terhadap request paralel), mengulang request, dan jika gagal membersihkan token lalu ke Login.
- Simpan access token, refresh token, dan data user (id, nama, email, role) di DataStore.
- Logout: panggil auth/logout lalu hapus data lokal.

KATEGORI (CRUDS, Owner)
- Field: nama_kategori (wajib, maks 50, unik), deskripsi (opsional). Search nama. Hapus dengan konfirmasi. Jika masih dipakai produk, server menolak dengan pesan "Kategori masih dipakai oleh produk" (tampilkan pesan dari server).

PRODUK (CRUDS, Owner kelola, Staf hanya lihat dan cari)
- Field: nama (wajib, maks 100), kategori (wajib, dropdown), harga (bilangan bulat > 0), stok (bilangan bulat >= 0), deskripsi (opsional), foto (opsional).
- Daftar: foto kecil, nama, kategori, harga format Rupiah, stok. Pagination 20 per halaman (infinite scroll). Search nama dan filter kategori.
- Foto dipilih dengan Photo Picker (ActivityResultContracts.PickVisualMedia). Validasi JPG atau PNG dan maks 2 MB. Alur: simpan produk dulu, lalu unggah foto ke endpoint foto (multipart).
- Jika produk dihapus tapi sudah dipakai pesanan, tampilkan pesan dari server "Produk sudah dipakai pada pesanan".

SESI LIVE (CRUDS, Owner kelola, Staf hanya lihat dan cari)
- Field: judul (wajib, maks 100), platform (TikTok atau Shopee), tanggal, jam_mulai (wajib), jam_selesai (opsional, tidak boleh lebih awal dari jam mulai), status (Direncanakan, Berlangsung, Selesai), catatan (opsional).
- Daftar dari tanggal terbaru. Search judul dan filter platform dan status.
- Detail sesi: jumlah pesanan, total omzet sesi, dan daftar pesanan sesi itu. Ada tombol "Tambah Pesanan" (sesi terisi otomatis) dan tombol "Ekspor Rekap" (khusus Owner).
- Hapus ditolak server jika sesi sudah punya pesanan: "Sesi live sudah memiliki pesanan".

PESANAN (CRUDS, Owner dan Staf; hapus hanya Owner)
- Create: sesi live (wajib), produk (wajib), nama_pembeli (wajib, maks 100), jumlah (bilangan bulat >= 1), catatan (opsional). Satu pesanan = satu produk. Pesanan boleh dicatat di sesi live berstatus apa pun.
- Form menampilkan stok produk terpilih. Jika jumlah > stok: error "Stok tidak cukup (tersisa X)". Total harga ditampilkan otomatis (harga x jumlah) sebelum disimpan. Server menyimpan harga_satuan saat pesanan dibuat.
- Status awal: pembayaran "Belum Dibayar", pesanan "Baru". Status pembayaran: Belum Dibayar atau Dibayar. Status pesanan: Baru, Dikemas, Dikirim, Selesai, Batal.
- Update: nama pembeli, jumlah, catatan, status pembayaran, status pesanan. Produk dan sesi live TIDAK bisa diubah. Pesanan Batal tidak bisa diubah lagi. Pembatalan mengembalikan stok (dihitung server). Perubahan jumlah menyesuaikan stok selisihnya.
- Daftar: terbaru dulu, pagination 20. Search nama pembeli. Filter sesi live, status pembayaran, status pesanan.
- Aksi cepat di kartu pesanan: ubah status pembayaran dan status pesanan tanpa membuka form penuh.

STAF (CRUDS, Owner)
- Field: nama, email (unik), password awal (minimal 8). Saat edit, password boleh kosong, atau diisi untuk reset.
- Search nama atau email. Hapus dengan konfirmasi. Owner tidak bisa menghapus akunnya sendiri.

REKAP (Owner)
- Omzet = total harga pesanan berstatus pembayaran Dibayar dan status pesanan bukan Batal.
- Kartu ringkasan: total omzet, jumlah pesanan (tanpa yang Batal), jumlah sesi live.
- Grafik batang omzet per sesi live (maks 10 sesi terbaru), digambar dengan Canvas di Compose, dengan animasi masuk dan label nilai.
- Daftar 5 produk terlaris (nama dan jumlah terjual), dengan bar proporsional. Jika data kosong tampilkan "Belum ada data". Semua angka dihitung backend.

FILE LOKAL
- Ekspor Rekap (detail Sesi Live, khusus Owner): buat file CSV bernama rekap_sesi_[id]_[yyyyMMdd].csv berisi daftar pesanan (nama pembeli, produk, jumlah, total harga, status pembayaran, status pesanan) dan baris total omzet. Simpan di penyimpanan aplikasi (getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS)/rekap) sehingga tidak butuh izin storage. Tampilkan snackbar berhasil beserta nama file.
- Layar File Rekap (Profil > Kelola): baca daftar file CSV dari folder itu (nama dan tanggal) dan tampilkan isi file yang dipilih di layar pratinjau (tabel sederhana yang bisa digulir).

VALIDASI DAN ERROR
- Semua form: validasi di aplikasi dengan pesan di bawah kolom yang salah, lalu tampilkan juga pesan error dari server.
- Error jaringan: "Tidak dapat terhubung ke server" dengan tombol "Coba Lagi".
- Tiap layar punya state: loading, kosong, error (dengan Coba Lagi), dan sukses.
- Tombol simpan dinonaktifkan dan menampilkan indikator saat request berjalan (cegah double submit).

## 5. Kontrak API
Base URL ditaruh di SATU tempat konfigurasi (util/Constants.kt, default http://10.0.2.2:3000/api/ untuk emulator). JSON memakai snake_case (@SerializedName).
Respons sukses: {"success": true, "message": "...", "data": ...}. Error: {"success": false, "message": "..."} dengan status HTTP 400, 401, 403, 404, atau 500. Daftar berhalaman: data = {"items": [...], "page": 1, "total_pages": 3}. Daftar lain: data = [...].

Auth:
- POST auth/register {nama, email, password} -> data: user
- POST auth/login {email, password} -> data: {access_token, refresh_token, user}
- POST auth/refresh {refresh_token} -> data: {access_token, refresh_token}
- POST auth/logout {refresh_token}
- user: {id, nama, email, role} dengan role "owner" atau "staf".

Endpoint lain memakai Bearer token:
- GET kategori?search= | POST kategori | PUT kategori/{id} | DELETE kategori/{id}. kategori: {id, nama_kategori, deskripsi}
- GET produk?search=&kategori_id=&page=&limit=20 | GET produk/{id} | POST produk | PUT produk/{id} | DELETE produk/{id}. produk: {id, kategori_id, nama_kategori, nama, harga, stok, deskripsi, foto}. foto berisi path relatif (contoh "/uploads/produk/abc.jpg"), digabung dengan host dari base URL.
- POST produk/{id}/foto (multipart, part "foto") -> data: {foto}
- GET sesi-live?search=&platform=&status= | GET sesi-live/{id} | POST sesi-live | PUT sesi-live/{id} | DELETE sesi-live/{id}. sesi_live: {id, judul, platform, tanggal "yyyy-MM-dd", jam_mulai "HH:mm", jam_selesai, status, catatan, jumlah_pesanan, total_omzet}
- GET pesanan?search=&sesi_id=&status_pembayaran=&status_pesanan=&page=&limit=20 | GET pesanan/{id} | POST pesanan | PUT pesanan/{id} | DELETE pesanan/{id}. pesanan: {id, sesi_live_id, sesi_judul, produk_id, produk_nama, nama_pembeli, jumlah, harga_satuan, total_harga, status_pembayaran, status_pesanan, catatan, pencatat_nama, created_at}. Body POST: {sesi_live_id, produk_id, nama_pembeli, jumlah, catatan}. Body PUT: {nama_pembeli, jumlah, catatan, status_pembayaran, status_pesanan}.
- GET staf?search= | POST staf | PUT staf/{id} | DELETE staf/{id}. staf: {id, nama, email, role}. Body POST: {nama, email, password}. Body PUT: {nama, email, password opsional}.
- GET rekap/ringkasan -> {total_omzet, jumlah_pesanan, jumlah_sesi}
- GET rekap/sesi -> [{sesi_live_id, judul, tanggal, omzet}]
- GET rekap/produk-terlaris -> [{produk_id, nama, total_terjual}]
  Jika di project ada yang berbeda dari kontrak ini, laporkan, jangan diubah diam-diam.

## 6. Arah desain UI/UX (hanya Jetpack Compose)
- Material 3 dengan tema kustom, bukan tampilan bawaan. Dukung light dan dark mode serta edge-to-edge.
- Palet: primary ungu-indigo (sekitar #5B3DF5), aksen koral (sekitar #FF6B6B) untuk elemen "LIVE" dan aksi penting, latar netral lembut, kartu bersudut membulat (16 dp) dengan elevasi halus. Semua warna, bentuk, dan tipografi didefinisikan di ui/theme.
- Tipografi jelas: judul tebal, angka omzet besar.
- Komponen reusable (ui/components): SellTopBar, SearchBar dengan debounce 400 ms, FilterChipRow, StatusChip berwarna (hijau: Dibayar atau Selesai, kuning: Belum Dibayar atau Baru, biru: Dikemas atau Dikirim, merah: Batal), ProductCard, SessionCard dengan badge "LIVE" saat Berlangsung, OrderCard, SummaryCard, EmptyState, ErrorState, LoadingState (skeleton atau shimmer sederhana), ConfirmDialog, FormTextField dengan pesan error, PrimaryButton dengan state loading.
- Login dan Register: header gradien, logo teks "Sellora", form bersih, tombol tampilkan atau sembunyikan password.
- Rekap: kartu ringkasan besar di atas, grafik batang animasi, lalu produk terlaris dengan bar proporsional.
- Daftar: FAB untuk Tambah, pull-to-refresh, infinite scroll, transisi halus. Animasi antar layar halus tapi tidak berlebihan.
- Form: label jelas, dropdown (ExposedDropdownMenu), date picker dan time picker Material 3, tombol simpan di bawah.
- Snackbar untuk umpan balik, dialog konfirmasi untuk hapus. Ikon Material Icons konsisten. Target sentuh minimal 48 dp. Kontras warna baik.
- Rupiah dengan pemisah ribuan (Rp125.000). Tanggal format Indonesia (15 Nov 2026).

## 7. Struktur dan tahap
Package di bawah com.bimabaraja.sellora: data/remote (ApiService, DTO, interceptor, authenticator), data/local (TokenStore, FileStorage), data/repository, ui/theme, ui/components, ui/navigation, ui/auth, ui/kategori, ui/produk, ui/sesilive, ui/pesanan, ui/staf, ui/rekap, ui/file, ui/profil (tiap fitur: Screen, ViewModel, UiState), util (format Rupiah, tanggal, validator, Resource), AppContainer.kt, MainActivity.kt.

Tahap:
0. Setup project, dependency, struktur package, AppContainer, base URL, tema kosong.
1. Design system, komponen reusable, kerangka navigasi, UI Login dan Register.
2. Networking dan autentikasi (Retrofit, interceptor, authenticator refresh token, TokenStore, repository auth, ViewModel, redirect berdasarkan peran, layar Profil).
3. Kategori (CRUDS penuh) - dijadikan pola acuan untuk fitur lain.
4. Produk (CRUDS, pagination, filter, Photo Picker, unggah foto).
5. Sesi Live (CRUDS dan layar detail).
6. Pesanan (CRUDS, aturan stok, aksi cepat status).
7. Staf (CRUDS).
8. Rekap (ringkasan, grafik Canvas, produk terlaris).
9. File lokal (ekspor CSV dan layar File Rekap dengan pratinjau).
10. Polishing: semua state (loading, kosong, error), animasi, dark mode, perapian kode, cek checklist bagian 2, README.

## 8. Status saat ini (saya perbarui bila berubah)
- Tahap 0 sampai 2 sudah dikerjakan (memakai agent lain di Android Studio). Commit Week 1 dan Week 2 sudah saya buat. Commit untuk minggu berikutnya belum.
- Tahap 3 (Kategori) SENGAJA sudah dihapus dari project dan akan dikerjakan ulang di Week 3. Jangan menambahkan Kategori sampai saya minta.
- Backend REST API dan MySQL dikerjakan di repo terpisah (0015_API_Sellora), belum ada di repo ini.

## 9. Commit dan README (agent tidak commit)
- Pedoman dosen: minimal 30 commit bertahap, progres di README dari pertemuan 9 sampai pertemuan 16 (Week 1 sampai Week 8), dan status fitur diperbarui di README. Push sekali jadi bisa membuat nilai GitHub 0.
- Rencana mingguan: Week 1 (P9) tahap 0 dan 1, Week 2 (P10) tahap 2, Week 3 (P11) tahap 3, Week 4 (P12) tahap 4, Week 5 (P13) tahap 5 dan 6, Week 6 (P14) tahap 7 dan 8, Week 7 (P15) tahap 9 dan 10, Week 8 (P16) pengujian, perbaikan bug, dan README final.
- Nama commit diawali "Week N: ", Bahasa Indonesia, singkat, variatif, dan sesuai isi sebenarnya.
- Format README progres: per minggu "Week N - Pertemuan X (tanggal mulai sampai tanggal akhir)", lalu poin "**Nama pekerjaan** (`hash`, `hash`): penjelasan singkat." Hash dan tanggal harus asli dari riwayat Git (boleh dibaca dengan git log). Minggu yang belum dikerjakan cukup ditulis "Rencana: ...". Tulis tanpa emoji dan tanpa dekorasi, dalam Bahasa Indonesia. Tambahkan tabel status fitur (Selesai atau Belum, sesuai kondisi nyata) dan bagian "Repository Terkait" (mobile dan API).
- Jika saya minta rencana commit, susun daftar file per commit sebagai teks saja.

## 10. Dokumen terkait
- SRS_Sellora.docx menjelaskan aplikasi yang sama. Jika ada hal di project yang berbeda dari file ini, laporkan supaya SRS ikut diperbarui.