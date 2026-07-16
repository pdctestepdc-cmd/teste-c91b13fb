package com.example.linguas.dto;

import jakarta.validation.constraints.*;

public record ProfessorRequest(
    @NotBlank @Size(max = 100)
    String nome,
    @NotBlank @Email @Size(max = 100)
    String email,
    @NotBlank @Size(max = 50)
    String especialidade
) {}
