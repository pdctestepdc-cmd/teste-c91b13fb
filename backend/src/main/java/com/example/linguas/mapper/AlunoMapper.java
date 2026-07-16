package com.example.linguas.mapper;

import com.example.linguas.dto.AlunoRequest;
import com.example.linguas.dto.AlunoResponse;
import com.example.linguas.entity.Aluno;
import org.springframework.stereotype.Component;

@Component
public class AlunoMapper {

    public Aluno toEntity(AlunoRequest request) {
        Aluno entity = new Aluno();
        entity.setNome(request.nome());
        entity.setEmail(request.email());
        entity.setTelefone(request.telefone());
        return entity;
    }

    public AlunoResponse toResponse(Aluno entity) {
        return new AlunoResponse(
            entity.getId(),
            entity.getNome(),
            entity.getEmail(),
            entity.getTelefone()
        );
    }

    public void updateEntity(Aluno entity, AlunoRequest request) {
        entity.setNome(request.nome());
        entity.setEmail(request.email());
        entity.setTelefone(request.telefone());
    }
}
