--liquibase formatted sql

--changeset praveen-ikea:create-user-table
CREATE TABLE IF NOT EXISTS "app_user" (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) UNIQUE NOT NULL,
    phone BIGINT,
    address VARCHAR(255),
    reference VARCHAR(255),
    status VARCHAR(50) DEFAULT 'ACTIVE'
);

CREATE TABLE IF NOT EXISTS Payments (
      id SERIAL PRIMARY KEY,
      user_id BIGINT NOT NULL,
      amount FLOAT,
      date VARCHAR(255),
      interest_rate FLOAT,
      interest_type VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS receivables (
     id SERIAL PRIMARY KEY,
     user_id BIGINT NOT NULL,
     amount_paid FLOAT,
     amount_paid_date VARCHAR(255)
);