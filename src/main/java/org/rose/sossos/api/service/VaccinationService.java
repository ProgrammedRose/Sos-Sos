package org.rose.sossos.api.service;

import org.rose.sossos.api.dao.PetDao;
import org.rose.sossos.api.dao.VaccinationDao;
import org.rose.sossos.api.dto.VaccinationRequest;
import org.rose.sossos.api.dto.VaccinationResponse;
import org.rose.sossos.api.exception.ResourceNotFoundException;
import org.rose.sossos.entity.Pet;
import org.rose.sossos.entity.Vaccination;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/** Business-logic layer for vaccination operations. */
@Service
public class VaccinationService {

    private final VaccinationDao vaccinationDao;
    private final PetDao petDao;

    public VaccinationService(VaccinationDao vaccinationDao, PetDao petDao) {
        this.vaccinationDao = vaccinationDao;
        this.petDao = petDao;
    }

    @Transactional(readOnly = true)
    public List<VaccinationResponse> findAll() {
        return vaccinationDao.findAll()
                .stream()
                .map(VaccinationResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public VaccinationResponse findById(UUID id) {
        return vaccinationDao.findById(id)
                .map(VaccinationResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("Вакцинация с id " + id + " не найдена"));
    }

    @Transactional
    public VaccinationResponse create(VaccinationRequest request) {
        Pet pet = findPet(request.petId());
        Vaccination vaccination = vaccinationDao.create();
        apply(vaccination, request, pet);
        return VaccinationResponse.from(vaccinationDao.save(vaccination));
    }

    /** PUT semantics: all writable fields are replaced by the values from the request. */
    @Transactional
    public VaccinationResponse update(UUID id, VaccinationRequest request) {
        Vaccination vaccination = vaccinationDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Вакцинация с id " + id + " не найдена"));
        Pet pet = findPet(request.petId());
        apply(vaccination, request, pet);
        return VaccinationResponse.from(vaccinationDao.save(vaccination));
    }

    @Transactional
    public void delete(UUID id) {
        Vaccination vaccination = vaccinationDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Вакцинация с id " + id + " не найдена"));
        vaccinationDao.delete(vaccination);
    }

    private Pet findPet(UUID petId) {
        return petDao.findById(petId)
                .orElseThrow(() -> new ResourceNotFoundException("Питомец с id " + petId + " не найден"));
    }

    private static void apply(Vaccination vaccination, VaccinationRequest request, Pet pet) {
        vaccination.setPet(pet);
        vaccination.setVaccineName(request.vaccineName());
        vaccination.setVaccinationDate(request.vaccinationDate());
        vaccination.setNextVaccinationDate(request.nextVaccinationDate());
        vaccination.setVeterinarian(request.veterinarian());
        vaccination.setNotes(request.notes());
    }
}
