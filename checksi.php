<?php
$c = mysqli_connect("127.0.0.1", "root", "", "sellora");
$r = mysqli_query($c, "SELECT * FROM sesi_live");
while ($row = mysqli_fetch_assoc($r)) {
    echo "id: " . $row['id'] . ", judul: " . $row['judul'] . ", platform: " . $row['platform'] . ", tanggal: " . $row['tanggal'] . ", jam_mulai: " . $row['jam_mulai'] . ", status: " . $row['status'] . "\n";
}
mysqli_close($c);
?>