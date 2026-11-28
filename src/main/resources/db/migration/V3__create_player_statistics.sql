CREATE TABLE player_statistics
(
    user_id VARCHAR(128) PRIMARY KEY
        REFERENCES users (uid) ON DELETE CASCADE,

    games_played INTEGER NOT NULL DEFAULT 0,
    games_won INTEGER NOT NULL DEFAULT 0,

    current_streak INTEGER NOT NULL DEFAULT 0,
    max_streak INTEGER NOT NULL DEFAULT 0,

    guess_distribution JSONB NOT NULL
                                         DEFAULT '{
                                           "1": 0,
                                           "2": 0,
                                           "3": 0,
                                           "4": 0,
                                           "5": 0,
                                           "6": 0
                                         }'::jsonb,
    last_completed_date DATE,
    last_won_date DATE,

    CONSTRAINT chk_games_played
        CHECK (games_played >= 0),

    CONSTRAINT chk_games_won
        CHECK (games_won >= 0 AND games_won <= games_played),

    CONSTRAINT chk_streaks
        CHECK (
            current_streak >= 0
                AND max_streak >= current_streak
            ),

    CONSTRAINT chk_guess_distribution
        CHECK (jsonb_typeof(guess_distribution) = 'object')
);
