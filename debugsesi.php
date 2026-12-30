<?php
// Test sesi-live with detailed error reporting
error_reporting(E_ALL);
ini_set('display_errors', 1);

$c = mysqli_connect("127.0.0.1", "root", "", "sellora");
$token = "eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJ1c2VyX2lkIjoyLCJyb2xlIjoib3duZXIiLCJpYXQiOjE3OTg1ODg2NTcsImV4cCI6MTc5ODU4OTU1N30.4ImZdFOvl-tJ8PiQIUj1p80OSZmbJc_V8LICdkJcam0";
$headers = ["Authorization: Bearer $token"];

$url = "http://localhost/0015_API_Sellora/api/sesi-live";
$ch = curl_init($url);
curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
curl_setopt($ch, CURLOPT_HTTPHEADER, $headers);
curl_setopt($ch, CURLOPT_VERBOSE, true);
$result = curl_exec($ch);
$http_code = curl_getinfo($ch, CURLINFO_HTTP_CODE);
curl_close($ch);

echo "HTTP Status: $http_code\n";
echo "Response: $result\n";

// Also check MySQL error
mysqli_query($c, "SET NAMES utf8mb4");
$r = mysqli_query($c, "SHOW CREATE TABLE sesi_live");
$row = mysqli_fetch_assoc($r);
echo "\nCREATE TABLE sesi_live:\n" . $row['Create Table'] . "\n";

// Check if there's data
$q = mysqli_query($c, "SELECT * FROM sesi_live");
echo "Rows in sesi_live: " . mysqli_num_rows($q) . "\n";
?>