package org.rose.sossos.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import org.rose.sossos.entity.Pet;

import java.time.LocalDate;
import java.util.UUID;

/** Immutable representation of a pet returned by the REST API. */
@Schema(description = "Данные питомца")
public record PetResponse(
        UUID id,
        String name,
        String species,
        String breed,
        LocalDate birthDate,
        String gender,
        String ownerName
) {
    /** Pure mapping: converts an entity to an immutable API representation. */
    public static PetResponse from(Pet pet) {
        return new PetResponse(
                pet.getId(),
                pet.getName(),
                pet.getSpecies(),
                pet.getBreed(),
                pet.getBirthDate(),
                pet.getGender(),
                pet.getOwnerName()
        );
    }
}
