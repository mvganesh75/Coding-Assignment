<?php
header("Content-Type: application/json; charset=UTF-8");
header("Access-Control-Allow-Origin: *");

$host = "localhost";
$user = "root";
$pass = "";
$db   = "jala_db";

$conn = new mysqli($host, $user, $pass, $db);
if ($conn->connect_error) {
  http_response_code(500);
  echo json_encode(["error" => "Database connection failed: " . $conn->connect_error]);
  exit;
}

$sql = "SELECT id, name, email, course FROM students ORDER BY id ASC";
$result = $conn->query($sql);

$rows = [];
if ($result) {
  while ($row = $result->fetch_assoc()) {
    $rows[] = $row;
  }
}

echo json_encode($rows);
$conn->close();
?>
