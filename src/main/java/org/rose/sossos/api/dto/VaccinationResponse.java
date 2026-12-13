package org.rose.sossos.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import org.rose.sossos.entity.Vaccination;

import java.time.LocalDate;
import java.util.UUID;

/** Immutable representation of a vaccination returned by the REST API. */
@Schema(description = "Данные вакцинации")
public record VaccinationResponse(
        UUID id,
        UUID petId,
        String vaccineName,
        LocalDate vaccinationDate,
        LocalDate nextVaccinationDate,
        String veterinarian,
        String notes
) {
    /** Pure mapping: converts an entity to an immutable API representation. */
    public static VaccinationResponse from(Vaccination vaccination) {
        return new VaccinationResponse(
                vaccination.getId(),
                vaccination.getPet() == null ? null : vaccination.getPet().getId(),
                vaccination.getVaccineName(),
                vaccination.getVaccinationDate(),
                vaccination.getNextVaccinationDate(),
                vaccination.getVeterinarian(),
                vaccination.getNotes()
        );
    }
}
