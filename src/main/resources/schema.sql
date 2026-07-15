-- Create the database
CREATE DATABASE IF NOT EXISTS threat_detection_db;
USE threat_detection_db;

CREATE TABLE IF NOT EXISTS users (
    id          BIGINT          AUTO_INCREMENT PRIMARY KEY,
    username    VARCHAR(50)     NOT NULL UNIQUE,
    email       VARCHAR(100)    NOT NULL UNIQUE,
    password    VARCHAR(255)    NOT NULL,
    role        VARCHAR(20)     NOT NULL DEFAULT 'ROLE_USER',
    created_at  TIMESTAMP       DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS threat_reports (
    id              BIGINT          AUTO_INCREMENT PRIMARY KEY,
    title           VARCHAR(100)    NOT NULL,
    description     TEXT            NOT NULL,
    suspicious_url  VARCHAR(255),
    severity        VARCHAR(20)     NOT NULL DEFAULT 'LOW',
    reported_at     TIMESTAMP       DEFAULT CURRENT_TIMESTAMP,
    user_id         BIGINT          NOT NULL,
    CONSTRAINT fk_user
        FOREIGN KEY (user_id) REFERENCES users(id)
        ON DELETE CASCADE
);

-- Default admin user (password: admin123)
INSERT INTO users (username, email, password, role)
VALUES (
    'admin',
    'admin@threatdetect.com',
    '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWq',
    'ROLE_ADMIN'
);
