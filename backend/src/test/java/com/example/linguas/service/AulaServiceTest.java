package com.example.linguas.service;

import com.example.linguas.dto.AulaRequest;
import com.example.linguas.dto.AulaResponse;
import com.example.linguas.entity.Aula;
import com.example.linguas.exception.ResourceNotFoundException;
import com.example.linguas.mapper.AulaMapper;
import com.example.linguas.repository.AulaRepository;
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
class AulaServiceTest {

    @Mock private AulaRepository aulaRepository;
    @Mock private AulaMapper aulaMapper;

    @InjectMocks private AulaService aulaService;

    @Test
    void create_persistsAndReturnsResponse() {
        AulaRequest request = new AulaRequest(java.time.LocalDate.now(), java.time.LocalTime.now(), "sample", 1L, 1L);
        Aula entity = new Aula();
        AulaResponse response = new AulaResponse(1L, java.time.LocalDate.now(), java.time.LocalTime.now(), "sample", 1L, 1L);

        when(aulaMapper.toEntity(request)).thenReturn(entity);
        when(aulaRepository.save(entity)).thenReturn(entity);
        when(aulaMapper.toResponse(entity)).thenReturn(response);

        AulaResponse result = aulaService.create(request);

        assertThat(result).isEqualTo(response);
        verify(aulaRepository).save(entity);
    }

    @Test
    void findById_whenMissing_throwsNotFound() {
        when(aulaRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> aulaService.findById(1L))
            .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void delete_whenMissing_throwsNotFound() {
        when(aulaRepository.existsById(1L)).thenReturn(false);

        assertThatThrownBy(() -> aulaService.delete(1L))
            .isInstanceOf(ResourceNotFoundException.class);

        verify(aulaRepository, never()).deleteById(any());
    }
}
