package com.example.linguas.service;

import com.example.linguas.dto.AlunoRequest;
import com.example.linguas.dto.AlunoResponse;
import com.example.linguas.entity.Aluno;
import com.example.linguas.exception.ResourceNotFoundException;
import com.example.linguas.mapper.AlunoMapper;
import com.example.linguas.repository.AlunoRepository;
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
class AlunoServiceTest {

    @Mock private AlunoRepository alunoRepository;
    @Mock private AlunoMapper alunoMapper;

    @InjectMocks private AlunoService alunoService;

    @Test
    void create_persistsAndReturnsResponse() {
        AlunoRequest request = new AlunoRequest("sample", "user@example.com", "sample");
        Aluno entity = new Aluno();
        AlunoResponse response = new AlunoResponse(1L, "sample", "user@example.com", "sample");

        when(alunoMapper.toEntity(request)).thenReturn(entity);
        when(alunoRepository.save(entity)).thenReturn(entity);
        when(alunoMapper.toResponse(entity)).thenReturn(response);

        AlunoResponse result = alunoService.create(request);

        assertThat(result).isEqualTo(response);
        verify(alunoRepository).save(entity);
    }

    @Test
    void findById_whenMissing_throwsNotFound() {
        when(alunoRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> alunoService.findById(1L))
            .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void delete_whenMissing_throwsNotFound() {
        when(alunoRepository.existsById(1L)).thenReturn(false);

        assertThatThrownBy(() -> alunoService.delete(1L))
            .isInstanceOf(ResourceNotFoundException.class);

        verify(alunoRepository, never()).deleteById(any());
    }
}
