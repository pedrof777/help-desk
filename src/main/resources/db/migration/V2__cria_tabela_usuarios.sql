CREATE TABLE usuarios (
    id  BIGSERIAL   PRIMARY KEY,
    email   VARCHAR(150)    NOT NULL    UNIQUE,
    senha_hash  VARCHAR(100)    NOT NULL,
    papel   VARCHAR(20)     NOT NULL
);