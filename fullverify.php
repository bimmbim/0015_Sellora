<?php
$c = mysqli_connect("127.0.0.1", "root", "", "sellora");
if (!$c) {
    die("Connection failed: " . mysqli_connect_error());
}
echo "=== FULL VERIFICATION ===\n\n";

// Check all tables
$tables = mysqli_query($c, "SHOW TABLES");
$table_list = [];
while ($t = mysqli_fetch_array($tables)) {
    $table_list[] = $t[0];
    echo "Table: " . $t[0] . "\n";
}

// Check that staf is not in the list
if (in_array("staf", $table_list)) {
    echo "WARNING: staf table still exists!\n";
} else {
    echo "OK: staf table removed.\n";
}

// Check users count
echo "\nusers count: ";
$r = mysqli_query($c, "SELECT COUNT(*) FROM users");
$row = mysqli_fetch_array($r);
echo $row[0] . "\n";

// Check refresh_tokens count
echo "refresh_tokens count: ";
$r = mysqli_query($c, "SELECT COUNT(*) FROM refresh_tokens");
$row = mysqli_fetch_array($r);
echo $row[0] . "\n";

// Check views exist
echo "\nViews:\n";
$view_r = mysqli_query($c, "SHOW FULL TABLES WHERE Table_type = 'VIEW'");
while ($v = mysqli_fetch_array($view_r)) {
    echo "  - " . $v[0] . " (" . $v[1] . ")\n";
}

// Check foreign keys on produk
echo "\nproduk FK:\n";
$r = mysqli_query($c, "SHOW CREATE TABLE kategori");
$row = mysqli_fetch_array($r);
echo "  " . substr($row['Create Table'], 0, 200) . "...\n";

// Check pesanan foreign keys
echo "\npesanan FK:\n";
$r = mysqli_query($c, "SHOW CREATE TABLE pesanan");
$row = mysqli_fetch_array($r);
echo substr($row['Create Table'], 0, 500) . "...\n";

// Check refresh_tokens FK
echo "\nrefresh_tokens FK:\n";
$r = mysqli_query($c, "SHOW CREATE TABLE refresh_tokens");
$row = mysqli_fetch_array($r);
echo substr($row['Create Table'], 0, 500) . "...\n";

mysqli_close($c);
echo "\n=== DONE ===\n";
?>