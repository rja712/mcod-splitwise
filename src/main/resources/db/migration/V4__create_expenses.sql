CREATE TABLE expenses (
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    group_id     BIGINT         NOT NULL,
    payer_id     BIGINT         NOT NULL,
    amount       DECIMAL(19, 2) NOT NULL,
    description  VARCHAR(255),
    split_type   VARCHAR(50)    NOT NULL,
    participants JSON           NOT NULL,
    created_at   TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CHECK (split_type IN ('EQUAL', 'SHARE', 'EXACT', 'PERCENTAGE')),
    CHECK (amount > 0),

    FOREIGN KEY (group_id) REFERENCES groups (id),
    FOREIGN KEY (payer_id) REFERENCES users (id)
);
