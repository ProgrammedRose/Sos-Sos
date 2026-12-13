package org.rose.sossos.entity;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.entity.annotation.OnDeleteInverse;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;

import java.time.LocalDate;
import jakarta.validation.constraints.NotNull;
import io.jmix.core.DeletePolicy;
import java.util.List;

import java.util.UUID;

@JmixEntity
@Table(name = "VACCINATION")
@Entity
public class Vaccination {
    // Первичный ключ: уникальный идентификатор вакцинации
    @JmixGeneratedValue
    @Id
    @Column(name = "ID", nullable = false)
    private UUID id;

    // Ссылка на питомца, которому сделана прививка
    @NotNull
    @OnDeleteInverse(DeletePolicy.CASCADE)
    @JoinColumn(name = "PET_ID", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Pet pet;

    // Название вакцины
    @InstanceName
    @NotNull
    @Column(name = "VACCINE_NAME", nullable = false, length = 150)
    private String vaccineName;

    // Дата проведения вакцинации
    @NotNull
    @Column(name = "VACCINATION_DATE", nullable = false)
    private LocalDate vaccinationDate;

    // Дата следующей вакцинации
    @Column(name = "NEXT_VACCINATION_DATE")
    private LocalDate nextVaccinationDate;

    // Имя ветеринарного врача
    @Column(name = "VETERINARIAN", length = 150)
    private String veterinarian;

    // Дополнительные примечания
    @Column(name = "NOTES", columnDefinition = "TEXT")
    private String notes;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Pet getPet() {
        return pet;
    }

    public void setPet(Pet pet) {
        this.pet = pet;
    }

    public String getVaccineName() {
        return vaccineName;
    }

    public void setVaccineName(String vaccineName) {
        this.vaccineName = vaccineName;
    }

    public LocalDate getVaccinationDate() {
        return vaccinationDate;
    }

    public void setVaccinationDate(LocalDate vaccinationDate) {
        this.vaccinationDate = vaccinationDate;
    }

    public LocalDate getNextVaccinationDate() {
        return nextVaccinationDate;
    }

    public void setNextVaccinationDate(LocalDate nextVaccinationDate) {
        this.nextVaccinationDate = nextVaccinationDate;
    }

    public String getVeterinarian() {
        return veterinarian;
    }

    public void setVeterinarian(String veterinarian) {
        this.veterinarian = veterinarian;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

}
