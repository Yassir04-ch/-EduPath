CREATE TABLE academic_records (
    id BIGSERIAL PRIMARY KEY,
    student_profile_id BIGINT NOT NULL REFERENCES student_profiles(id) ON DELETE CASCADE,
    graduation_year INT,
    general_average NUMERIC(4,2),
    mention VARCHAR(255)
);