package com.example.linguas.controller;

import com.example.linguas.dto.AlunoRequest;
import com.example.linguas.dto.AlunoResponse;
import com.example.linguas.exception.ResourceNotFoundException;
import com.example.linguas.service.AlunoService;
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

@WebMvcTest(AlunoController.class)
class AlunoControllerTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;

    @MockitoBean private AlunoService alunoService;

    @Test
    void create_returns201() throws Exception {
        AlunoRequest request = new AlunoRequest("sample", "user@example.com", "sample");
        AlunoResponse response = new AlunoResponse(1L, "sample", "user@example.com", "sample");

        when(alunoService.create(any())).thenReturn(response);

        mockMvc.perform(post("/api/alunos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").exists());
    }

    @Test
    void findById_whenMissing_returns404() throws Exception {
        when(alunoService.findById(eq(1L)))
            .thenThrow(new ResourceNotFoundException("not found"));

        mockMvc.perform(get("/api/alunos/" + 1L))
            .andExpect(status().isNotFound());
    }
}
