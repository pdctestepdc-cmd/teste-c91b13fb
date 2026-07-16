package com.example.linguas.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalTime;

public record AulaRequest(
    @NotNull
    LocalDate data,
    @NotNull
    LocalTime horario,
    @NotBlank @Size(max = 100)
    String topico,
    @NotNull
    Long cursoId,
    @NotNull
    Long professorId
) {}
