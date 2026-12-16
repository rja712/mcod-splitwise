CREATE TABLE user_group_map (
    id       BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id  BIGINT NOT NULL,
    group_id BIGINT NOT NULL,

    UNIQUE (user_id, group_id),

    FOREIGN KEY (user_id)  REFERENCES users (id),
    FOREIGN KEY (group_id) REFERENCES groups (id)
);
