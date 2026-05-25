CREATE TABLE customer (
                          id BIGSERIAL PRIMARY KEY,
                          name VARCHAR(255),
                          email VARCHAR(255)
);

CREATE TABLE orders (
                        id BIGSERIAL PRIMARY KEY,
                        amount NUMERIC
);