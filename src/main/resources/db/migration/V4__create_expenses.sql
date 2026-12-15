CREATE TABLE expenses (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id     BIGINT         NOT NULL,
    amount      DECIMAL(19, 2) NOT NULL,
    group_id    BIGINT,
    description VARCHAR(255),
    split_type  VARCHAR(50)    NOT NULL,
    created_at  TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CHECK (split_type IN ('EQUAL', 'SHARE', 'EXACT', 'PERCENTAGE')),

    FOREIGN KEY (user_id)  REFERENCES users (id),
    FOREIGN KEY (group_id) REFERENCES groups (id)
);
