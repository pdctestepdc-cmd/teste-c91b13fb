package com.example.linguas.mapper;

import com.example.linguas.dto.MatriculaRequest;
import com.example.linguas.dto.MatriculaResponse;
import com.example.linguas.entity.Matricula;
import com.example.linguas.repository.AlunoRepository;
import com.example.linguas.repository.CursoRepository;
import org.springframework.stereotype.Component;

@Component
public class MatriculaMapper {

    private final AlunoRepository alunoRepository;
    private final CursoRepository cursoRepository;

    public MatriculaMapper(AlunoRepository alunoRepository, CursoRepository cursoRepository) {
        this.alunoRepository = alunoRepository;
        this.cursoRepository = cursoRepository;
    }

    public Matricula toEntity(MatriculaRequest request) {
        Matricula entity = new Matricula();
        entity.setDataInscricao(request.dataInscricao());
        entity.setStatus(request.status());
        if (request.alunoId() != null) {
            entity.setAluno(alunoRepository.getReferenceById(request.alunoId()));
        }
        if (request.cursoId() != null) {
            entity.setCurso(cursoRepository.getReferenceById(request.cursoId()));
        }
        return entity;
    }

    public MatriculaResponse toResponse(Matricula entity) {
        return new MatriculaResponse(
            entity.getId(),
            entity.getDataInscricao(),
            entity.getStatus(),
            entity.getAluno() != null ? entity.getAluno().getId() : null,
            entity.getCurso() != null ? entity.getCurso().getId() : null
        );
    }

    public void updateEntity(Matricula entity, MatriculaRequest request) {
        entity.setDataInscricao(request.dataInscricao());
        entity.setStatus(request.status());
        if (request.alunoId() != null) {
            entity.setAluno(alunoRepository.getReferenceById(request.alunoId()));
        }
        if (request.cursoId() != null) {
            entity.setCurso(cursoRepository.getReferenceById(request.cursoId()));
        }
    }
}
