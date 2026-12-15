CREATE TABLE transactions (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    type        VARCHAR(50)    NOT NULL,
    payer_id    BIGINT         NOT NULL,
    amount      DECIMAL(19, 2) NOT NULL,
    group_id    BIGINT         NOT NULL,
    description VARCHAR(255),
    split_type  VARCHAR(50)    NOT NULL,
    created_at  TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CHECK (type IN ('EXPENSE', 'SETTLEMENT')),
    CHECK (split_type IN ('EQUAL', 'SHARE', 'EXACT', 'PERCENTAGE')),
    CHECK (type <> 'SETTLEMENT' OR split_type = 'EXACT'),
    CHECK (amount > 0),

    FOREIGN KEY (payer_id) REFERENCES users (id),
    FOREIGN KEY (group_id) REFERENCES groups (id)
);
