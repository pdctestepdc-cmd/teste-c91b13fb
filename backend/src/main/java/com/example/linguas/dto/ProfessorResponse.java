package com.example.linguas.dto;

public record ProfessorResponse(
    Long id,
    String nome,
    String email,
    String especialidade
) {}
