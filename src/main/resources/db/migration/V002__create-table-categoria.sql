CREATE TABLE despesas.categoria
(
    id                  BIGINT              NOT NULL,
    uuid                UUID        UNIQUE  NOT NULL,
    nome                VARCHAR(60)         NOT NULL,
    tipo_categoria      VARCHAR(20)         NOT NULL
);

ALTER TABLE despesas.categoria
    ADD CONSTRAINT pk_categoria PRIMARY KEY(id);

CREATE SEQUENCE despesas.categoria_seq START WITH 1 INCREMENT BY 1;