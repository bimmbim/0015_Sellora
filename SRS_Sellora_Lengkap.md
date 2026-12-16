# SOFTWARE REQUIREMENT SPECIFICATION (SRS)
## Sellora — Aplikasi Manajemen Pesanan dan Rekap Omzet Penjual Live Selling

**Penulis:** Bima Baraja  
**NIM:** 20240140015  
**Program Studi:** Teknologi Informasi, Universitas Muhammadiyah Yogyakarta  
**Document ID:** SOFTWARE REQUIREMENT SPECIFICATION-v1.0  
**Version Number:** 1.0  
**Issue Date:** 5 Desember 2026  
**Classification:** Public

> Dokumen Markdown ini merupakan pemindahan isi dokumen SRS Sellora versi 1.0. Susunan bab, istilah, requirement, tabel, dan informasi teknis dipertahankan. Diagram pada dokumen sumber dijelaskan kembali dalam bentuk teks/Mermaid agar tetap dapat dibaca oleh alat berbasis teks.

Aplikasi Manajemen Pesanan dan Rekap Omzet Penjual Live Selling

Teknologi Informasi, Universitas Muhammadiyah Yogyakarta


| Document ID | SOFTWARE REQUIREMENT SPECIFICATION-v1.0 |
| --- | --- |
| Version Number | 1.0 |
| Issue Date | 5 Desember 2026 |
| Classification | Public |

---
## Copyright Notice


## © Bima Baraja, 2026


## All Rights Reserved


## Informasi dalam dokumen ini adalah milik Bima Baraja. Tidak ada bagian dari dokumen ini yang boleh disalin, disimpan dalam sistem penyimpanan, atau dikirim dalam bentuk apa pun, baik secara mekanik, fotokopi, rekaman, maupun cara lain, tanpa izin tertulis terlebih dahulu dari penulis. Menurut hukum, menyalin juga mencakup menerjemahkan ke bahasa atau format lain.


## Informasi dalam dokumen ini dapat berubah sewaktu-waktu tanpa pemberitahuan dan tidak mengandung kewajiban kontrak apa pun. Penulis berhak mengubah produk atau layanan yang dijelaskan dalam dokumen ini kapan saja tanpa pemberitahuan. Dokumen ini dibuat sebagai bagian dari tugas Project Akhir mata kuliah Pengembangan Aplikasi Mobile.

---
## Revision History


| Date | Version | Description | Author (s) |
| --- | --- | --- | --- |
| 25/11/2026 | 0.1 | Draft Version | Bima Baraja |
| 03/12/2026 | 0.2 | Penyesuaian dengan ketentuan dua repository (mobile dan API) dan progres README pertemuan 9 sampai 16 | Bima Baraja |
| 04/12/2026 | 0.3 | Pembuatan Use case diagram dan ERD di Visual Paradigm | Bima Baraja |
| 05/12/2026 | 1.0 | Versi final: framework backend ditetapkan (PHP dan MySQL), target kecepatan dilonggarkan, dan Lampiran C diperbarui | Bima Baraja |
|  |  |  |  |
|  |  |  |  |
|  |  |  |  |


| Reviewed By (Customer) | Signature | Date |
| --- | --- | --- |
|  |  |  |
|  |  |  |
|  |  |  |
|  |  |  |
|  |  |  |


## Tanda tangan reviewer menunjukkan rekomendasi untuk menerima dokumen ini.

---
## Sign Off


| Prepared By | Acknowledged By |
| --- | --- |
|  |  |
| Bima Baraja | (............................................) |
| Title: Mahasiswa | Title: Dosen Pengampu |
| Universitas Muhammadiyah Yogyakarta | Universitas Muhammadiyah Yogyakarta |
| Date: | Date: |


| Accepted By | Accepted By |
| --- | --- |
|  |  |
| (............................................) | (............................................) |
| Title: Dosen | Title: Dosen |
| Universitas Muhammadiyah Yogyakarta | Universitas Muhammadiyah Yogyakarta |
| Date: | Date: |

Daftar Isi

1 Introduction 7

1.1 Purpose 7

1.2 Document Conventions 7

1.3 Intended Audience and Reading Suggestions 7

1.4 Project Scope 8

1.5 References 8

1.6 Acronyms and Abbreviations 9

2 Overall Description 9

2.1 Product Perspective 9

2.2 Product Features 9

2.3 User Classes and Characteristics 10

2.4 Operating Environment 10

2.5 Design and Implementation Constraints 10

2.6 User Documentation 11

2.7 Assumptions and Dependencies 11

3 System Features 11

3.1 Autentikasi dan Otorisasi 12

3.1.1 Description and Priority 12

3.1.2 Stimulus/Response Sequences 12

3.1.3 Functional Requirements 12

3.2 Manajemen Kategori 13

3.2.1 Description and Priority 13

3.2.2 Stimulus/Response Sequences 13

3.2.3 Functional Requirements 13

3.3 Manajemen Produk 14

3.3.1 Description and Priority 14

3.3.2 Stimulus/Response Sequences 14

3.3.3 Functional Requirements 14

3.4 Manajemen Sesi Live 15

3.4.1 Description and Priority 15

3.4.2 Stimulus/Response Sequences 15

3.4.3 Functional Requirements 15

3.5 Manajemen Pesanan 16

3.5.1 Description and Priority 16

3.5.2 Stimulus/Response Sequences 16

3.5.3 Functional Requirements 16

3.6 Manajemen Staf 17

3.6.1 Description and Priority 17

3.6.2 Stimulus/Response Sequences 18

3.6.3 Functional Requirements 18

3.7 Rekap Omzet dan Produk Terlaris 18

3.7.1 Description and Priority 18

3.7.2 Stimulus/Response Sequences 18

3.7.3 Functional Requirements 19

3.8 Penyimpanan File Lokal 19

3.8.1 Description and Priority 19

3.8.2 Stimulus/Response Sequences 19

3.8.3 Functional Requirements 19

4 External Interface Requirements 20

4.1 User Interfaces 20

4.2 Hardware Interfaces 20

4.3 Software Interfaces 21

4.4 Communications Interfaces 22

5 Other Nonfunctional Requirements 22

5.1 Performance Requirements 22

5.2 Safety Requirements 23

5.3 Security Requirements 23

5.4 Software Quality Attributes 23

6 Other Requirements 23

Appendix A: Glossary 24

Appendix B: Analysis Models 25

Appendix C: Issues List 29


## Introduction


### Purpose


