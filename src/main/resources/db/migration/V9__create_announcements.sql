CREATE TABLE announcements (
    id BIGSERIAL PRIMARY KEY,
    establishment_id BIGINT NOT NULL REFERENCES establishments(id) ON DELETE CASCADE,
    academic_year_id BIGINT NOT NULL REFERENCES academic_years(id) ON DELETE CASCADE,
    title VARCHAR(255) NOT NULL,
    opening_date DATE,
    deadline DATE,
    seats INT,
    status VARCHAR(30) NOT NULL
);