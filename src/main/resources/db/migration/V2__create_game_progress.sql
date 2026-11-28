CREATE TABLE game_progress
(
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id VARCHAR(128) NOT NULL REFERENCES users (uid) ON DELETE CASCADE,
    origin_device_id UUID NOT NULL,
    game_date DATE NOT NULL,
    guesses JSONB NOT NULL DEFAULT '[]'::jsonb,
    status VARCHAR(20)  NOT NULL  DEFAULT 'IN_PROGRESS',
    revision BIGINT NOT NULL DEFAULT 0,
    updated_at TIMESTAMPTZ  NOT NULL DEFAULT NOW(),

    CONSTRAINT uq_game_progress_user_date
        UNIQUE (user_id, game_date),

    CONSTRAINT chk_game_progress_status
        CHECK (status IN ('IN_PROGRESS', 'WON', 'LOST')),

    CONSTRAINT chk_game_progress_revision
        CHECK (revision >= 0),

    CONSTRAINT chk_game_progress_guesses
        CHECK (jsonb_typeof(guesses) = 'array')
);
