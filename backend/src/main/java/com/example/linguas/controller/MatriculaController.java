package com.example.linguas.controller;

import com.example.linguas.dto.MatriculaRequest;
import com.example.linguas.dto.MatriculaResponse;
import com.example.linguas.service.MatriculaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@Tag(name = "Matricula", description = "CRUD operations for Matricula")
@RestController
@RequestMapping("/api/matriculas")
public class MatriculaController {

    private final MatriculaService matriculaService;

    public MatriculaController(MatriculaService matriculaService) {
        this.matriculaService = matriculaService;
    }

    @Operation(summary = "List all Matricula records")
    @GetMapping
    public List<MatriculaResponse> findAll() {
        return matriculaService.findAll();
    }

    @Operation(summary = "Get a Matricula by id")
    @GetMapping("/{id}")
    public MatriculaResponse findById(@PathVariable Long id) {
        return matriculaService.findById(id);
    }

    @Operation(summary = "Create a new Matricula")
    @PostMapping
    public ResponseEntity<MatriculaResponse> create(@Valid @RequestBody MatriculaRequest request) {
        MatriculaResponse created = matriculaService.create(request);
        return ResponseEntity
            .created(URI.create("/api/matriculas/" + created.id()))
            .body(created);
    }

    @Operation(summary = "Update an existing Matricula")
    @PutMapping("/{id}")
    public MatriculaResponse update(@PathVariable Long id,
                                        @Valid @RequestBody MatriculaRequest request) {
        return matriculaService.update(id, request);
    }

    @Operation(summary = "Delete a Matricula by id")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        matriculaService.delete(id);
    }
}
