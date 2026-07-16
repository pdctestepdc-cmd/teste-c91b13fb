package com.example.linguas.service;

import com.example.linguas.dto.AulaRequest;
import com.example.linguas.dto.AulaResponse;
import com.example.linguas.entity.Aula;
import com.example.linguas.exception.ResourceNotFoundException;
import com.example.linguas.mapper.AulaMapper;
import com.example.linguas.repository.AulaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AulaService {

    private final AulaRepository aulaRepository;
    private final AulaMapper aulaMapper;

    public AulaService(AulaRepository aulaRepository,
                                AulaMapper aulaMapper) {
        this.aulaRepository = aulaRepository;
        this.aulaMapper = aulaMapper;
    }

    @Transactional(readOnly = true)
    public List<AulaResponse> findAll() {
        return aulaRepository.findAll().stream()
            .map(aulaMapper::toResponse)
            .toList();
    }

    @Transactional(readOnly = true)
    public AulaResponse findById(Long id) {
        Aula entity = aulaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Aula not found: " + id));
        return aulaMapper.toResponse(entity);
    }

    @Transactional
    public AulaResponse create(AulaRequest request) {
        Aula entity = aulaMapper.toEntity(request);
        Aula saved = aulaRepository.save(entity);
        return aulaMapper.toResponse(saved);
    }

    @Transactional
    public AulaResponse update(Long id, AulaRequest request) {
        Aula entity = aulaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Aula not found: " + id));
        aulaMapper.updateEntity(entity, request);
        return aulaMapper.toResponse(entity);
    }

    @Transactional
    public void delete(Long id) {
        if (!aulaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Aula not found: " + id);
        }
        aulaRepository.deleteById(id);
    }
}
