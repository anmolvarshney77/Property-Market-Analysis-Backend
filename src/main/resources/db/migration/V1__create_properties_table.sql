CREATE TABLE IF NOT EXISTS properties (
    id                      BIGINT PRIMARY KEY,
    square_footage          DOUBLE PRECISION NOT NULL,
    bedrooms                INTEGER          NOT NULL,
    bathrooms               DOUBLE PRECISION NOT NULL,
    year_built              INTEGER          NOT NULL,
    lot_size                DOUBLE PRECISION NOT NULL,
    distance_to_city_center DOUBLE PRECISION NOT NULL,
    school_rating           DOUBLE PRECISION NOT NULL,
    price                   DOUBLE PRECISION NOT NULL
);
