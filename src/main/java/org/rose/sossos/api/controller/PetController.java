package org.rose.sossos.api.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.rose.sossos.api.dto.PetRequest;
import org.rose.sossos.api.dto.PetResponse;
import org.rose.sossos.api.service.PetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/pets")
@Tag(name = "Питомцы", description = "CRUD-операции с питомцами")
public class PetController {

    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @GetMapping
    @Operation(summary = "Получить список питомцев")
    public List<PetResponse> findAll() {
        return petService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить питомца по UUID")
    public PetResponse findById(
            @Parameter(description = "UUID питомца") @PathVariable UUID id
    ) {
        return petService.findById(id);
    }

    @PostMapping
    @Operation(summary = "Создать питомца")
    public ResponseEntity<PetResponse> create(@Valid @RequestBody PetRequest request) {
        PetResponse created = petService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Полностью обновить данные питомца")
    public PetResponse update(
            @Parameter(description = "UUID питомца") @PathVariable UUID id,
            @Valid @RequestBody PetRequest request
    ) {
        return petService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить питомца")
    public ResponseEntity<Void> delete(
            @Parameter(description = "UUID питомца") @PathVariable UUID id
    ) {
        petService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
