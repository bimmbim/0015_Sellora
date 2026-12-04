Buat Entity Relationship Diagram (ERD) database MySQL untuk aplikasi "Sellora" dengan 6 tabel berikut. Tampilkan PK dan FK, dan gunakan nama kolom persis seperti ini.

users: id (PK, INT), nama (VARCHAR 100), email (VARCHAR 100, unik), password (VARCHAR 255), role (ENUM owner, staf), created_at (DATETIME)
kategori: id (PK, INT), nama_kategori (VARCHAR 50, unik), deskripsi (VARCHAR 255)
produk: id (PK, INT), kategori_id (FK ke kategori), nama (VARCHAR 100), harga (INT), stok (INT), deskripsi (TEXT), foto (VARCHAR 255), created_at (DATETIME)
sesi_live: id (PK, INT), user_id (FK ke users), judul (VARCHAR 100), platform (ENUM TikTok, Shopee), tanggal (DATE), jam_mulai (TIME), jam_selesai (TIME), status (ENUM Direncanakan, Berlangsung, Selesai), catatan (TEXT)
pesanan: id (PK, INT), sesi_live_id (FK ke sesi_live), produk_id (FK ke produk), user_id (FK ke users, pencatat), nama_pembeli (VARCHAR 100), jumlah (INT), harga_satuan (INT), total_harga (INT), status_pembayaran (ENUM Belum Dibayar, Dibayar), status_pesanan (ENUM Baru, Dikemas, Dikirim, Selesai, Batal), catatan (TEXT), created_at (DATETIME)
refresh_tokens: id (PK, INT), user_id (FK ke users), token_hash (VARCHAR 255), expires_at (DATETIME)

Relasi one-to-many: kategori ke produk, produk ke pesanan, sesi_live ke pesanan, users ke sesi_live, users ke pesanan, users ke refresh_tokens.