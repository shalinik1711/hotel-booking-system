CREATE TABLE rooms (
                       id BIGSERIAL PRIMARY KEY,
                       hotel_id BIGINT NOT NULL,
                       room_number VARCHAR(10) NOT NULL,
                       type VARCHAR(50) NOT NULL,
                       price_per_night DECIMAL(10,2) NOT NULL,
                       is_available BOOLEAN DEFAULT TRUE,

                       CONSTRAINT fk_room_hotel
                           FOREIGN KEY (hotel_id)
                               REFERENCES hotels(id)
);