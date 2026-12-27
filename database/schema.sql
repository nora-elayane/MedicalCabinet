-- Medical Cabinet: database and table used by PatientDAO
CREATE DATABASE IF NOT EXISTS medical_cabinet
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE medical_cabinet;

CREATE TABLE IF NOT EXISTS patients (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name  VARCHAR(100) NOT NULL,
    phone      CHAR(10)     NOT NULL,
    email      VARCHAR(255) NOT NULL,
    birth_date DATE         NOT NULL,
    gender     CHAR(1)      NOT NULL CHECK (gender IN ('M', 'F')),
    adress     VARCHAR(255) NULL
);