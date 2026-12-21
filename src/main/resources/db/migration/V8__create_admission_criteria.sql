CREATE TABLE admission_criteria (
    id BIGSERIAL PRIMARY KEY,
    program_id BIGINT NOT NULL REFERENCES programs(id) ON DELETE CASCADE,
    academic_year_id BIGINT NOT NULL REFERENCES academic_years(id) ON DELETE CASCADE,
    min_average NUMERIC(4,2),
    other_conditions TEXT,
    verified_at DATE,
    data_source VARCHAR(30)
);