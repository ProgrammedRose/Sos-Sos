package org.rose.sossos.api.dao;

import io.jmix.core.UnconstrainedDataManager;
import org.rose.sossos.entity.Pet;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * DAO layer for Pet.
 * All persistence operations are isolated here and use Jmix DataManager/EclipseLink.
 */
@Repository
public class PetDao {

    private final UnconstrainedDataManager dataManager;

    public PetDao(UnconstrainedDataManager dataManager) {
        this.dataManager = dataManager;
    }

    public Pet create() {
        return dataManager.create(Pet.class);
    }

    public Optional<Pet> findById(UUID id) {
        return dataManager.load(Pet.class)
                .id(id)
                .optional();
    }

    public List<Pet> findAll() {
        return dataManager.load(Pet.class)
                .all()
                .list();
    }

    public Pet save(Pet pet) {
        return dataManager.save(pet);
    }

    public void delete(Pet pet) {
        dataManager.remove(pet);
    }
}