*Dokumen ini adalah Software Requirement Specification (SRS) untuk aplikasi Sellora versi 1.0. Sellora adalah aplikasi Android untuk membantu pelaku UMKM yang berjualan lewat live streaming (TikTok atau Shopee) mencatat pesanan dari kolom komentar dan merekap omzet tiap sesi live.*


*SRS ini menjelaskan seluruh aplikasi, yaitu aplikasi Android (Jetpack Compose), REST API buatan sendiri, dan database MySQL. Dokumen ini dipakai sebagai acuan pengerjaan project, dan hasil akhir project harus selaras dengan isi dokumen ini.*


### Document Conventions


*Dokumen mengikuti format template SRS dari dosen pengampu, dengan huruf Calibri ukuran 11 pt untuk isi dokumen dan teks berwarna hitam.*


*Setiap fitur di Bab 3 punya prioritas Tinggi, Sedang, atau Rendah. Prioritas fitur berlaku juga untuk semua requirement di dalamnya.*


*Setiap requirement diberi kode unik dengan format REQ-XXX-NN, dengan XXX adalah singkatan fitur (misalnya AUT untuk autentikasi) dan NN adalah nomor urut.*


*Kata “harus” berarti wajib dipenuhi. Kata “dapat” berarti boleh dipenuhi dan tidak wajib.*


*Nilai uang memakai Rupiah dan ditulis sebagai bilangan bulat tanpa desimal.*


### Intended Audience and Reading Suggestions


*Pembaca dokumen ini adalah:*


*Dosen pengampu dan penguji, untuk menilai kesesuaian project dengan rancangan.*


*Pengembang (penulis sendiri), sebagai acuan saat membuat aplikasi, backend, dan database.*


*Penguji atau pengguna uji, untuk memahami fitur yang harus ada saat demo.*


*Bab 1 berisi pengantar. Bab 2 berisi gambaran umum produk. Bab 3 berisi fitur sistem beserta requirement detailnya. Bab 4 berisi kebutuhan antarmuka. Bab 5 berisi kebutuhan non-fungsional. Bab 6 berisi kebutuhan lain, dan lampiran berisi glosarium, model analisis, dan daftar isu.*


*Saran urutan baca: dosen cukup membaca Bab 1, Bab 2, lalu Bab 3. Pengembang membaca semua bab, dan Lampiran B dipakai saat membuat database.*


### Project Scope


*Sellora membantu penjual live selling yang selama ini mencatat pesanan secara manual, sehingga pesanan sering terlewat, stok tidak sesuai, dan omzet tiap sesi live tidak diketahui. Dengan Sellora, setiap pesanan dicatat dan terikat ke satu sesi live, stok berkurang otomatis, dan pemilik toko bisa melihat omzet per sesi serta produk terlaris.*


*Tujuan project:*


*Menyediakan pencatatan pesanan live selling yang rapi dan terhubung ke sesi live.*


*Menghitung stok dan omzet secara otomatis dari data pesanan.*


*Memenuhi ketentuan Pedoman Project Akhir Pengembangan Aplikasi Mobile 2026.*


*Hal yang tidak termasuk cakupan Sellora:*


*Integrasi langsung dengan TikTok atau Shopee. Pesanan diinput manual.*


*Payment gateway. Status pembayaran diubah manual oleh pengguna.*


*Integrasi ekspedisi. Status pengiriman dikelola manual.*


*Menyiarkan atau menampilkan video live streaming.*


*Pemisahan data antar toko (multi-toko).*


### References


*Pedoman Project Akhir Pengembangan Aplikasi Mobile 2026 (dokumen dari dosen pengampu).*


*Template Software Requirement Specification Document (dokumen dari dosen pengampu).*


*Informasi tambahan dosen pengampu: pengumpulan link GitHub, penamaan repository mobile dan API, serta pembaruan progres di README mulai pertemuan 9 sampai pertemuan 16.*


*Android Developers, Jetpack Compose, https://developer.android.com/compose*


*Square, Retrofit, https://square.github.io/retrofit/*


*IETF, RFC 7519: JSON Web Token (JWT), https://datatracker.ietf.org/doc/html/rfc7519*


### Acronyms and Abbreviations


| Singkatan | Kepanjangan |
| --- | --- |
| SRS | Software Requirement Specification |
| UMKM | Usaha Mikro, Kecil, dan Menengah |
| API | Application Programming Interface |
| REST | Representational State Transfer |
| JSON | JavaScript Object Notation |
| JWT | JSON Web Token |
| MVVM | Model-View-ViewModel |
| CRUDS | Create, Read, Update, Delete, Search |
| UI | User Interface |
| CSV | Comma-Separated Values |
| REQ | Requirement |


## Overall Description


### Product Perspective


*Sellora adalah produk baru yang berdiri sendiri, bukan pengganti atau lanjutan dari produk lain. Sistemnya memakai arsitektur client-server dengan tiga bagian utama:*


| Aplikasi Android (Jetpack Compose, MVVM) | → | REST API buatan sendiri (JSON, JWT) | → | Database MySQL |
| --- | --- | --- | --- | --- |
| Menampilkan layar dan menerima input pengguna | ← | Memproses aturan bisnis dan hak akses | ← | Menyimpan semua data |


*Aplikasi Android tidak terhubung langsung ke database. Semua data dikirim lewat REST API. Aplikasi tidak memakai Room. Aplikasi Android dan REST API disimpan di dua repository GitHub yang terpisah (lihat bagian 2.5).*


### Product Features


*Ringkasan fitur utama (detail ada di Bab 3):*


*Autentikasi dan otorisasi: register, login, refresh token, logout, dan pembatasan akses berdasarkan peran.*


*Manajemen Kategori (CRUDS).*


*Manajemen Produk (CRUDS), termasuk stok dan foto produk.*


*Manajemen Sesi Live (CRUDS).*


*Manajemen Pesanan (CRUDS) dengan pengurangan stok otomatis.*


*Manajemen Staf (CRUDS).*


*Rekap omzet per sesi live dan produk terlaris.*


*Penyimpanan file lokal: foto produk dan ekspor rekap sesi live.*


### User Classes and Characteristics


