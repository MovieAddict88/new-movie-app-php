<?php
header('Content-Type: application/json');
require_once '../includes/config.php';

$conn = db_connect();
if (!$conn) {
    http_response_code(500);
    echo json_encode(['status' => 'error', 'message' => 'Database connection failed']);
    exit;
}

$input = json_decode(file_get_contents('php://input'), true);

if (!$input || !isset($input['action'])) {
    http_response_code(400);
    echo json_encode(['status' => 'error', 'message' => 'Invalid input. Missing action.']);
    exit;
}

$action = $input['action'];

switch ($action) {
    case 'register':
        if (!isset($input['username']) || !isset($input['email']) || !isset($input['password'])) {
            http_response_code(400);
            echo json_encode(['status' => 'error', 'message' => 'Missing registration details.']);
            exit;
        }
        $username = $input['username'];
        $email = $input['email'];
        $password = $input['password'];

        // Check if email already exists
        $stmt = $conn->prepare("SELECT id FROM users WHERE email = ?");
        $stmt->bind_param("s", $email);
        $stmt->execute();
        $stmt->store_result();
        if ($stmt->num_rows > 0) {
            http_response_code(409);
            echo json_encode(['status' => 'error', 'message' => 'Email already registered.']);
            $stmt->close();
            exit;
        }
        $stmt->close();

        // Hash password and insert user
        $password_hash = password_hash($password, PASSWORD_BCRYPT);
        $stmt = $conn->prepare("INSERT INTO users (username, email, password_hash) VALUES (?, ?, ?)");
        $stmt->bind_param("sss", $username, $email, $password_hash);
        if ($stmt->execute()) {
            $user_id = $stmt->insert_id;
            echo json_encode(['status' => 'success', 'message' => 'Registration successful.', 'user_id' => $user_id]);
        } else {
            http_response_code(500);
            echo json_encode(['status' => 'error', 'message' => 'Registration failed.']);
        }
        $stmt->close();
        break;
    case 'login':
        if (!isset($input['email']) || !isset($input['password'])) {
            http_response_code(400);
            echo json_encode(['status' => 'error', 'message' => 'Missing login details.']);
            exit;
        }
        $email = $input['email'];
        $password = $input['password'];

        $stmt = $conn->prepare("SELECT id, username, password_hash FROM users WHERE email = ?");
        $stmt->bind_param("s", $email);
        $stmt->execute();
        $stmt->store_result();
        if ($stmt->num_rows > 0) {
            $stmt->bind_result($user_id, $username, $password_hash);
            $stmt->fetch();
            if (password_verify($password, $password_hash)) {
                echo json_encode([
                    'status' => 'success',
                    'message' => 'Login successful.',
                    'user' => [
                        'id' => $user_id,
                        'username' => $username,
                        'email' => $email
                    ]
                ]);
            } else {
                http_response_code(401);
                echo json_encode(['status' => 'error', 'message' => 'Invalid credentials.']);
            }
        } else {
            http_response_code(404);
            echo json_encode(['status' => 'error', 'message' => 'User not found.']);
        }
        $stmt->close();
        break;
    case 'guest':
        // Handle guest access
        echo json_encode(['status' => 'success', 'message' => 'Guest access granted.']);
        break;
    default:
        http_response_code(400);
        echo json_encode(['status' => 'error', 'message' => 'Invalid action.']);
        break;
}

$conn->close();
?>
