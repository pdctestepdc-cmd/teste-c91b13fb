package com.example.linguas.mapper;

import com.example.linguas.dto.ProfessorRequest;
import com.example.linguas.dto.ProfessorResponse;
import com.example.linguas.entity.Professor;
import org.springframework.stereotype.Component;

@Component
public class ProfessorMapper {

    public Professor toEntity(ProfessorRequest request) {
        Professor entity = new Professor();
        entity.setNome(request.nome());
        entity.setEmail(request.email());
        entity.setEspecialidade(request.especialidade());
        return entity;
    }

    public ProfessorResponse toResponse(Professor entity) {
        return new ProfessorResponse(
            entity.getId(),
            entity.getNome(),
            entity.getEmail(),
            entity.getEspecialidade()
        );
    }

    public void updateEntity(Professor entity, ProfessorRequest request) {
        entity.setNome(request.nome());
        entity.setEmail(request.email());
        entity.setEspecialidade(request.especialidade());
    }
}
