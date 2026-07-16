CREATE TABLE aulas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    data DATE,
    horario TIME,
    topico VARCHAR(255),
    curso_id BIGINT NOT NULL,
    professor_id BIGINT NOT NULL
);