| Kelas Pengguna | Deskripsi | Hak akses | Prioritas |
| --- | --- | --- | --- |
| Owner | Pemilik toko atau penjual live selling. Memakai aplikasi tiap hari, cukup familiar dengan HP Android, tidak perlu keahlian teknis. | Semua fitur: kategori, produk, sesi live, pesanan, staf, rekap, dan file rekap. | Pengguna utama (diutamakan) |
| Staf | Asisten penjual yang mencatat pesanan saat live berlangsung. Butuh layar yang cepat dan sederhana. | Melihat dan mencari produk dan sesi live, serta membuat, melihat, dan mengubah pesanan. | Pengguna pendukung |


### Operating Environment


*Aplikasi: Android 8.0 (API 26) atau lebih baru, dibangun dengan Android Studio, Kotlin, dan Jetpack Compose.*


*Backend: REST API buatan sendiri berbasis PHP yang berjalan di laptop atau server.*


*Database: MySQL 8.x.*


*Jaringan: perangkat dan server harus terhubung (Wi-Fi atau data seluler).*


### Design and Implementation Constraints


*UI hanya memakai Jetpack Compose, tanpa layout XML. Perpindahan layar hanya memakai Navigation Compose.*


*Arsitektur wajib MVVM, dengan state management terpisah dari UI.*


*Database minimal MySQL. Database Room dilarang.*


*Aplikasi harus melakukan request dan parsing JSON dari REST API buatan sendiri.*


*Autentikasi memakai JWT (access token) dan refresh token.*


*Dua repository GitHub terpisah: repository mobile bernama 0015_Sellora (aplikasi Android) dan repository API bernama 0015_API_Sellora (REST API dan database MySQL), mengikuti format 4NIMBelakang_NamaProject dan 4NIMBelakang_API_NamaProject.*


*Pengerjaan dicatat dengan commit bertahap (minimal 30 commit sesuai pedoman). Progres mingguan ditulis di README dari pertemuan 9 sampai pertemuan 16, dan status fitur diperbarui selama pengerjaan.*


*Project dikerjakan secara individu dan harus selaras dengan SRS ini.*


*Semua data yang tampil berasal dari REST API dan database, tidak ditulis langsung (hardcode) di kode aplikasi.*


### User Documentation


*README.md di repository mobile berisi deskripsi aplikasi, cara menjalankan aplikasi, progres mingguan (pertemuan 9 sampai 16), dan status fitur.*


*README.md di repository API berisi cara menjalankan backend, konfigurasi database, daftar endpoint, progres mingguan, dan status endpoint.*


*Panduan singkat penggunaan aplikasi (satu berkas PDF) untuk Owner dan Staf.*


### Assumptions and Dependencies


*Pengguna mencatat pesanan secara manual berdasarkan komentar di live TikTok atau Shopee. Sellora tidak membaca data dari platform tersebut.*


*Pembayaran dilakukan di luar aplikasi, dan pengguna sendiri yang mengubah status pembayaran.*


*Satu pesanan berisi satu produk dengan jumlah tertentu.*


*Sellora dipakai oleh satu toko. Semua akun Owner dan Staf berbagi data yang sama.*


*Server backend dan database harus berjalan saat aplikasi dipakai, termasuk saat demo.*


*Ketepatan stok bergantung pada ketepatan input pengguna.*


*Aplikasi bergantung pada library Retrofit, OkHttp, DataStore, dan Coil, serta MySQL.*


## System Features


*Fitur sistem disusun per layanan utama. Fitur 3.2 sampai 3.6 adalah lima fitur dengan operasi CRUDS penuh (Create, Read, Update, Delete, Search).*


### Autentikasi dan Otorisasi


#### Description and Priority


*Prioritas: Tinggi. Fitur ini membuat pengguna bisa mendaftar sebagai Owner, masuk, memperpanjang sesi memakai refresh token, keluar, dan dibatasi hak aksesnya sesuai peran (Owner atau Staf).*


#### Stimulus/Response Sequences


*Pengguna mengisi form Register (nama, email, password, konfirmasi password) lalu menekan Daftar. Sistem memvalidasi data, membuat akun dengan peran Owner, lalu menampilkan pesan berhasil dan membuka layar Login.*


*Pengguna mengisi email dan password lalu menekan Masuk. Sistem memeriksa data, mengembalikan access token dan refresh token, lalu membuka layar utama sesuai peran.*


*Access token kedaluwarsa saat aplikasi mengirim request. Aplikasi otomatis meminta token baru memakai refresh token dan mengulang request tanpa pengguna melakukan apa pun.*


*Pengguna menekan Keluar. Sistem menghapus refresh token di server dan token di perangkat, lalu membuka layar Login.*


#### Functional Requirements


*REQ-AUT-01: Aplikasi harus menyediakan form Register untuk membuat akun dengan peran Owner. Data yang diisi adalah nama, email, password, dan konfirmasi password.*


*REQ-AUT-02: Sistem harus memvalidasi email berformat benar dan belum terdaftar, password minimal 8 karakter, dan konfirmasi password sama dengan password. Jika email sudah terdaftar, tampil pesan “Email sudah terdaftar”.*


*REQ-AUT-03: Password harus disimpan di database dalam bentuk hash (bcrypt), tidak boleh berupa teks biasa.*


*REQ-AUT-04: Jika email dan password benar, sistem harus mengembalikan access token (berlaku 15 menit) dan refresh token (berlaku 7 hari).*


*REQ-AUT-05: Jika email atau password salah, sistem harus menampilkan pesan “Email atau password salah” tanpa menyebutkan bagian mana yang salah.*


*REQ-AUT-06: Aplikasi harus menyimpan access token, refresh token, dan peran pengguna di penyimpanan lokal perangkat (DataStore).*


*REQ-AUT-07: Setiap request ke endpoint yang dilindungi harus menyertakan access token pada header Authorization dengan format Bearer.*


*REQ-AUT-08: Jika server menolak access token karena kedaluwarsa, aplikasi harus otomatis meminta token baru ke endpoint refresh. Jika refresh token juga tidak valid atau kedaluwarsa, pengguna harus diarahkan ke layar Login.*


*REQ-AUT-09: Saat Keluar, sistem harus menghapus refresh token di server dan data token di perangkat.*


*REQ-AUT-10: Aplikasi harus menampilkan menu sesuai peran. Owner melihat semua menu. Staf hanya melihat menu Pesanan, daftar Produk, daftar Sesi Live, dan Profil.*


*REQ-AUT-11: Backend harus memeriksa peran pada setiap endpoint, tidak hanya mengandalkan tampilan. Jika akses tidak diizinkan, server mengembalikan status 403 dan aplikasi menampilkan pesan “Anda tidak memiliki akses”.*


