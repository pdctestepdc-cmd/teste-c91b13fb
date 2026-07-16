package com.example.linguas.service;

import com.example.linguas.dto.CursoRequest;
import com.example.linguas.dto.CursoResponse;
import com.example.linguas.entity.Curso;
import com.example.linguas.exception.ResourceNotFoundException;
import com.example.linguas.mapper.CursoMapper;
import com.example.linguas.repository.CursoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CursoServiceTest {

    @Mock private CursoRepository cursoRepository;
    @Mock private CursoMapper cursoMapper;

    @InjectMocks private CursoService cursoService;

    @Test
    void create_persistsAndReturnsResponse() {
        CursoRequest request = new CursoRequest("sample", "sample");
        Curso entity = new Curso();
        CursoResponse response = new CursoResponse(1L, "sample", "sample");

        when(cursoMapper.toEntity(request)).thenReturn(entity);
        when(cursoRepository.save(entity)).thenReturn(entity);
        when(cursoMapper.toResponse(entity)).thenReturn(response);

        CursoResponse result = cursoService.create(request);

        assertThat(result).isEqualTo(response);
        verify(cursoRepository).save(entity);
    }

    @Test
    void findById_whenMissing_throwsNotFound() {
        when(cursoRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> cursoService.findById(1L))
            .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void delete_whenMissing_throwsNotFound() {
        when(cursoRepository.existsById(1L)).thenReturn(false);

        assertThatThrownBy(() -> cursoService.delete(1L))
            .isInstanceOf(ResourceNotFoundException.class);

        verify(cursoRepository, never()).deleteById(any());
    }
}
