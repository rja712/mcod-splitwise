CREATE TABLE transaction_participants (
    id             BIGINT AUTO_INCREMENT PRIMARY KEY,
    transaction_id BIGINT         NOT NULL,
    participant_id BIGINT         NOT NULL,
    param          DECIMAL(19, 2),
    amount         DECIMAL(19, 2) NOT NULL,

    UNIQUE (transaction_id, participant_id),

    CHECK (param >= 0),
    CHECK (amount >= 0),

    FOREIGN KEY (transaction_id) REFERENCES transactions (id) ON DELETE CASCADE,
    FOREIGN KEY (participant_id) REFERENCES users (id)
);
