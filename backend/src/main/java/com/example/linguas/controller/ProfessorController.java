package com.example.linguas.controller;

import com.example.linguas.dto.ProfessorRequest;
import com.example.linguas.dto.ProfessorResponse;
import com.example.linguas.service.ProfessorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@Tag(name = "Professor", description = "CRUD operations for Professor")
@RestController
@RequestMapping("/api/professors")
public class ProfessorController {

    private final ProfessorService professorService;

    public ProfessorController(ProfessorService professorService) {
        this.professorService = professorService;
    }

    @Operation(summary = "List all Professor records")
    @GetMapping
    public List<ProfessorResponse> findAll() {
        return professorService.findAll();
    }

    @Operation(summary = "Get a Professor by id")
    @GetMapping("/{id}")
    public ProfessorResponse findById(@PathVariable Long id) {
        return professorService.findById(id);
    }

    @Operation(summary = "Create a new Professor")
    @PostMapping
    public ResponseEntity<ProfessorResponse> create(@Valid @RequestBody ProfessorRequest request) {
        ProfessorResponse created = professorService.create(request);
        return ResponseEntity
            .created(URI.create("/api/professors/" + created.id()))
            .body(created);
    }

    @Operation(summary = "Update an existing Professor")
    @PutMapping("/{id}")
    public ProfessorResponse update(@PathVariable Long id,
                                        @Valid @RequestBody ProfessorRequest request) {
        return professorService.update(id, request);
    }

    @Operation(summary = "Delete a Professor by id")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        professorService.delete(id);
    }
}
