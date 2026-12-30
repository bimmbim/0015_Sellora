<?php
$c = mysqli_connect("127.0.0.1", "root", "", "sellora");
if (!$c) {
    die("Connection failed: " . mysqli_connect_error());
}
echo "SHOW TABLES:\n";
$r = mysqli_query($c, "SHOW TABLES");
while ($t = mysqli_fetch_array($r)) {
    echo "  - " . $t[0] . "\n";
}
echo "\npesanan table structure:\n";
$r = mysqli_query($c, "DESCRIBE pesanan");
while ($f = mysqli_fetch_assoc($r)) {
    echo "  " . $f['Field'] . " " . $f['Type'] . " " . $f['Null'] . " " . $f['Key'] . " " . $f['Default'] . " " . $f['Extra'] . "\n";
}
echo "\nSHOW CREATE TABLE pesanan:\n";
$r = mysqli_query($c, "SHOW CREATE TABLE pesanan");
$row = mysqli_fetch_assoc($r);
echo $row['Create Table'] . "\n";
mysqli_close($c);
echo "Done.\n";