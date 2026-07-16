ALTER TABLE aulas ADD CONSTRAINT fk_aulas_curso_id FOREIGN KEY (curso_id) REFERENCES cursos(id);
ALTER TABLE aulas ADD CONSTRAINT fk_aulas_professor_id FOREIGN KEY (professor_id) REFERENCES professors(id);
ALTER TABLE matriculas ADD CONSTRAINT fk_matriculas_aluno_id FOREIGN KEY (aluno_id) REFERENCES alunos(id);
ALTER TABLE matriculas ADD CONSTRAINT fk_matriculas_curso_id FOREIGN KEY (curso_id) REFERENCES cursos(id);
