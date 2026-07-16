package com.example.linguas.dto;

import java.time.LocalDate;

public record MatriculaResponse(
    Long id,
    LocalDate dataInscricao,
    String status,
    Long alunoId,
    Long cursoId
) {}
