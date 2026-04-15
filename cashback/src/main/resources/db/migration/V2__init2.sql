CREATE TABLE IF NOT EXISTS processed_payment (
    id UUID PRIMARY KEY,
    payload TEXT NOT NULL
);