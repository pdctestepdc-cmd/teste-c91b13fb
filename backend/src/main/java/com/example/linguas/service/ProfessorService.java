package com.example.linguas.service;

import com.example.linguas.dto.ProfessorRequest;
import com.example.linguas.dto.ProfessorResponse;
import com.example.linguas.entity.Professor;
import com.example.linguas.exception.ResourceNotFoundException;
import com.example.linguas.mapper.ProfessorMapper;
import com.example.linguas.repository.ProfessorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProfessorService {

    private final ProfessorRepository professorRepository;
    private final ProfessorMapper professorMapper;

    public ProfessorService(ProfessorRepository professorRepository,
                                ProfessorMapper professorMapper) {
        this.professorRepository = professorRepository;
        this.professorMapper = professorMapper;
    }

    @Transactional(readOnly = true)
    public List<ProfessorResponse> findAll() {
        return professorRepository.findAll().stream()
            .map(professorMapper::toResponse)
            .toList();
    }

    @Transactional(readOnly = true)
    public ProfessorResponse findById(Long id) {
        Professor entity = professorRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Professor not found: " + id));
        return professorMapper.toResponse(entity);
    }

    @Transactional
    public ProfessorResponse create(ProfessorRequest request) {
        Professor entity = professorMapper.toEntity(request);
        Professor saved = professorRepository.save(entity);
        return professorMapper.toResponse(saved);
    }

    @Transactional
    public ProfessorResponse update(Long id, ProfessorRequest request) {
        Professor entity = professorRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Professor not found: " + id));
        professorMapper.updateEntity(entity, request);
        return professorMapper.toResponse(entity);
    }

    @Transactional
    public void delete(Long id) {
        if (!professorRepository.existsById(id)) {
            throw new ResourceNotFoundException("Professor not found: " + id);
        }
        professorRepository.deleteById(id);
    }
}
