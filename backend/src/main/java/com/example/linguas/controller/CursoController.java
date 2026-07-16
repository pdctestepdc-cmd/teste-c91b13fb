package com.example.linguas.controller;

import com.example.linguas.dto.CursoRequest;
import com.example.linguas.dto.CursoResponse;
import com.example.linguas.service.CursoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@Tag(name = "Curso", description = "CRUD operations for Curso")
@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @Operation(summary = "List all Curso records")
    @GetMapping
    public List<CursoResponse> findAll() {
        return cursoService.findAll();
    }

    @Operation(summary = "Get a Curso by id")
    @GetMapping("/{id}")
    public CursoResponse findById(@PathVariable Long id) {
        return cursoService.findById(id);
    }

    @Operation(summary = "Create a new Curso")
    @PostMapping
    public ResponseEntity<CursoResponse> create(@Valid @RequestBody CursoRequest request) {
        CursoResponse created = cursoService.create(request);
        return ResponseEntity
            .created(URI.create("/api/cursos/" + created.id()))
            .body(created);
    }

    @Operation(summary = "Update an existing Curso")
    @PutMapping("/{id}")
    public CursoResponse update(@PathVariable Long id,
                                        @Valid @RequestBody CursoRequest request) {
        return cursoService.update(id, request);
    }

    @Operation(summary = "Delete a Curso by id")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        cursoService.delete(id);
    }
}
