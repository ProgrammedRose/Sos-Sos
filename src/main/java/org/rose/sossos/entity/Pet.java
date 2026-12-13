package org.rose.sossos.entity;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.entity.annotation.OnDelete;
import io.jmix.core.metamodel.annotation.Composition;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;
import io.jmix.core.DeletePolicy;
import java.util.List;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

import java.util.UUID;

@JmixEntity
@Table(name = "PET")
@Entity
public class Pet {
    // Первичный ключ: уникальный идентификатор питомца
    @JmixGeneratedValue
    @Id
    @Column(name = "ID", nullable = false)
    private UUID id;

    // Кличка питомца
    @InstanceName
    @NotNull
    @Column(name = "NAME", nullable = false, length = 100)
    private String name;

    // Вид животного
    @NotNull
    @Column(name = "SPECIES", nullable = false, length = 50)
    private String species;

    // Порода
    @Column(name = "BREED", length = 100)
    private String breed;

    // Дата рождения
    @Column(name = "BIRTH_DATE")
    private LocalDate birthDate;

    // Пол питомца
    @Column(name = "GENDER", length = 20)
    private String gender;

    // Имя владельца
    @NotNull
    @Column(name = "OWNER_NAME", nullable = false, length = 150)
    private String ownerName;

    // Список вакцинаций, связанных с питомцем
    @Composition
    @OnDelete(DeletePolicy.CASCADE)
    @OneToMany(mappedBy = "pet")
    private List<Vaccination> vaccinations;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public List<Vaccination> getVaccinations() {
        return vaccinations;
    }

    public void setVaccinations(List<Vaccination> vaccinations) {
        this.vaccinations = vaccinations;
    }

}
