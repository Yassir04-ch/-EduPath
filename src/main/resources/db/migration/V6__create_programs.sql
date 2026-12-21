CREATE TABLE programs (
    id BIGSERIAL PRIMARY KEY,
    establishment_id BIGINT NOT NULL REFERENCES establishments(id) ON DELETE CASCADE,
    title VARCHAR(255) NOT NULL,
    duration_years INT,
    language VARCHAR(50),
    active BOOLEAN NOT NULL DEFAULT TRUE
);