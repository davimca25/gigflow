CREATE TABLE users (
                       id UUID PRIMARY KEY,
                       name TEXT NOT NULL,
                       email VARCHAR(255) NOT NULL UNIQUE,
                       password_hash TEXT NOT NULL,
                       active BOOLEAN NOT NULL DEFAULT TRUE,
                       created_at TIMESTAMPTZ NOT NULL,
                       updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE user_roles (
                            user_id UUID NOT NULL,
                            role TEXT NOT NULL CHECK (role IN ('CLIENT', 'BUSINESS', 'ADMIN')),
                            PRIMARY KEY (user_id, role),
                            FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
);