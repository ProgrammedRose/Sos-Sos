package org.rose.sossos.api.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.rose.sossos.api.dto.VaccinationRequest;
import org.rose.sossos.api.dto.VaccinationResponse;
import org.rose.sossos.api.service.VaccinationService;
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
@RequestMapping("/api/vaccinations")
@Tag(name = "Вакцинации", description = "CRUD-операции с вакцинациями")
public class VaccinationController {

    private final VaccinationService vaccinationService;

    public VaccinationController(VaccinationService vaccinationService) {
        this.vaccinationService = vaccinationService;
    }

    @GetMapping
    @Operation(summary = "Получить список вакцинаций")
    public List<VaccinationResponse> findAll() {
        return vaccinationService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить вакцинацию по UUID")
    public VaccinationResponse findById(
            @Parameter(description = "UUID вакцинации") @PathVariable UUID id
    ) {
        return vaccinationService.findById(id);
    }

    @PostMapping
    @Operation(summary = "Создать вакцинацию")
    public ResponseEntity<VaccinationResponse> create(@Valid @RequestBody VaccinationRequest request) {
        VaccinationResponse created = vaccinationService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Полностью обновить данные вакцинации")
    public VaccinationResponse update(
            @Parameter(description = "UUID вакцинации") @PathVariable UUID id,
            @Valid @RequestBody VaccinationRequest request
    ) {
        return vaccinationService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить вакцинацию")
    public ResponseEntity<Void> delete(
            @Parameter(description = "UUID вакцинации") @PathVariable UUID id
    ) {
        vaccinationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
