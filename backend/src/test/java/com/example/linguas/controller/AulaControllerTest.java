package com.example.linguas.controller;

import com.example.linguas.dto.AulaRequest;
import com.example.linguas.dto.AulaResponse;
import com.example.linguas.exception.ResourceNotFoundException;
import com.example.linguas.service.AulaService;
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

@WebMvcTest(AulaController.class)
class AulaControllerTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;

    @MockitoBean private AulaService aulaService;

    @Test
    void create_returns201() throws Exception {
        AulaRequest request = new AulaRequest(java.time.LocalDate.now(), java.time.LocalTime.now(), "sample", 1L, 1L);
        AulaResponse response = new AulaResponse(1L, java.time.LocalDate.now(), java.time.LocalTime.now(), "sample", 1L, 1L);

        when(aulaService.create(any())).thenReturn(response);

        mockMvc.perform(post("/api/aulas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").exists());
    }

    @Test
    void findById_whenMissing_returns404() throws Exception {
        when(aulaService.findById(eq(1L)))
            .thenThrow(new ResourceNotFoundException("not found"));

        mockMvc.perform(get("/api/aulas/" + 1L))
            .andExpect(status().isNotFound());
    }
}
