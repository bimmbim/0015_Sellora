<?php
$c = mysqli_connect("127.0.0.1", "root", "", "sellora");
$token = "eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJ1c2VyX2lkIjoyLCJyb2xlIjoib3duZXIiLCJpYXQiOjE3OTg1ODg2NTcsImV4cCI6MTc5ODU4OTU1N30.4ImZdFOvl-tJ8PiQIUj1p80OSZmbJc_V8LICdkJcam0";
$headers = ["Authorization: Bearer $token"];
$url = "http://localhost/0015_API_Sellora/api/produk?page=1";
$ch = curl_init($url);
curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
curl_setopt($ch, CURLOPT_HTTPHEADER, $headers);
$result = curl_exec($ch);
curl_close($ch);
echo "Status: " . curl_getinfo($ch, CURLINFO_HTTP_CODE) . "\n";
echo "Response: $result\n";
?>