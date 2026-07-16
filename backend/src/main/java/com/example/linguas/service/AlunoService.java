package com.example.linguas.service;

import com.example.linguas.dto.AlunoRequest;
import com.example.linguas.dto.AlunoResponse;
import com.example.linguas.entity.Aluno;
import com.example.linguas.exception.ResourceNotFoundException;
import com.example.linguas.mapper.AlunoMapper;
import com.example.linguas.repository.AlunoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AlunoService {

    private final AlunoRepository alunoRepository;
    private final AlunoMapper alunoMapper;

    public AlunoService(AlunoRepository alunoRepository,
                                AlunoMapper alunoMapper) {
        this.alunoRepository = alunoRepository;
        this.alunoMapper = alunoMapper;
    }

    @Transactional(readOnly = true)
    public List<AlunoResponse> findAll() {
        return alunoRepository.findAll().stream()
            .map(alunoMapper::toResponse)
            .toList();
    }

    @Transactional(readOnly = true)
    public AlunoResponse findById(Long id) {
        Aluno entity = alunoRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Aluno not found: " + id));
        return alunoMapper.toResponse(entity);
    }

    @Transactional
    public AlunoResponse create(AlunoRequest request) {
        Aluno entity = alunoMapper.toEntity(request);
        Aluno saved = alunoRepository.save(entity);
        return alunoMapper.toResponse(saved);
    }

    @Transactional
    public AlunoResponse update(Long id, AlunoRequest request) {
        Aluno entity = alunoRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Aluno not found: " + id));
        alunoMapper.updateEntity(entity, request);
        return alunoMapper.toResponse(entity);
    }

    @Transactional
    public void delete(Long id) {
        if (!alunoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Aluno not found: " + id);
        }
        alunoRepository.deleteById(id);
    }
}
