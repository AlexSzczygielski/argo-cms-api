CREATE TABLE users
(
    id         BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    email      TEXT                     NOT NULL UNIQUE,
    first_name TEXT                     NOT NULL,
    last_name  TEXT                     NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMP WITH TIME ZONE
);

CREATE TABLE posts
(
    id           BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    author_id    BIGINT                   NOT NULL REFERENCES users (id),
    title        TEXT                     NOT NULL,
    summary      TEXT,
    content      TEXT,
    status       VARCHAR(20)              NOT NULL CHECK (status IN ('DRAFT', 'PENDING', 'PUBLISHED')),
    created_at   TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    published_at TIMESTAMP WITH TIME ZONE,
    updated_at   TIMESTAMP WITH TIME ZONE,
    CHECK (status <> 'PUBLISHED' OR published_at IS NOT NULL)
);
