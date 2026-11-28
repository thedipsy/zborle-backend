
CREATE TABLE users (
                       uid VARCHAR(128) PRIMARY KEY,
                       display_name VARCHAR(50) NOT NULL,
                       created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
