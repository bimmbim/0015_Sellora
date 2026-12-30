<?php
$c = new mysqli("127.0.0.1", "root", "", "sellora");
if ($c->connect_error) {
    die("Connection failed: " . $c->connect_error);
}
$sql = "INSERT INTO sesi_live (judul, platform, tanggal, jam_mulai, status) VALUES ('ZZTEST Sessi', 'TikTok', '2026-12-30', '14:00:00', 'Direncanakan')";
if ($c->query($sql) === TRUE) {
    echo "Inserted sesi_live successfully\n";
} else {
    echo "Error: " . $c->error . "\n";
}
// Verify
$r = $c->query("SELECT id, judul, platform, tanggal, jam_mulai, status FROM sesi_live");
while ($row = $r->fetch_assoc()) {
    echo "ID: " . $row['id'] . ", Judul: " . $row['judul'] . ", Platform: " . $row['platform'] . ", Tanggal: " . $row['tanggal'] . ", Jam: " . $row['jam_mulai'] . ", Status: " . $row['status'] . "\n";
}
$c->close();
?>