PEDOMAN PROJECT AKHIR
PENGEMBANGAN APLIKASI MOBILE 2026
A. Deskripsi
Ujian akhir mata kuliah pengembangan aplikasi mobile akan dilaksanakan berbasis project untuk
menguji pengentahuan mahasiswa pada seluruh rangkaian mata kuliah sesuai dengan CPMK 1
sampai dengann CPMK 4.
B. Ketentuan Umum
1. Pengerjaan bersifat individu.
2. Project bersifat unique (Tidak boleh sama) antara mahasiswa.
3. Tidak ada keterlambatan pengumpulan project ujian akhir.
4. Mahasiswa wajib hadir presentasi project sesuai dengan jadwal yang sudah di tentukan.
5. Apabila mahasiswa tidak datang pada saat hari presentasi project ujian akhir tanpa
   keterangan, maka mahasiswa tersebut dianggap tidak mengikuti ujian akhir.
6. Apabila ada mahasiswa yang melakukan kecurangan, maka mahasiswa tersebut
   akan mendapatkan nilai maksimal D.
7. Apabila menggunakan selain Jetpack Compose maka akan mendapatkan nilai 0
   dikarenakan materi yang diberikan adalah Jetpack Compose.
8. Untuk Tema Project Akhir nanti silahkan untuk mengakses link G’Form yang akan
   disediakan di Myklass pada Pertemuan ke-8.
9. Project yang dibuat harus sama/selaras dengan SRS, Jika terdapat ketidaksamaan
   antara Project maka nilai akan dikurangi sebanyak 50%.
   C. Ketentuan Teknis
1. Wajib ada update progress setiap minggu minimal 1 progress ke dalam github
   yang dicantumkan ke dalam .readme dan wajib commit.
   • Buat repository dengan nama 4NIMBelakang_NamaProject
   • Minimal commit adalah 30.
   • Boleh menggunakan lebih dari 1 branch.
   D. Persyaratan Minimal Fitur Aplikasi
   Aplikasi harus mencakup implementasi dari seluruh materi ajar utama berikut:
   No Kategori Persyaratan Minimal
   1 Authentication Implementasi login dan register, Access Token (JWT), Refresh
   Token.
   2 Authorization
   Role-based UI atau hak akses terbatas pada fitur tertentu. Minimal 1
   level peran dan diperbolehkan lebih dari 1 peran.
   3
   Navigasi dan
   Routing
   Multi-page app hanya menggunakan Navigator Compose.
   4
   State
   Management
   Wajib menggunakan MVVM.
   5 Tabel/Data
   Minimal terdapat 4 Entitas Data Utama yang disimpan dan saling
   terhubung serta ditampilkan dalam UI, masing-masing dengan field
   dinamis.
   6 Features
   Harus ada minimal 5 fitur dengan method CRUDS penuh (Create,
   Read, Update, Delete, Search), baik untuk entitas lokal maupun data
   dari API.
   7
   REST API
   Integration
   Aplikasi harus melakukan request dan parsing JSON dari REST API
   (baik public API atau backend buatan sendiri).
   8 Database
   Database minimal MySQL. Jika ingin menggunakan Postgres, Cloud
   Database diperbolehkan.
   Database Room dilarang dipergunakan.
   9 File Storage Simpan dan baca file lokal.
   10 UI/UX UI/UX yang matang dengan hanya penerapan Jetpack Compose.
   E. Petunjuk Teknis
   Berikut merupakan petunjuk teknis:
1. Mahasiswa akan diberi jadwal masing-masing untuk presentasi project.
2. Mahasiswa akan diberi waktu untuk presentasi selama 15-30 menit yang terdiri dari
   penjelasan project, demo dan wawancara.
3. Mahasiswa wajib datang 15 menit sebelum waktu presentasi.
4. Pada saat memasuki ruangan, project sudah wajib di jalankan.
5. Mahasiswa wajib update status feature di readme github selama pengerjaan project.
   F. Penilaian
1. Fungsionalitas Aplikasi – 45%
   Sub-Aspek Bobot Deskripsi
   Implementasi Fitur
   Wajib
   25%
   Fitur utama berjalan sesuai ketentuan : login/register,
   CRUDS, db, API, dll.
   Navigasi, Alur
   Aplikasi, dan Validasi 10%
   Navigasi antar halaman jelas, data berpindah dengan
   benar, form memiliki validasi, dan alur tidak
   membingungkan.
   Bebas Bug Fatal saat
   Demo
   10%
   Tidak terjadi crash atau error besar saat aplikasi
   dijalankan dalam demo.
2. Arsitektur & Kualitas Kode – 15%
   Sub-Aspek Bobot Deskripsi
   Implementasi MVVM
   dengan benar
   10%
   State management terpisah dari UI
   Kerapihan &
   Konsistensi Kode
   5%
   Penamaan variabel, struktur folder, dan coding style rapi
   dan profesional.
3. Laporan Progess Proyek (GitHub) – 10%
   Sub-Aspek Bobot Deskripsi
   GitHub 10%
   Komitmen aktif dan bertahap (≥30 commit), repo rapi,
   ada README. Tidak push sekali jadi. Jika terdapat
   kejadian sekali push project jadi maka nilai laporan
   progess proyek akan 0.
4. Presentasi & Wawancara – 30%
   Sub-Aspek Bobot Deskripsi
   Penjelasan dan
   Demo Aplikasi 7%
   Presentasi runtut, mampu menjelaskan fitur dan alur
   aplikasi. Demo berjalan tanpa hambatan besar.
   Wawancara Teknis 18%
   Menjawab pertanyaan teknis terkait fitur, arsitektur, alur
   logika, pilihan teknologi, dsb.
   Sikap Profesional &
   Kesiapan 5%
   Datang tepat waktu, project siap dijalankan saat giliran,
   komunikasi lancar. 