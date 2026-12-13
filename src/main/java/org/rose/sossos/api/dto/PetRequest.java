package org.rose.sossos.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * Request body for creating or replacing a pet.
 * This record is immutable and is used only at the API boundary.
 */
@Schema(description = "Данные питомца для создания или обновления")
public record PetRequest(
        @NotBlank
        @Size(max = 100)
        @Schema(description = "Кличка питомца", example = "Бакс", requiredMode = Schema.RequiredMode.REQUIRED)
        String name,

        @NotBlank
        @Size(max = 50)
        @Schema(description = "Вид животного", example = "Собака", requiredMode = Schema.RequiredMode.REQUIRED)
        String species,

        @Size(max = 100)
        @Schema(description = "Порода", example = "Корги")
        String breed,

        @Schema(description = "Дата рождения", example = "2021-05-14")
        LocalDate birthDate,

        @Size(max = 20)
        @Schema(description = "Пол питомца", example = "Мужской")
        String gender,

        @NotBlank
        @Size(max = 150)
        @Schema(description = "Имя владельца", example = "Иван Иванов", requiredMode = Schema.RequiredMode.REQUIRED)
        String ownerName
) {
}
