package com.example.linguas.controller;

import com.example.linguas.dto.AulaRequest;
import com.example.linguas.dto.AulaResponse;
import com.example.linguas.service.AulaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@Tag(name = "Aula", description = "CRUD operations for Aula")
@RestController
@RequestMapping("/api/aulas")
public class AulaController {

    private final AulaService aulaService;

    public AulaController(AulaService aulaService) {
        this.aulaService = aulaService;
    }

    @Operation(summary = "List all Aula records")
    @GetMapping
    public List<AulaResponse> findAll() {
        return aulaService.findAll();
    }

    @Operation(summary = "Get a Aula by id")
    @GetMapping("/{id}")
    public AulaResponse findById(@PathVariable Long id) {
        return aulaService.findById(id);
    }

    @Operation(summary = "Create a new Aula")
    @PostMapping
    public ResponseEntity<AulaResponse> create(@Valid @RequestBody AulaRequest request) {
        AulaResponse created = aulaService.create(request);
        return ResponseEntity
            .created(URI.create("/api/aulas/" + created.id()))
            .body(created);
    }

    @Operation(summary = "Update an existing Aula")
    @PutMapping("/{id}")
    public AulaResponse update(@PathVariable Long id,
                                        @Valid @RequestBody AulaRequest request) {
        return aulaService.update(id, request);
    }

    @Operation(summary = "Delete a Aula by id")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        aulaService.delete(id);
    }
}