*REQ-AUT-12: Akun Staf tidak boleh dibuat lewat Register. Akun Staf hanya dibuat oleh Owner melalui fitur Manajemen Staf (3.6).*


### Manajemen Kategori


#### Description and Priority


*Prioritas: Sedang. Owner mengelompokkan produk ke dalam kategori (misalnya Pakaian, Aksesoris, Makanan). Fitur ini memiliki operasi CRUDS penuh.*


#### Stimulus/Response Sequences


*Owner membuka menu Kategori. Sistem menampilkan daftar kategori.*


*Owner mengetik di kolom pencarian. Sistem menampilkan kategori yang namanya cocok.*


*Owner menekan Tambah, mengisi form, lalu Simpan. Sistem menyimpan data dan memperbarui daftar.*


*Owner memilih satu kategori lalu menekan Ubah atau Hapus. Untuk Hapus, sistem meminta konfirmasi terlebih dahulu.*


#### Functional Requirements


*REQ-KAT-01: Create: Owner harus dapat menambah kategori dengan nama (wajib, maksimal 50 karakter, tidak boleh sama dengan kategori lain) dan deskripsi (opsional).*


*REQ-KAT-02: Read: sistem harus menampilkan daftar kategori yang diurutkan berdasarkan nama, serta detail satu kategori.*


*REQ-KAT-03: Search: sistem harus dapat mencari kategori berdasarkan nama, tanpa membedakan huruf besar dan kecil.*


*REQ-KAT-04: Update: Owner harus dapat mengubah nama dan deskripsi kategori dengan aturan validasi yang sama seperti saat menambah.*


*REQ-KAT-05: Delete: Owner harus dapat menghapus kategori setelah konfirmasi. Jika kategori masih dipakai produk, penghapusan ditolak dengan pesan “Kategori masih dipakai oleh produk”.*


*REQ-KAT-06: Hanya Owner yang boleh menambah, mengubah, dan menghapus kategori.*


### Manajemen Produk


#### Description and Priority


*Prioritas: Tinggi. Owner mengelola produk yang dijual saat live, termasuk harga, stok, kategori, dan foto. Fitur ini memiliki operasi CRUDS penuh. Staf hanya dapat melihat dan mencari produk.*


#### Stimulus/Response Sequences


*Pengguna membuka menu Produk. Sistem menampilkan daftar produk berisi foto kecil, nama, kategori, harga, dan stok.*


*Pengguna mengetik nama produk atau memilih filter kategori. Sistem menyaring daftar.*


*Owner menekan Tambah, mengisi form, memilih foto dari galeri, lalu Simpan. Sistem menyimpan produk dan menampilkannya di daftar.*


*Owner mengubah data produk (misalnya menambah stok) lalu Simpan, atau menekan Hapus dan mengonfirmasi.*


#### Functional Requirements


*REQ-PRD-01: Create: Owner harus dapat menambah produk dengan nama, kategori, harga, stok, deskripsi (opsional), dan foto (opsional).*


*REQ-PRD-02: Validasi: nama wajib dan maksimal 100 karakter, kategori wajib dipilih, harga berupa bilangan bulat lebih dari 0, dan stok berupa bilangan bulat 0 atau lebih.*


*REQ-PRD-03: Read: sistem harus menampilkan daftar produk dengan foto, nama, kategori, harga, dan stok. Daftar ditampilkan 20 data per halaman.*


*REQ-PRD-04: Read: sistem harus menampilkan detail satu produk.*


*REQ-PRD-05: Search: sistem harus dapat mencari produk berdasarkan nama dan menyaring berdasarkan kategori.*


*REQ-PRD-06: Update: Owner harus dapat mengubah semua data produk, termasuk stok dan foto.*


*REQ-PRD-07: Delete: Owner harus dapat menghapus produk setelah konfirmasi. Jika produk sudah dipakai pada pesanan, penghapusan ditolak dengan pesan “Produk sudah dipakai pada pesanan”.*


*REQ-PRD-08: Hanya Owner yang boleh menambah, mengubah, dan menghapus produk. Staf hanya boleh melihat dan mencari.*


### Manajemen Sesi Live


#### Description and Priority


*Prioritas: Tinggi. Sesi live adalah pusat pencatatan pesanan di Sellora. Setiap pesanan terikat ke satu sesi live. Fitur ini memiliki operasi CRUDS penuh. Staf hanya dapat melihat dan mencari sesi live.*


#### Stimulus/Response Sequences


*Pengguna membuka menu Live. Sistem menampilkan daftar sesi live dari yang terbaru.*


*Pengguna mengetik judul atau memilih filter platform dan status. Sistem menyaring daftar.*


*Owner menekan Tambah, mengisi form sesi, lalu Simpan.*


*Pengguna membuka salah satu sesi. Sistem menampilkan detail sesi, ringkasan pesanan, dan daftar pesanan di sesi itu.*


#### Functional Requirements


*REQ-SLV-01: Create: Owner harus dapat menambah sesi live dengan judul, platform (TikTok atau Shopee), tanggal, jam mulai, jam selesai (opsional), status, dan catatan (opsional).*


*REQ-SLV-02: Validasi: judul, platform, tanggal, dan jam mulai wajib diisi. Judul maksimal 100 karakter. Jika jam selesai diisi, nilainya tidak boleh lebih awal dari jam mulai.*


*REQ-SLV-03: Status sesi live adalah Direncanakan, Berlangsung, atau Selesai.*


*REQ-SLV-04: Read: sistem harus menampilkan daftar sesi live yang diurutkan dari tanggal terbaru dan detail satu sesi.*


*REQ-SLV-05: Detail sesi harus menampilkan jumlah pesanan, total omzet sesi tersebut, dan daftar pesanan di dalamnya.*


*REQ-SLV-06: Search: sistem harus dapat mencari sesi live berdasarkan judul dan menyaring berdasarkan platform dan status.*


*REQ-SLV-07: Update: Owner harus dapat mengubah semua data sesi live, termasuk status.*


*REQ-SLV-08: Delete: Owner harus dapat menghapus sesi live setelah konfirmasi. Jika sesi sudah memiliki pesanan, penghapusan ditolak dengan pesan “Sesi live sudah memiliki pesanan”.*


*REQ-SLV-09: Hanya Owner yang boleh menambah, mengubah, dan menghapus sesi live. Staf hanya boleh melihat dan mencari.*


### Manajemen Pesanan


#### Description and Priority


