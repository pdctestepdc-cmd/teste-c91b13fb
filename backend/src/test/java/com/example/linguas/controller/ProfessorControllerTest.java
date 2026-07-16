package com.example.linguas.controller;

import com.example.linguas.dto.ProfessorRequest;
import com.example.linguas.dto.ProfessorResponse;
import com.example.linguas.exception.ResourceNotFoundException;
import com.example.linguas.service.ProfessorService;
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

@WebMvcTest(ProfessorController.class)
class ProfessorControllerTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;

    @MockitoBean private ProfessorService professorService;

    @Test
    void create_returns201() throws Exception {
        ProfessorRequest request = new ProfessorRequest("sample", "user@example.com", "sample");
        ProfessorResponse response = new ProfessorResponse(1L, "sample", "user@example.com", "sample");

        when(professorService.create(any())).thenReturn(response);

        mockMvc.perform(post("/api/professors")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").exists());
    }

    @Test
    void findById_whenMissing_returns404() throws Exception {
        when(professorService.findById(eq(1L)))
            .thenThrow(new ResourceNotFoundException("not found"));

        mockMvc.perform(get("/api/professors/" + 1L))
            .andExpect(status().isNotFound());
    }
}
