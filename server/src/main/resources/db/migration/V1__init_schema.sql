CREATE TABLE users
(
    id       BIGINT       NOT NULL AUTO_INCREMENT,
    email    VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    PRIMARY KEY (id)
);

CREATE TABLE terms
(
    id          BIGINT       NOT NULL AUTO_INCREMENT,
    name        VARCHAR(255) NOT NULL UNIQUE,
    category    VARCHAR(255),
    description TEXT         NOT NULL,
    example     TEXT,
    PRIMARY KEY (id)
);

CREATE TABLE term_aliases
(
    term_id BIGINT       NOT NULL,
    alias   VARCHAR(255),
    FOREIGN KEY (term_id) REFERENCES terms (id)
);

CREATE TABLE words
(
    id         BIGINT NOT NULL AUTO_INCREMENT,
    user_id    BIGINT NOT NULL,
    term_id    BIGINT NOT NULL,
    created_at DATETIME(6),
    PRIMARY KEY (id),
    UNIQUE KEY uk_user_term (user_id, term_id),
    FOREIGN KEY (user_id) REFERENCES users (id),
    FOREIGN KEY (term_id) REFERENCES terms (id)
);
