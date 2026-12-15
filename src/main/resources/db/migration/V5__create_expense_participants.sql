CREATE TABLE expense_participants (
    id             BIGINT AUTO_INCREMENT PRIMARY KEY,
    expense_id     BIGINT NOT NULL,
    participant_id BIGINT NOT NULL,
    param          DECIMAL(19, 2),

    FOREIGN KEY (expense_id)     REFERENCES expenses (id),
    FOREIGN KEY (participant_id) REFERENCES users (id)
);
