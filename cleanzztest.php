<?php
$c = new mysqli("127.0.0.1", "root", "", "sellora");

// Delete ZZTEST data in correct order due to foreign keys
// pesanan has user_id and nama_pembeli
$sqls = [
    "DELETE FROM pesanan WHERE nama_pembeli LIKE 'ZZTEST%' OR sesi_live_id IN (SELECT id FROM sesi_live WHERE judul LIKE 'ZZTEST%')",
    "DELETE FROM sesi_live WHERE judul LIKE 'ZZTEST%'",
    "DELETE FROM produk WHERE nama LIKE 'ZZTEST%'",
    "DELETE FROM kategori WHERE nama_kategori LIKE 'ZZTEST%'",
    "DELETE FROM users WHERE email LIKE 'ZZTEST%' OR nama LIKE 'ZZTEST%'",
];
foreach ($sqls as $sql) {
    if ($c->query($sql) === TRUE) {
        echo "Executed: " . substr($sql, 0, 50) . "...\n";
    } else {
        echo "Error: " . $c->error . "\n";
    }
}

$c->close();
echo "Done.\n";