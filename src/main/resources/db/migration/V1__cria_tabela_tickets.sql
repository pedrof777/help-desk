CREATE TABLE tickets (
    id  BIGSERIAL   PRIMARY KEY,
    titulo  VARCHAR(150)    NOT NULL,
    prioridade VARCHAR(20)  NOT NULL ,
    status  VARCHAR(20) NOT NULL ,
    criado_em TIMESTAMP NOT NULL,
    prazo_sla TIMESTAMP NOT NULL
);