package org.rose.sossos.api.dao;

import io.jmix.core.UnconstrainedDataManager;
import org.rose.sossos.entity.Vaccination;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * DAO layer for Vaccination.
 * All persistence operations are isolated here and use Jmix DataManager/EclipseLink.
 */
@Repository
public class VaccinationDao {

    private final UnconstrainedDataManager dataManager;

    public VaccinationDao(UnconstrainedDataManager dataManager) {
        this.dataManager = dataManager;
    }

    public Vaccination create() {
        return dataManager.create(Vaccination.class);
    }

    public Optional<Vaccination> findById(UUID id) {
        return dataManager.load(Vaccination.class)
                .id(id)
                .optional();
    }

    public List<Vaccination> findAll() {
        return dataManager.load(Vaccination.class)
                .all()
                .list();
    }

    public Vaccination save(Vaccination vaccination) {
        return dataManager.save(vaccination);
    }

    public void delete(Vaccination vaccination) {
        dataManager.remove(vaccination);
    }
}
