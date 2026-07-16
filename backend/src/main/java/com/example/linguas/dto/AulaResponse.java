package com.example.linguas.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public record AulaResponse(
    Long id,
    LocalDate data,
    LocalTime horario,
    String topico,
    Long cursoId,
    Long professorId
) {}
