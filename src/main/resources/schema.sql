DROP TABLE IF EXISTS livro;

CREATE TABLE livro (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo          VARCHAR(150)    NOT NULL,
    autor           VARCHAR(100)    NOT NULL,
    isbn            VARCHAR(20)     NOT NULL UNIQUE,
    data_publicacao DATE,
    preco           DECIMAL(10, 2)  NOT NULL,
    disponivel      BOOLEAN         NOT NULL DEFAULT TRUE
);
