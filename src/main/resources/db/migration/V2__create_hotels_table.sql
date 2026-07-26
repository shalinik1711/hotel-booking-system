CREATE TABLE hotels (
                        id BIGSERIAL PRIMARY KEY,
                        name VARCHAR(150) NOT NULL,
                        location VARCHAR(255) NOT NULL,
                        description TEXT,
                        created_at TIMESTAMP NOT NULL
);