*Prioritas: Tinggi. Pengguna (Owner atau Staf) mencatat pesanan dari pembeli saat sesi live. Stok produk berkurang otomatis ketika pesanan dibuat. Fitur ini memiliki operasi CRUDS penuh.*


#### Stimulus/Response Sequences


*Pengguna membuka menu Pesanan atau detail sesi live, lalu menekan Tambah Pesanan.*


*Pengguna memilih sesi live dan produk, mengisi nama pembeli dan jumlah, lalu Simpan. Sistem memeriksa stok, menghitung total harga, mengurangi stok, dan menyimpan pesanan.*


*Jika jumlah melebihi stok, sistem menolak dan menampilkan sisa stok.*


*Pengguna mengubah status pembayaran atau status pesanan. Sistem menyimpan perubahan.*


*Pengguna membatalkan pesanan. Sistem mengembalikan stok produk.*


*Pengguna mengetik nama pembeli di kolom pencarian atau memakai filter. Sistem menyaring daftar pesanan.*


#### Functional Requirements


*REQ-PSN-01: Create: pengguna harus dapat menambah pesanan dengan sesi live (wajib), produk (wajib), nama pembeli (wajib, maksimal 100 karakter), jumlah (bilangan bulat minimal 1), dan catatan (opsional).*


*REQ-PSN-02: Jika jumlah pesanan lebih besar dari stok produk, sistem harus menolak pesanan dengan pesan “Stok tidak cukup (tersisa X)”.*


*REQ-PSN-03: Sistem harus menyimpan harga satuan produk saat pesanan dibuat, dan menghitung total harga sebagai harga satuan dikali jumlah. Perubahan harga produk di kemudian hari tidak mengubah pesanan yang sudah ada.*


*REQ-PSN-04: Pengurangan stok dan penyimpanan pesanan harus terjadi dalam satu transaksi database, sehingga keduanya berhasil bersama atau gagal bersama.*


*REQ-PSN-05: Status awal pesanan adalah pembayaran “Belum Dibayar” dan status pesanan “Baru”.*


*REQ-PSN-06: Status pembayaran bernilai Belum Dibayar atau Dibayar. Status pesanan bernilai Baru, Dikemas, Dikirim, Selesai, atau Batal.*


*REQ-PSN-07: Read: sistem harus menampilkan daftar pesanan (terbaru lebih dulu, 20 data per halaman) dan detail satu pesanan.*


*REQ-PSN-08: Search: sistem harus dapat mencari pesanan berdasarkan nama pembeli dan menyaring berdasarkan sesi live, status pembayaran, dan status pesanan.*


*REQ-PSN-09: Update: pengguna harus dapat mengubah nama pembeli, jumlah, catatan, status pembayaran, dan status pesanan. Produk dan sesi live pada pesanan tidak dapat diubah. Jika ingin mengganti, pesanan dibatalkan lalu dibuat ulang.*


*REQ-PSN-10: Jika jumlah diubah, sistem harus menyesuaikan stok sebesar selisihnya dan tetap menolak jika stok tidak cukup.*


*REQ-PSN-11: Jika status pesanan diubah menjadi Batal, sistem harus mengembalikan stok produk sebesar jumlah pesanan. Pesanan yang sudah Batal tidak dapat diubah lagi.*


*REQ-PSN-12: Delete: hanya Owner yang boleh menghapus pesanan, setelah konfirmasi. Jika pesanan belum berstatus Batal, stok dikembalikan lebih dulu.*


*REQ-PSN-13: Owner dan Staf boleh menambah, melihat, mencari, dan mengubah pesanan. Staf tidak boleh menghapus pesanan.*


### Manajemen Staf


#### Description and Priority


*Prioritas: Sedang. Owner membuat dan mengelola akun Staf yang membantu mencatat pesanan. Fitur ini memiliki operasi CRUDS penuh dan hanya dapat diakses Owner.*


#### Stimulus/Response Sequences


*Owner membuka menu Staf. Sistem menampilkan daftar akun Staf.*


*Owner mengetik nama atau email di kolom pencarian. Sistem menyaring daftar.*


*Owner menekan Tambah, mengisi nama, email, dan password awal, lalu Simpan. Akun Staf dapat dipakai untuk login.*


*Owner mengubah data atau menghapus Staf setelah konfirmasi.*


#### Functional Requirements


*REQ-STF-01: Create: Owner harus dapat membuat akun Staf dengan nama, email (unik), dan password awal minimal 8 karakter. Peran akun otomatis Staf.*


*REQ-STF-02: Read: sistem harus menampilkan daftar dan detail akun Staf.*


*REQ-STF-03: Search: sistem harus dapat mencari Staf berdasarkan nama atau email.*


*REQ-STF-04: Update: Owner harus dapat mengubah nama dan email Staf, serta mengatur ulang password Staf.*


*REQ-STF-05: Delete: Owner harus dapat menghapus akun Staf setelah konfirmasi. Pesanan yang pernah dicatat Staf tetap tersimpan.*


*REQ-STF-06: Owner tidak boleh menghapus akunnya sendiri lewat menu ini. Staf tidak boleh membuka menu Staf.*


### Rekap Omzet dan Produk Terlaris


#### Description and Priority


*Prioritas: Tinggi. Fitur ini menampilkan ringkasan omzet dan penjualan yang dihitung otomatis dari data pesanan. Fitur ini hanya dapat diakses Owner.*


#### Stimulus/Response Sequences


*Owner membuka menu Rekap. Sistem menampilkan total omzet, jumlah pesanan, dan jumlah sesi live.*


*Sistem menampilkan grafik batang omzet per sesi live dan daftar produk terlaris.*


*Jika belum ada data, sistem menampilkan pesan “Belum ada data”.*


#### Functional Requirements


*REQ-REK-01: Omzet dihitung dari total harga pesanan yang berstatus pembayaran Dibayar dan status pesanan bukan Batal.*


*REQ-REK-02: Rekap harus menampilkan total omzet, jumlah pesanan (tidak termasuk yang Batal), dan jumlah sesi live.*


*REQ-REK-03: Rekap harus menampilkan omzet per sesi live dalam bentuk grafik batang untuk maksimal 10 sesi live terbaru, digambar memakai Jetpack Compose.*


*REQ-REK-04: Rekap harus menampilkan 5 produk terlaris berdasarkan jumlah terjual dari pesanan yang bukan Batal.*


*REQ-REK-05: Perhitungan rekap harus dilakukan di backend memakai query agregasi (SUM, COUNT, GROUP BY), bukan di aplikasi.*


