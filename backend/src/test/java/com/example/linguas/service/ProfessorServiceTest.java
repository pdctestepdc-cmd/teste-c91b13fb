package com.example.linguas.service;

import com.example.linguas.dto.ProfessorRequest;
import com.example.linguas.dto.ProfessorResponse;
import com.example.linguas.entity.Professor;
import com.example.linguas.exception.ResourceNotFoundException;
import com.example.linguas.mapper.ProfessorMapper;
import com.example.linguas.repository.ProfessorRepository;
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
class ProfessorServiceTest {

    @Mock private ProfessorRepository professorRepository;
    @Mock private ProfessorMapper professorMapper;

    @InjectMocks private ProfessorService professorService;

    @Test
    void create_persistsAndReturnsResponse() {
        ProfessorRequest request = new ProfessorRequest("sample", "user@example.com", "sample");
        Professor entity = new Professor();
        ProfessorResponse response = new ProfessorResponse(1L, "sample", "user@example.com", "sample");

        when(professorMapper.toEntity(request)).thenReturn(entity);
        when(professorRepository.save(entity)).thenReturn(entity);
        when(professorMapper.toResponse(entity)).thenReturn(response);

        ProfessorResponse result = professorService.create(request);

        assertThat(result).isEqualTo(response);
        verify(professorRepository).save(entity);
    }

    @Test
    void findById_whenMissing_throwsNotFound() {
        when(professorRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> professorService.findById(1L))
            .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void delete_whenMissing_throwsNotFound() {
        when(professorRepository.existsById(1L)).thenReturn(false);

        assertThatThrownBy(() -> professorService.delete(1L))
            .isInstanceOf(ResourceNotFoundException.class);

        verify(professorRepository, never()).deleteById(any());
    }
}
