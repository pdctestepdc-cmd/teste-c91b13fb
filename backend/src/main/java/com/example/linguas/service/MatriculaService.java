package com.example.linguas.service;

import com.example.linguas.dto.MatriculaRequest;
import com.example.linguas.dto.MatriculaResponse;
import com.example.linguas.entity.Matricula;
import com.example.linguas.exception.ResourceNotFoundException;
import com.example.linguas.mapper.MatriculaMapper;
import com.example.linguas.repository.MatriculaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MatriculaService {

    private final MatriculaRepository matriculaRepository;
    private final MatriculaMapper matriculaMapper;

    public MatriculaService(MatriculaRepository matriculaRepository,
                                MatriculaMapper matriculaMapper) {
        this.matriculaRepository = matriculaRepository;
        this.matriculaMapper = matriculaMapper;
    }

    @Transactional(readOnly = true)
    public List<MatriculaResponse> findAll() {
        return matriculaRepository.findAll().stream()
            .map(matriculaMapper::toResponse)
            .toList();
    }

    @Transactional(readOnly = true)
    public MatriculaResponse findById(Long id) {
        Matricula entity = matriculaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Matricula not found: " + id));
        return matriculaMapper.toResponse(entity);
    }

    @Transactional
    public MatriculaResponse create(MatriculaRequest request) {
        Matricula entity = matriculaMapper.toEntity(request);
        Matricula saved = matriculaRepository.save(entity);
        return matriculaMapper.toResponse(saved);
    }

    @Transactional
    public MatriculaResponse update(Long id, MatriculaRequest request) {
        Matricula entity = matriculaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Matricula not found: " + id));
        matriculaMapper.updateEntity(entity, request);
        return matriculaMapper.toResponse(entity);
    }

    @Transactional
    public void delete(Long id) {
        if (!matriculaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Matricula not found: " + id);
        }
        matriculaRepository.deleteById(id);
    }
}