*REQ-REK-06: Hanya Owner yang boleh membuka menu Rekap.*


### Penyimpanan File Lokal


#### Description and Priority


*Prioritas: Tinggi. Aplikasi menyimpan dan membaca file di perangkat, yaitu foto produk dari galeri dan file rekap sesi live yang diekspor.*


#### Stimulus/Response Sequences


*Owner menekan Pilih Foto di form produk. Sistem membuka pemilih foto, lalu foto yang dipilih tampil sebagai pratinjau dan dikirim ke server saat produk disimpan.*


*Owner membuka detail sesi live lalu menekan Ekspor Rekap. Sistem membuat file CSV, menyimpannya di perangkat, dan menampilkan pesan berhasil beserta nama file.*


*Owner membuka menu File Rekap. Sistem menampilkan daftar file hasil ekspor, dan memilih satu file akan menampilkan isinya.*


#### Functional Requirements


*REQ-FIL-01: Aplikasi harus dapat memilih foto produk dari galeri perangkat.*


*REQ-FIL-02: Foto harus berformat JPG atau PNG dengan ukuran maksimal 2 MB. Jika tidak sesuai, tampil pesan kesalahan dan foto tidak diunggah.*


*REQ-FIL-03: Foto produk yang tersimpan harus tampil di daftar dan detail produk.*


*REQ-FIL-04: Owner harus dapat mengekspor rekap satu sesi live ke file CSV bernama rekap_sesi_[id]_[tanggal].csv. Isinya adalah daftar pesanan (nama pembeli, produk, jumlah, total harga, status) dan total omzet sesi.*


*REQ-FIL-05: File hasil ekspor harus disimpan di penyimpanan lokal perangkat, dan aplikasi harus menampilkan pesan berhasil beserta nama file. Jika gagal, tampil pesan kesalahan.*


*REQ-FIL-06: Menu File Rekap harus menampilkan daftar file hasil ekspor (nama dan tanggal) yang dibaca dari penyimpanan lokal, dan menampilkan isi file yang dipilih.*


## External Interface Requirements


### User Interfaces


*Antarmuka dibuat sepenuhnya dengan Jetpack Compose memakai Material 3. Navigasi utama berupa bottom navigation dengan menu Produk, Live, Pesanan, Rekap, dan Profil. Daftar layar:*


| No | Layar | Pengguna |
| --- | --- | --- |
| 1 | Login dan Register | Semua |
| 2 | Daftar dan form Produk | Owner (kelola), Staf (lihat) |
| 3 | Daftar dan form Kategori | Owner |
| 4 | Daftar dan form Sesi Live, detail Sesi Live | Owner (kelola), Staf (lihat) |
| 5 | Daftar, form, dan detail Pesanan | Owner dan Staf |
| 6 | Daftar dan form Staf | Owner |
| 7 | Rekap (ringkasan, grafik, produk terlaris) | Owner |
| 8 | File Rekap (daftar dan pratinjau) | Owner |
| 9 | Profil dan Keluar | Semua |


*Standar yang diikuti di semua layar:*


*Setiap form menampilkan pesan validasi di dekat kolom yang salah.*


*Aksi hapus selalu meminta konfirmasi lewat dialog.*


*Indikator loading ditampilkan saat aplikasi menunggu respons server.*


*Pesan berhasil atau gagal ditampilkan lewat snackbar dalam Bahasa Indonesia.*


*Daftar yang kosong menampilkan pesan, bukan layar kosong.*


### Hardware Interfaces


*Aplikasi berjalan di smartphone Android (Android 8.0 atau lebih baru).*


*Aplikasi memakai galeri dan penyimpanan perangkat untuk memilih foto dan menyimpan file rekap. Tidak ada perangkat keras khusus lain.*


### Software Interfaces


*Android SDK (minimum API 26), Kotlin, Jetpack Compose, dan Navigation Compose.*


*Retrofit dan OkHttp untuk request dan parsing JSON, termasuk interceptor untuk token.*


*DataStore untuk menyimpan token, dan Coil untuk menampilkan gambar.*


*MySQL 8.x sebagai database, diakses hanya oleh REST API.*


*Daftar endpoint REST API (awalan /api):*


| Method | Endpoint | Fungsi | Akses |
| --- | --- | --- | --- |
| POST | /auth/register | Register Owner | Publik |
| POST | /auth/login | Login | Publik |
| POST | /auth/refresh | Minta access token baru | Publik |
| POST | /auth/logout | Hapus refresh token | Login |
| GET | /kategori?search= | Daftar dan cari kategori | Owner, Staf |
| GET | /kategori/:id | Detail kategori | Owner, Staf |
| POST, PUT, DELETE | /kategori, /kategori/:id | Tambah, ubah, hapus kategori | Owner |
| GET | /produk?search=&kategori_id=&page= | Daftar dan cari produk | Owner, Staf |
| GET | /produk/:id | Detail produk | Owner, Staf |
| POST, PUT, DELETE | /produk, /produk/:id | Tambah, ubah, hapus produk | Owner |
| POST | /produk/:id/foto | Unggah foto produk | Owner |
| GET | /sesi-live?search=&platform=&status= | Daftar dan cari sesi live | Owner, Staf |
| GET | /sesi-live/:id | Detail sesi live | Owner, Staf |
| POST, PUT, DELETE | /sesi-live, /sesi-live/:id | Tambah, ubah, hapus sesi live | Owner |
| GET | /pesanan?search=&sesi_id=&status=&page= | Daftar dan cari pesanan | Owner, Staf |
| GET | /pesanan/:id | Detail pesanan | Owner, Staf |
| POST, PUT | /pesanan, /pesanan/:id | Tambah dan ubah pesanan | Owner, Staf |
| DELETE | /pesanan/:id | Hapus pesanan | Owner |
| GET | /staf?search= | Daftar dan cari staf | Owner |
| GET | /staf/:id | Detail staf | Owner |
| POST, PUT, DELETE | /staf, /staf/:id | Tambah, ubah, hapus staf | Owner |
| GET | /rekap/ringkasan | Total omzet, pesanan, sesi | Owner |
| GET | /rekap/sesi | Omzet per sesi live | Owner |
| GET | /rekap/produk-terlaris | 5 produk terlaris | Owner |


### Communications Interfaces


*Aplikasi dan server berkomunikasi lewat protokol HTTP (HTTPS bila server di-hosting) dengan format JSON.*


*Unggah foto memakai format multipart/form-data.*


