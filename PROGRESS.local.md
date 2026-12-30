# Progress lokal

- Fase 0: selesai audit syntax. Semua 14 file PHP lulus `php -l`. Logging dasar ada di index.php; log path khusus API masih perlu diperbaiki.
- Fase 1: router dan .htaccess diaudit; tidak ditemukan endpoint file/rekap. Perbaikan validasi router masih dilakukan.
- Fase 2: schema file sudah berisi enam tabel dan dua view sesuai SRS. Backup/database aktual NOT VERIFIED: mysqldump gagal karena MySQL tidak menerima koneksi 127.0.0.1:3306.
- Fase 3-5: perbaikan logging index.php dan koreksi jumlah_sesi rekap diterapkan. Controller masih memiliki area yang belum dapat diuji integrasi.
- Resume 2026-12-30 Fase 0: PASS - MySQL accepting SELECT 1 with root@127.0.0.1; API returning JSON 404 for unknown routes at http://localhost/0015_API_Sellora/api/unknown. Apache is running.
- Fase 1: Database migrated successfully. Key fixes: users.role removed DEFAULT 'staf', users.created_at changed from TIMESTAMP to DATETIME, kategori.deskripsi changed from TEXT to VARCHAR(255), kategori.updated_at removed, kategori.created_at changed to DATETIME, produk.harga/stok changed from int unsigned to int, produk.updated_at removed, produk.created_at changed to DATETIME, sesi_live added missing user_id INT NOT NULL FK, sesi_live.updated_at removed, sesi_live.status made NOT NULL (removed DEFAULT 'Direncanakan'), pesanan.harga_satuan/total_harga changed from decimal(12,2) to INT, pesanan.jumlah changed from int unsigned to INT, pesanan.updated_at removed, pesanan.created_at changed to DATETIME. Refresh tokens and views already matched SRS. Data preserved: 1 owner user, 1 refresh token row.
- Fase 2-5: Ready for full curl test now that MySQL is running and schema matches AGENTS.md section 3.
