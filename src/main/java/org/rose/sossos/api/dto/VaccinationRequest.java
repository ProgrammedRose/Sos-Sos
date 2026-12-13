package org.rose.sossos.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.UUID;

/**
 * Request body for creating or replacing a vaccination.
 * The pet is referenced by its UUID, not by a nested Pet entity.
 */
@Schema(description = "Данные вакцинации для создания или обновления")
public record VaccinationRequest(
        @NotNull
        @Schema(description = "UUID питомца, которому сделана прививка", example = "0c7f1a68-2a7f-4fb6-9aa4-91d4351b3f42", requiredMode = Schema.RequiredMode.REQUIRED)
        UUID petId,

        @NotBlank
        @Size(max = 150)
        @Schema(description = "Название вакцины", example = "Nobivac DHPPi", requiredMode = Schema.RequiredMode.REQUIRED)
        String vaccineName,

        @NotNull
        @Schema(description = "Дата проведения вакцинации", example = "2025-03-10", requiredMode = Schema.RequiredMode.REQUIRED)
        LocalDate vaccinationDate,

        @Schema(description = "Дата следующей вакцинации", example = "2026-03-10")
        LocalDate nextVaccinationDate,

        @Size(max = 150)
        @Schema(description = "Имя ветеринарного врача", example = "Анна Петрова")
        String veterinarian,

        @Schema(description = "Дополнительные примечания", example = "Перенесена без осложнений")
        String notes
) {
}
