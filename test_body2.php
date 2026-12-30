<?php
// Simulate what the API does
$_POST = [];
parse_str(file_get_contents('php://input'), $_POST);
echo "PARSED _POST: \n";
print_r($_POST);
echo "\n";

// Now test the key existence
$body = $_POST;
foreach(['nama_pembeli','catatan','status_pembayaran','status_pesanan'] as $f) {
    echo "key '$f' exists: " . (array_key_exists($f, $body) ? 'yes' : 'no') . " = " . ($body[$f] ?? 'null') . "\n";
}
?>
