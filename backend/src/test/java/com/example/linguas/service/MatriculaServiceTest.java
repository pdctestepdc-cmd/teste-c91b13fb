package com.example.linguas.service;

import com.example.linguas.dto.MatriculaRequest;
import com.example.linguas.dto.MatriculaResponse;
import com.example.linguas.entity.Matricula;
import com.example.linguas.exception.ResourceNotFoundException;
import com.example.linguas.mapper.MatriculaMapper;
import com.example.linguas.repository.MatriculaRepository;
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
class MatriculaServiceTest {

    @Mock private MatriculaRepository matriculaRepository;
    @Mock private MatriculaMapper matriculaMapper;

    @InjectMocks private MatriculaService matriculaService;

    @Test
    void create_persistsAndReturnsResponse() {
        MatriculaRequest request = new MatriculaRequest(java.time.LocalDate.now(), "sample", 1L, 1L);
        Matricula entity = new Matricula();
        MatriculaResponse response = new MatriculaResponse(1L, java.time.LocalDate.now(), "sample", 1L, 1L);

        when(matriculaMapper.toEntity(request)).thenReturn(entity);
        when(matriculaRepository.save(entity)).thenReturn(entity);
        when(matriculaMapper.toResponse(entity)).thenReturn(response);

        MatriculaResponse result = matriculaService.create(request);

        assertThat(result).isEqualTo(response);
        verify(matriculaRepository).save(entity);
    }

    @Test
    void findById_whenMissing_throwsNotFound() {
        when(matriculaRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> matriculaService.findById(1L))
            .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void delete_whenMissing_throwsNotFound() {
        when(matriculaRepository.existsById(1L)).thenReturn(false);

        assertThatThrownBy(() -> matriculaService.delete(1L))
            .isInstanceOf(ResourceNotFoundException.class);

        verify(matriculaRepository, never()).deleteById(any());
    }
}
