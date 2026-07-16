package com.example.linguas.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record MatriculaRequest(
    @NotNull
    LocalDate dataInscricao,
    @NotBlank @Size(max = 20)
    String status,
    @NotNull
    Long alunoId,
    @NotNull
    Long cursoId
) {}