*Header Authorization berformat “Bearer [access token]” dipakai pada semua endpoint yang dilindungi.*


*Server memakai kode status HTTP standar: 200 dan 201 untuk berhasil, 400 untuk input salah, 401 untuk belum login atau token tidak valid, 403 untuk akses ditolak, 404 untuk data tidak ditemukan, dan 500 untuk kesalahan server.*


*Jika perangkat tidak terhubung ke server, aplikasi menampilkan pesan “Tidak dapat terhubung ke server” dan menyediakan tombol Coba Lagi.*


## Other Nonfunctional Requirements


### Performance Requirements


*Layar daftar (produk, sesi live, pesanan) ditargetkan tampil dalam waktu sekitar 3 detik pada jaringan Wi-Fi untuk sampai 100 data.*


*Login ditargetkan selesai dalam waktu sekitar 3 detik pada jaringan Wi-Fi.*


*Layar Rekap ditargetkan tampil dalam waktu sekitar 5 detik pada jaringan Wi-Fi.*


*Daftar yang panjang ditampilkan per halaman (20 data) agar aplikasi tidak berat.*


*Angka waktu di atas adalah target dan belum diukur pada aplikasi yang sudah jadi.*


### Safety Requirements


*Aksi yang menghapus data harus meminta konfirmasi.*


*Stok produk tidak boleh bernilai negatif.*


*Pembatalan atau penghapusan pesanan harus mengembalikan stok agar data tetap benar.*


*Data yang dipakai oleh data lain (misalnya produk yang sudah punya pesanan) tidak boleh dihapus.*


### Security Requirements


*Password disimpan sebagai hash bcrypt.*


*Refresh token disimpan di database dalam bentuk hash dan dihapus saat logout.*


*Hak akses diperiksa di backend pada setiap endpoint.*


*Semua input divalidasi di aplikasi dan di backend. Query database memakai prepared statement untuk mencegah SQL injection.*


*Kredensial database dan kunci rahasia JWT disimpan di file konfigurasi (environment) dan tidak ikut di-commit ke GitHub.*


*Berkas yang diunggah harus bertipe JPG atau PNG dan berukuran maksimal 2 MB.*


### Software Quality Attributes


*Usability: layar sederhana, form mudah diisi, dan pencatatan satu pesanan dapat diselesaikan dalam beberapa langkah. Kemudahan penggunaan diutamakan di atas kelengkapan tampilan.*


*Reliability: aplikasi tidak boleh crash saat alur utama didemokan, dan kesalahan jaringan harus ditangani dengan pesan yang jelas.*


*Maintainability: kode memakai MVVM, struktur folder rapi, dan penamaan konsisten.*


*Testability: setiap requirement punya kode unik sehingga mudah diuji satu per satu.*


*Portability: aplikasi berjalan di Android 8.0 ke atas.*


## Other Requirements


*Database: skema database ada di Lampiran B. Relasi antar tabel memakai foreign key.*


*Bahasa: seluruh teks pada aplikasi memakai Bahasa Indonesia.*


*Format angka: nilai Rupiah ditampilkan dengan pemisah ribuan, misalnya Rp125.000.*


*Version control: pengerjaan dicatat di dua repository GitHub (mobile dan API) dengan commit bertahap, dan README di kedua repository diperbarui tiap minggu dari pertemuan 9 sampai 16.*


*Legal: project ini dibuat untuk keperluan pembelajaran dan tidak memproses transaksi pembayaran.*


## Appendix A: Glossary


| Istilah | Arti |
| --- | --- |
| Sesi Live | Satu kegiatan berjualan lewat live streaming di TikTok atau Shopee yang dicatat di Sellora. |
| Owner | Pemilik toko yang punya akses penuh ke aplikasi. |
| Staf | Akun yang dibuat Owner untuk membantu mencatat pesanan. |
| Pesanan | Catatan pembelian satu produk oleh satu pembeli pada satu sesi live. |
| Omzet | Jumlah total harga pesanan yang sudah dibayar dan tidak dibatalkan. |
| Produk terlaris | Produk dengan jumlah terjual terbanyak dari pesanan yang tidak dibatalkan. |
| Access Token | Token JWT berumur pendek (15 menit) yang dikirim di setiap request untuk membuktikan pengguna sudah login. |
| Refresh Token | Token berumur lebih lama (7 hari) yang dipakai untuk meminta access token baru. |
| Role | Peran pengguna (Owner atau Staf) yang menentukan hak akses. |
| CRUDS | Operasi Create, Read, Update, Delete, dan Search pada suatu data. |
| MVVM | Pola arsitektur yang memisahkan tampilan (View), logika dan state (ViewModel), dan data (Model). |
| Hash | Hasil pengacakan satu arah dari password atau token sehingga isi aslinya tidak dapat dibaca. |


## Appendix B: Analysis Models


*Lampiran ini berisi model analisis Sellora: diagram use case, diagram relasi entitas (ERD), definisi tabel, dan matriks hak akses.*


### B.1 Use Case Diagram


*Gambar B.1 Use case Sellora*


### B.2 Entity Relationship Diagram


*Relasi antar tabel: Kategori 1-N Produk, Produk 1-N Pesanan, Sesi Live 1-N Pesanan, User 1-N Sesi Live (pembuat sesi), dan User 1-N Pesanan (pencatat). Tabel refresh_tokens adalah tabel pendukung autentikasi.*


*Gambar B.2 ERD Sellora*



### Representasi teks Gambar B.1 — Use Case Sellora

Aktor:
- **Owner**
- **Staf**

Use case yang terlihat pada diagram:
- Register
- Login dan Logout
- Kelola Kategori (CRUDS)
- Kelola Produk (CRUDS)
- Lihat dan Cari Produk
- Kelola Sesi Live (CRUDS)
- Lihat dan Cari Sesi Live
- Catat, Lihat, Cari, dan Ubah Pesanan
- Hapus Pesanan
- Kelola Staf (CRUDS)
- Lihat Rekap Omzet dan Produk Terlaris
- Ekspor dan Lihat File Rekap

Hubungan aktor dengan use case mengikuti matriks hak akses pada Lampiran B: Owner memiliki seluruh akses; Staf dapat melihat/mencari produk dan sesi live serta mencatat, melihat, mencari, dan mengubah pesanan. Staf tidak memiliki akses untuk menghapus pesanan, mengelola kategori/produk/sesi/staf, melihat rekap, atau mengelola file rekap.

