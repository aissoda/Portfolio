-- 1. Create user table

CREATE TABLE users (
    id UUID PRIMARY KEY ,
    email VARCHAR(254) NOT NULL ,
    username VARCHAR(100) NOT NULL ,
    password_hash VARCHAR(255) NOT NULL ,
    role VARCHAR(20) NOT NULL,
    status VARCHAR(20) NOT NULL ,
    created_date TIMESTAMP NOT NULL ,
    modified_date TIMESTAMP NOT NULL,
    last_login_date TIMESTAMP ,
    version BIGINT NOT NULL DEFAULT 0,

    CONSTRAINT uk_users_email UNIQUE (email),
    CONSTRAINT uk_users_username UNIQUE (username)
)