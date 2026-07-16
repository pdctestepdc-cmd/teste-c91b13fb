package com.example.linguas.controller;

import com.example.linguas.dto.MatriculaRequest;
import com.example.linguas.dto.MatriculaResponse;
import com.example.linguas.exception.ResourceNotFoundException;
import com.example.linguas.service.MatriculaService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(MatriculaController.class)
class MatriculaControllerTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;

    @MockitoBean private MatriculaService matriculaService;

    @Test
    void create_returns201() throws Exception {
        MatriculaRequest request = new MatriculaRequest(java.time.LocalDate.now(), "sample", 1L, 1L);
        MatriculaResponse response = new MatriculaResponse(1L, java.time.LocalDate.now(), "sample", 1L, 1L);

        when(matriculaService.create(any())).thenReturn(response);

        mockMvc.perform(post("/api/matriculas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").exists());
    }

    @Test
    void findById_whenMissing_returns404() throws Exception {
        when(matriculaService.findById(eq(1L)))
            .thenThrow(new ResourceNotFoundException("not found"));

        mockMvc.perform(get("/api/matriculas/" + 1L))
            .andExpect(status().isNotFound());
    }
}
