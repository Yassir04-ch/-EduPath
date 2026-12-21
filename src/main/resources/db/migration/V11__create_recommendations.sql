CREATE TABLE recommendations (
    id BIGSERIAL PRIMARY KEY,
    analysis_id BIGINT NOT NULL REFERENCES orientation_analyses(id) ON DELETE CASCADE,
    program_id BIGINT NOT NULL REFERENCES programs(id) ON DELETE CASCADE,
    eligibility VARCHAR(30),
    compatibility_score INT,
    rank_value INT
);