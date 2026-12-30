<?php
$c = mysqli_connect("127.0.0.1", "root", "", "sellora");
$r = mysqli_query($c, "SELECT * FROM users");
while ($row = mysqli_fetch_assoc($r)) {
    echo "User: " . print_r($row, true) . "\n";
}
mysqli_close($c);
?>