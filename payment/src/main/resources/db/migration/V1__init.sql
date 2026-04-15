CREATE TABLE IF NOT EXISTS payment (
    id BIGSERIAL PRIMARY KEY,
    amount NUMERIC NOT NULL,
    user_email TEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS outbox_event (
    id UUID PRIMARY KEY,
    payload TEXT NOT NULL,
    created_at timestamptz NOT NULL,
    status INTEGER NOT NULL DEFAULT 0
);