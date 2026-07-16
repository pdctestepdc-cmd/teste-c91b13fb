package com.example.linguas.controller;

import com.example.linguas.dto.AlunoRequest;
import com.example.linguas.dto.AlunoResponse;
import com.example.linguas.service.AlunoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@Tag(name = "Aluno", description = "CRUD operations for Aluno")
@RestController
@RequestMapping("/api/alunos")
public class AlunoController {

    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @Operation(summary = "List all Aluno records")
    @GetMapping
    public List<AlunoResponse> findAll() {
        return alunoService.findAll();
    }

    @Operation(summary = "Get a Aluno by id")
    @GetMapping("/{id}")
    public AlunoResponse findById(@PathVariable Long id) {
        return alunoService.findById(id);
    }

    @Operation(summary = "Create a new Aluno")
    @PostMapping
    public ResponseEntity<AlunoResponse> create(@Valid @RequestBody AlunoRequest request) {
        AlunoResponse created = alunoService.create(request);
        return ResponseEntity
            .created(URI.create("/api/alunos/" + created.id()))
            .body(created);
    }

    @Operation(summary = "Update an existing Aluno")
    @PutMapping("/{id}")
    public AlunoResponse update(@PathVariable Long id,
                                        @Valid @RequestBody AlunoRequest request) {
        return alunoService.update(id, request);
    }

    @Operation(summary = "Delete a Aluno by id")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        alunoService.delete(id);
    }
}
