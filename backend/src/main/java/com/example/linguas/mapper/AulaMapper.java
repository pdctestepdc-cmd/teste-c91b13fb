package com.example.linguas.mapper;

import com.example.linguas.dto.AulaRequest;
import com.example.linguas.dto.AulaResponse;
import com.example.linguas.entity.Aula;
import com.example.linguas.repository.CursoRepository;
import com.example.linguas.repository.ProfessorRepository;
import org.springframework.stereotype.Component;

@Component
public class AulaMapper {

    private final CursoRepository cursoRepository;
    private final ProfessorRepository professorRepository;

    public AulaMapper(CursoRepository cursoRepository, ProfessorRepository professorRepository) {
        this.cursoRepository = cursoRepository;
        this.professorRepository = professorRepository;
    }

    public Aula toEntity(AulaRequest request) {
        Aula entity = new Aula();
        entity.setData(request.data());
        entity.setHorario(request.horario());
        entity.setTopico(request.topico());
        if (request.cursoId() != null) {
            entity.setCurso(cursoRepository.getReferenceById(request.cursoId()));
        }
        if (request.professorId() != null) {
            entity.setProfessor(professorRepository.getReferenceById(request.professorId()));
        }
        return entity;
    }

    public AulaResponse toResponse(Aula entity) {
        return new AulaResponse(
            entity.getId(),
            entity.getData(),
            entity.getHorario(),
            entity.getTopico(),
            entity.getCurso() != null ? entity.getCurso().getId() : null,
            entity.getProfessor() != null ? entity.getProfessor().getId() : null
        );
    }

    public void updateEntity(Aula entity, AulaRequest request) {
        entity.setData(request.data());
        entity.setHorario(request.horario());
        entity.setTopico(request.topico());
        if (request.cursoId() != null) {
            entity.setCurso(cursoRepository.getReferenceById(request.cursoId()));
        }
        if (request.professorId() != null) {
            entity.setProfessor(professorRepository.getReferenceById(request.professorId()));
        }
    }
}
