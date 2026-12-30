<?php
$c = mysqli_connect("127.0.0.1", "root", "", "sellora");
$token = "eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJ1c2VyX2lkIjoyLCJyb2xlIjoib3duZXIiLCJpYXQiOjE3OTg1ODg2NTcsImV4cCI6MTc5ODU4OTU1N30.4ImZdFOvl-tJ8PiQIUj1p80OSZmbJc_V8LICdkJcam0";
$headers = ["Authorization: Bearer $token"];

// Test produk with search
$url = "http://localhost/0015_API_Sellora/api/produk?search=ZZTEST";
$ch = curl_init($url);
curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
curl_setopt($ch, CURLOPT_HTTPHEADER, $headers);
$result = curl_exec($ch);
curl_close($ch);
echo "Produk with search 'ZZTEST': Status " . curl_getinfo($ch, CURLINFO_HTTP_CODE) . "\n";
echo "Response: $result\n\n";

// Test kategori with search
$url = "http://localhost/0015_API_Sellora/api/kategori?search=ZZTEST";
$ch = curl_init($url);
curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
curl_setopt($ch, CURLOPT_HTTPHEADER, $headers);
$result = curl_exec($ch);
curl_close($ch);
echo "Kategori with search 'ZZTEST': Status " . curl_getinfo($ch, CURLINFO_HTTP_CODE) . "\n";
echo "Response: $result\n\n";

// Test sesi-live list
$url = "http://localhost/0015_API_Sellora/api/sesi-live";
$ch = curl_init($url);
curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
curl_setopt($ch, CURLOPT_HTTPHEADER, $headers);
$result = curl_exec($ch);
curl_close($ch);
echo "Sesi Live list: Status " . curl_getinfo($ch, CURLINFO_HTTP_CODE) . "\n";
echo "Response: $result\n\n";

// Test pesanan list
$url = "http://localhost/0015_API_Sellora/api/pesanan";
$ch = curl_init($url);
curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
curl_setopt($ch, CURLOPT_HTTPHEADER, $headers);
$result = curl_exec($ch);
curl_close($ch);
echo "Pesanan list: Status " . curl_getinfo($ch, CURLINFO_HTTP_CODE) . "\n";
echo "Response: $result\n\n";
?>