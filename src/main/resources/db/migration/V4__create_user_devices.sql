CREATE TABLE user_devices
(
    device_id       VARCHAR(255) PRIMARY KEY,
    user_id         VARCHAR(128) NOT NULL,
    installation_id TEXT         NOT NULL UNIQUE,
    updated_at      TIMESTAMPTZ  NOT NULL DEFAULT NOW(),

    CONSTRAINT fk_user_devices_user
        FOREIGN KEY (user_id)
            REFERENCES users (uid)
            ON DELETE CASCADE
);

CREATE INDEX idx_user_devices_user_id
    ON user_devices (user_id);