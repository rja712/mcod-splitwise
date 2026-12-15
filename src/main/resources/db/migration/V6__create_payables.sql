CREATE TABLE payables (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    receiver_id BIGINT         NOT NULL,
    payer_id    BIGINT         NOT NULL,
    amount      DECIMAL(19, 2) NOT NULL,
    group_id    BIGINT         NOT NULL,
    updated_at  TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,

    UNIQUE (group_id, payer_id, receiver_id),

    CHECK (receiver_id <> payer_id),
    CHECK (amount > 0),

    FOREIGN KEY (receiver_id) REFERENCES users (id),
    FOREIGN KEY (payer_id)    REFERENCES users (id),
    FOREIGN KEY (group_id)    REFERENCES groups (id)
);