### Representasi teks Gambar B.2 — ERD Sellora

Relasi yang ditetapkan dalam dokumen:
- `kategori` 1 — N `produk`
- `produk` 1 — N `pesanan`
- `sesi_live` 1 — N `pesanan`
- `users` 1 — N `sesi_live` (user sebagai pembuat sesi)
- `users` 1 — N `pesanan` (user sebagai pencatat pesanan)
- `users` 1 — N `refresh_tokens` (tabel pendukung autentikasi; relasi CASCADE)

```mermaid
erDiagram
    users ||--o{ sesi_live : "membuat"
    users ||--o{ pesanan : "mencatat"
    users ||--o{ refresh_tokens : "memiliki"
    kategori ||--o{ produk : "mengelompokkan"
    produk ||--o{ pesanan : "dipesan"
    sesi_live ||--o{ pesanan : "memuat"
```

Definisi kolom, tipe data, primary key, foreign key, dan aturan referensial setiap tabel dicantumkan pada bagian **B.3 Definisi Tabel** di bawah.

### B.3 Definisi Tabel


*Tabel users*


| Atribut | Tipe | Keterangan |
| --- | --- | --- |
| id | INT | Primary key, auto increment |
| nama | VARCHAR(100) | Wajib |
| email | VARCHAR(100) | Wajib, unik |
| password | VARCHAR(255) | Hash bcrypt |
| role | ENUM('owner','staf') | Peran pengguna |
| created_at | DATETIME | Waktu dibuat |


*Tabel kategori*


| Atribut | Tipe | Keterangan |
| --- | --- | --- |
| id | INT | Primary key, auto increment |
| nama_kategori | VARCHAR(50) | Wajib, unik |
| deskripsi | VARCHAR(255) | Opsional |


*Tabel produk*


| Atribut | Tipe | Keterangan |
| --- | --- | --- |
| id | INT | Primary key, auto increment |
| kategori_id | INT | Foreign key ke kategori (RESTRICT) |
| nama | VARCHAR(100) | Wajib |
| harga | INT | Lebih dari 0 |
| stok | INT | 0 atau lebih |
| deskripsi | TEXT | Opsional |
| foto | VARCHAR(255) | Lokasi foto, opsional |
| created_at | DATETIME | Waktu dibuat |


*Tabel sesi_live*


| Atribut | Tipe | Keterangan |
| --- | --- | --- |
| id | INT | Primary key, auto increment |
| user_id | INT | Foreign key ke users (pembuat sesi) |
| judul | VARCHAR(100) | Wajib |
| platform | ENUM('TikTok','Shopee') | Wajib |
| tanggal | DATE | Wajib |
| jam_mulai | TIME | Wajib |
| jam_selesai | TIME | Opsional |
| status | ENUM('Direncanakan','Berlangsung','Selesai') | Status sesi |
| catatan | TEXT | Opsional |


*Tabel pesanan*


| Atribut | Tipe | Keterangan |
| --- | --- | --- |
| id | INT | Primary key, auto increment |
| sesi_live_id | INT | Foreign key ke sesi_live (RESTRICT) |
| produk_id | INT | Foreign key ke produk (RESTRICT) |
| user_id | INT | Foreign key ke users, pencatat pesanan (SET NULL) |
| nama_pembeli | VARCHAR(100) | Wajib |
| jumlah | INT | Minimal 1 |
| harga_satuan | INT | Harga produk saat pesanan dibuat |
| total_harga | INT | harga_satuan dikali jumlah |
| status_pembayaran | ENUM('Belum Dibayar','Dibayar') | Awal: Belum Dibayar |
| status_pesanan | ENUM('Baru','Dikemas','Dikirim','Selesai','Batal') | Awal: Baru |
| catatan | TEXT | Opsional |
| created_at | DATETIME | Waktu dibuat |


*Tabel refresh_tokens*


| Atribut | Tipe | Keterangan |
| --- | --- | --- |
| id | INT | Primary key, auto increment |
| user_id | INT | Foreign key ke users (CASCADE) |
| token_hash | VARCHAR(255) | Hash refresh token |
| expires_at | DATETIME | Waktu kedaluwarsa |


*Matriks hak akses*


| Fungsi | Owner | Staf |
| --- | --- | --- |
| Register | Ya | Tidak |
| Login, refresh token, dan logout | Ya | Ya |
| Kelola kategori (CRUDS) | Ya | Tidak |
| Lihat dan cari produk | Ya | Ya |
| Tambah, ubah, hapus produk | Ya | Tidak |
| Lihat dan cari sesi live | Ya | Ya |
| Tambah, ubah, hapus sesi live | Ya | Tidak |
| Tambah, lihat, cari, dan ubah pesanan | Ya | Ya |
| Hapus pesanan | Ya | Tidak |
| Kelola staf (CRUDS) | Ya | Tidak |
| Rekap omzet dan produk terlaris | Ya | Tidak |
| Ekspor dan lihat file rekap | Ya | Tidak |


## Appendix C: Issues List


| No | Isu | Status |
| --- | --- | --- |
| 1 | Framework backend REST API | Diputuskan: PHP + MySQL / REST API (seperti implementasi di repo 0015_API_Sellora) |
| 2 | Tempat menjalankan backend saat demo (laptop atau hosting) | TBD |
| 3 | Pemisahan data antar toko (multi-toko) | Di luar cakupan versi 1.0 |
| 4 | Format ekspor selain CSV (misalnya PDF) | Belum diputuskan |
| 5 | Jumlah minimal commit untuk repository API (per repository atau total) | Disediakan: Minimal 30 commit untuk repository Mobile (0015_Sellora). Repository API (0015_API_Sellora) bebas (tidak ada batas minimum commit). |
| 6 | Visibilitas repository (public atau private) saat link dikumpulkan | Disediakan: Repository Mobile dan API harus Public (dibuka untuk publik) saat koleksi link pengumpulan oleh dosen. |
| 7 | Pencocokan angka dan pesan error di SRS dengan kode aplikasi (token, paginasi, produk terlaris, grafik, foto, nama file CSV, pesan error) | Dilakukan setelah implementasi selesai |


---
## Catatan sumber
- Dokumen sumber: `SRS_Sellora (4).docx`.
- Panjang dokumen sumber: 30 halaman.
- Riwayat revisi, isi seluruh bab, requirement berkode, tabel endpoint, glosarium, definisi skema database, matriks hak akses, dan daftar isu dipertahankan dalam hasil konversi ini.
