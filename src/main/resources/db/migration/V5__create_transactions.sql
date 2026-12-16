CREATE TABLE transactions (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    group_id    BIGINT         NOT NULL,
    expense_id  BIGINT,
    payer_id    BIGINT         NOT NULL,
    receiver_id BIGINT         NOT NULL,
    amount      DECIMAL(19, 2) NOT NULL,
    type        VARCHAR(50)    NOT NULL,
    created_at  TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CHECK (type IN ('EXPENSE', 'SETTLEMENT')),
    CHECK (amount > 0),
    -- EXPENSE rows must link to an expense. SETTLEMENT rows must not.
    CHECK ((type = 'EXPENSE' AND expense_id IS NOT NULL)
        OR (type = 'SETTLEMENT' AND expense_id IS NULL)),
    -- Self-rows allowed for expenses only.
    CHECK (type <> 'SETTLEMENT' OR payer_id <> receiver_id),

    FOREIGN KEY (group_id)    REFERENCES groups (id),
    FOREIGN KEY (expense_id)  REFERENCES expenses (id) ON DELETE CASCADE,
    FOREIGN KEY (payer_id)    REFERENCES users (id),
    FOREIGN KEY (receiver_id) REFERENCES users (id)
);
