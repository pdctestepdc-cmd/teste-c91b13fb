package com.example.linguas.mapper;

import com.example.linguas.dto.CursoRequest;
import com.example.linguas.dto.CursoResponse;
import com.example.linguas.entity.Curso;
import org.springframework.stereotype.Component;

@Component
public class CursoMapper {

    public Curso toEntity(CursoRequest request) {
        Curso entity = new Curso();
        entity.setNome(request.nome());
        entity.setDescricao(request.descricao());
        return entity;
    }

    public CursoResponse toResponse(Curso entity) {
        return new CursoResponse(
            entity.getId(),
            entity.getNome(),
            entity.getDescricao()
        );
    }

    public void updateEntity(Curso entity, CursoRequest request) {
        entity.setNome(request.nome());
        entity.setDescricao(request.descricao());
    }
}
