CREATE DATABASE IF NOT EXISTS fsad_platform;
USE fsad_platform;

CREATE TABLE IF NOT EXISTS app_users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(120) NOT NULL,
    email VARCHAR(180) NOT NULL UNIQUE,
    password VARCHAR(180) NOT NULL,
    role VARCHAR(20) NOT NULL
);

CREATE TABLE IF NOT EXISTS learning_events (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(160) NOT NULL,
    instructor VARCHAR(120) NOT NULL,
    category VARCHAR(20) NOT NULL,
    event_date DATE NOT NULL,
    event_time TIME NOT NULL,
    duration_minutes INT NOT NULL,
    stream_url VARCHAR(500) NOT NULL,
    description VARCHAR(1000)
);

CREATE TABLE IF NOT EXISTS event_registrations (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    event_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    registered_at DATETIME NOT NULL,
    CONSTRAINT uq_event_user UNIQUE (event_id, user_id),
    CONSTRAINT fk_registration_event FOREIGN KEY (event_id) REFERENCES learning_events(id),
    CONSTRAINT fk_registration_user FOREIGN KEY (user_id) REFERENCES app_users(id)
);

CREATE TABLE IF NOT EXISTS event_resources (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    event_id BIGINT NOT NULL,
    title VARCHAR(180) NOT NULL,
    type VARCHAR(40) NOT NULL,
    link VARCHAR(500) NOT NULL,
    CONSTRAINT fk_resource_event FOREIGN KEY (event_id) REFERENCES learning_events(id)
);
