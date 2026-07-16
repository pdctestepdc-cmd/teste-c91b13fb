package com.example.linguas.dto;

import jakarta.validation.constraints.*;

public record CursoRequest(
    @NotBlank @Size(max = 100)
    String nome,
    @NotBlank
    String descricao
) {}
