package com.example.linguas.service;

import com.example.linguas.dto.CursoRequest;
import com.example.linguas.dto.CursoResponse;
import com.example.linguas.entity.Curso;
import com.example.linguas.exception.ResourceNotFoundException;
import com.example.linguas.mapper.CursoMapper;
import com.example.linguas.repository.CursoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CursoService {

    private final CursoRepository cursoRepository;
    private final CursoMapper cursoMapper;

    public CursoService(CursoRepository cursoRepository,
                                CursoMapper cursoMapper) {
        this.cursoRepository = cursoRepository;
        this.cursoMapper = cursoMapper;
    }

    @Transactional(readOnly = true)
    public List<CursoResponse> findAll() {
        return cursoRepository.findAll().stream()
            .map(cursoMapper::toResponse)
            .toList();
    }

    @Transactional(readOnly = true)
    public CursoResponse findById(Long id) {
        Curso entity = cursoRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Curso not found: " + id));
        return cursoMapper.toResponse(entity);
    }

    @Transactional
    public CursoResponse create(CursoRequest request) {
        Curso entity = cursoMapper.toEntity(request);
        Curso saved = cursoRepository.save(entity);
        return cursoMapper.toResponse(saved);
    }

    @Transactional
    public CursoResponse update(Long id, CursoRequest request) {
        Curso entity = cursoRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Curso not found: " + id));
        cursoMapper.updateEntity(entity, request);
        return cursoMapper.toResponse(entity);
    }

    @Transactional
    public void delete(Long id) {
        if (!cursoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Curso not found: " + id);
        }
        cursoRepository.deleteById(id);
    }
}
