CREATE TABLE matriculas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    data_inscricao DATE,
    status VARCHAR(255),
    aluno_id BIGINT NOT NULL,
    curso_id BIGINT NOT NULL
);
