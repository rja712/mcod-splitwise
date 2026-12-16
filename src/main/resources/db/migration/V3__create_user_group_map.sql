CREATE TABLE user_group_map (
    user_id  BIGINT NOT NULL,
    group_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, group_id),
    FOREIGN KEY (user_id)  REFERENCES users (id),
    FOREIGN KEY (group_id) REFERENCES groups (id)
);
