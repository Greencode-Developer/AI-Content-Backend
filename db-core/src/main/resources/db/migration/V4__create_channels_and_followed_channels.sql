CREATE TABLE channels (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    platform VARCHAR(20) NOT NULL DEFAULT 'FANPAGE',
    channel_url VARCHAR(2048) NOT NULL,
    display_name VARCHAR(255) NOT NULL,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    deleted_at TIMESTAMP,

    CONSTRAINT fk_channels_user
        FOREIGN KEY (user_id) REFERENCES users(id),
    CONSTRAINT uq_channels_user_url
        UNIQUE (user_id, channel_url),
    CONSTRAINT chk_channels_platform
        CHECK (platform = 'FANPAGE'),
    CONSTRAINT chk_channels_status
        CHECK (status IN ('ACTIVE', 'DELETED'))
);

CREATE INDEX idx_channels_user_status ON channels(user_id, status);

CREATE TABLE followed_channels (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    platform VARCHAR(20) NOT NULL DEFAULT 'FANPAGE',
    channel_url VARCHAR(2048) NOT NULL,
    display_name VARCHAR(255) NOT NULL,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    last_fetched_at TIMESTAMP,
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    deleted_at TIMESTAMP,

    CONSTRAINT fk_followed_channels_user
        FOREIGN KEY (user_id) REFERENCES users(id),
    CONSTRAINT uq_followed_channels_user_url
        UNIQUE (user_id, channel_url),
    CONSTRAINT chk_followed_channels_platform
        CHECK (platform = 'FANPAGE'),
    CONSTRAINT chk_followed_channels_status
        CHECK (status IN ('ACTIVE', 'DELETED'))
);

CREATE INDEX idx_followed_channels_user_status ON followed_channels(user_id, status);
