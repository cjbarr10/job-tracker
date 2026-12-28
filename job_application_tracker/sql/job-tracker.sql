-- Run this once in MySQL Workbench, logged in as root.
-- Running it a second time stops with "table already exists". It never deletes your data.

CREATE DATABASE IF NOT EXISTS job_tracker;

-- Same user as the course. Skipped if you already created it.
CREATE USER IF NOT EXISTS 'springstudent'@'%' IDENTIFIED BY 'springstudent';
GRANT ALL PRIVILEGES ON *.* TO 'springstudent'@'%';

USE job_tracker;

-- Spring Security's default table and column names.
CREATE TABLE users (
  username VARCHAR(50) NOT NULL PRIMARY KEY,
  password CHAR(68) NOT NULL,
  enabled TINYINT NOT NULL
);

CREATE TABLE authorities (
  username VARCHAR(50) NOT NULL,
  authority VARCHAR(50) NOT NULL,
  UNIQUE KEY authorities_idx_1 (username, authority),
  FOREIGN KEY (username) REFERENCES users (username)
);

CREATE TABLE job_application (
  id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) NOT NULL,
  company VARCHAR(100) NOT NULL,
  job_title VARCHAR(100) NOT NULL,
  status VARCHAR(20) NOT NULL,
  date_applied DATE DEFAULT NULL,
  job_link VARCHAR(500) DEFAULT NULL,
  notes VARCHAR(1000) DEFAULT NULL,
  FOREIGN KEY (username) REFERENCES users (username)
);

-- Two logins, both with the password fun123 (stored as a BCrypt hash).
-- Two, so you can check that each user sees only their own applications.
INSERT INTO users VALUES
  ('cj', '{bcrypt}$2a$10$O0iR9IZdegk.ZuEd471Wi.DzayKr2tkTfBTdAkdtlCDT0UvNBOB2G', 1),
  ('demo', '{bcrypt}$2a$10$LYkU0ImWyCdZ2t50Z9mGWOySDtq.KEIvhkmNqkgKSeOb73kZh.aXS', 1);

INSERT INTO authorities VALUES
  ('cj', 'ROLE_USER'),
  ('demo', 'ROLE_USER');
