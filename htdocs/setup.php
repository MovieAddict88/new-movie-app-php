<?php
require_once 'includes/config.php';

echo "Running Setup Script...\n";

$conn = db_connect();

if (!$conn) {
    die("Script aborted: Could not connect to the database.\n");
}

echo "Database connection successful.\n";

// Table creation queries
$queries = [
    "CREATE TABLE IF NOT EXISTS `users` (
        `id` INT AUTO_INCREMENT PRIMARY KEY,
        `username` VARCHAR(50) NOT NULL,
        `email` VARCHAR(100) NOT NULL UNIQUE,
        `password_hash` VARCHAR(255) NOT NULL,
        `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;",

    "CREATE TABLE IF NOT EXISTS `movies` (
        `id` INT AUTO_INCREMENT PRIMARY KEY,
        `tmdb_id` INT UNIQUE,
        `title` VARCHAR(255) NOT NULL,
        `description` TEXT,
        `poster_path` VARCHAR(255),
        `backdrop_path` VARCHAR(255),
        `release_date` DATE,
        `rating` DECIMAL(3,1),
        `parental_rating` VARCHAR(20),
        `runtime` INT,
        `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;",

    "CREATE TABLE IF NOT EXISTS `tv_series` (
        `id` INT AUTO_INCREMENT PRIMARY KEY,
        `tmdb_id` INT UNIQUE,
        `title` VARCHAR(255) NOT NULL,
        `description` TEXT,
        `poster_path` VARCHAR(255),
        `backdrop_path` VARCHAR(255),
        `first_air_date` DATE,
        `last_air_date` DATE,
        `rating` DECIMAL(3,1),
        `parental_rating` VARCHAR(20),
        `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;",

    "CREATE TABLE IF NOT EXISTS `seasons` (
        `id` INT AUTO_INCREMENT PRIMARY KEY,
        `series_id` INT NOT NULL,
        `tmdb_season_id` INT UNIQUE,
        `season_number` INT NOT NULL,
        `title` VARCHAR(255),
        `description` TEXT,
        `poster_path` VARCHAR(255),
        `air_date` DATE,
        FOREIGN KEY (`series_id`) REFERENCES `tv_series`(`id`) ON DELETE CASCADE
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;",

    "CREATE TABLE IF NOT EXISTS `episodes` (
        `id` INT AUTO_INCREMENT PRIMARY KEY,
        `season_id` INT NOT NULL,
        `tmdb_episode_id` INT UNIQUE,
        `episode_number` INT NOT NULL,
        `title` VARCHAR(255),
        `description` TEXT,
        `still_path` VARCHAR(255),
        `air_date` DATE,
        `runtime` INT,
        FOREIGN KEY (`season_id`) REFERENCES `seasons`(`id`) ON DELETE CASCADE
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;",

    "CREATE TABLE IF NOT EXISTS `live_tv` (
        `id` INT AUTO_INCREMENT PRIMARY KEY,
        `title` VARCHAR(255) NOT NULL,
        `description` TEXT,
        `poster_path` VARCHAR(255),
        `rating` DECIMAL(3,1) DEFAULT 0.0,
        `parental_rating` VARCHAR(20) DEFAULT 'N/A',
        `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;",

    "CREATE TABLE IF NOT EXISTS `servers` (
        `id` INT AUTO_INCREMENT PRIMARY KEY,
        `content_id` INT NOT NULL,
        `content_type` ENUM('movie', 'episode', 'live') NOT NULL,
        `server_name` VARCHAR(100) NOT NULL,
        `server_url` VARCHAR(512) NOT NULL,
        `drm_license_url` VARCHAR(512) NULL,
        `is_mpd` BOOLEAN DEFAULT FALSE
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;",

    "CREATE TABLE IF NOT EXISTS `genres` (
        `id` INT PRIMARY KEY,
        `name` VARCHAR(50) NOT NULL
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;",

    "CREATE TABLE IF NOT EXISTS `content_genres` (
        `content_id` INT NOT NULL,
        `content_type` ENUM('movie', 'tv_series') NOT NULL,
        `genre_id` INT NOT NULL,
        PRIMARY KEY (`content_id`, `content_type`, `genre_id`),
        FOREIGN KEY (`genre_id`) REFERENCES `genres`(`id`) ON DELETE CASCADE
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;",

    "CREATE TABLE IF NOT EXISTS `interactions` (
        `id` INT AUTO_INCREMENT PRIMARY KEY,
        `content_id` INT NOT NULL,
        `content_type` ENUM('movie', 'tv_series') NOT NULL,
        `views` INT DEFAULT 0,
        `likes` INT DEFAULT 0,
        `dislikes` INT DEFAULT 0,
        UNIQUE KEY `content_interaction` (`content_id`, `content_type`)
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;",

    "CREATE TABLE IF NOT EXISTS `watch_later` (
        `id` INT AUTO_INCREMENT PRIMARY KEY,
        `user_id` INT NOT NULL,
        `content_id` INT NOT NULL,
        `content_type` ENUM('movie', 'tv_series', 'live') NOT NULL,
        `added_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
        FOREIGN KEY (`user_id`) REFERENCES `users`(`id`) ON DELETE CASCADE
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;"
];

foreach ($queries as $query) {
    if ($conn->query($query) === TRUE) {
        // Extract table name for logging
        preg_match('/CREATE TABLE IF NOT EXISTS `(.*?)`/', $query, $matches);
        $tableName = $matches[1] ?? 'unknown_table';
        echo "Table '{$tableName}' created successfully or already exists.\n";
    } else {
        preg_match('/CREATE TABLE IF NOT EXISTS `(.*?)`/', $query, $matches);
        $tableName = $matches[1] ?? 'unknown_table';
        echo "Error creating table '{$tableName}': " . $conn->error . "\n";
    }
}

echo "Setup script finished.\n";
$conn->close();
?>
