CREATE TABLE IF NOT EXISTS tokens (
    id         SERIAL       PRIMARY KEY,
    user_id    INTEGER      NOT NULL,
    token      VARCHAR(255) UNIQUE NOT NULL,
    created_at TIMESTAMP    NOT NULL,
    expires_at TIMESTAMP    NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id)
);