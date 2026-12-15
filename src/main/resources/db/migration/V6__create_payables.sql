CREATE TABLE payables (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    receiver_id BIGINT         NOT NULL,
    payer_id    BIGINT         NOT NULL,
    amount      DECIMAL(19, 2) NOT NULL,
    group_id    BIGINT         NOT NULL,
    is_settled  BOOLEAN        NOT NULL DEFAULT FALSE,
    created_at  TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    settled_at  TIMESTAMP,

    CHECK (receiver_id <> payer_id),

    FOREIGN KEY (receiver_id) REFERENCES users (id),
    FOREIGN KEY (payer_id)    REFERENCES users (id),
    FOREIGN KEY (group_id)    REFERENCES groups (id)
);
