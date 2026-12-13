package org.rose.sossos.api.service;

import org.rose.sossos.api.dao.PetDao;
import org.rose.sossos.api.dto.PetRequest;
import org.rose.sossos.api.dto.PetResponse;
import org.rose.sossos.api.exception.ResourceNotFoundException;
import org.rose.sossos.entity.Pet;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/** Business-logic layer for pet operations. */
@Service
public class PetService {

    private final PetDao petDao;

    public PetService(PetDao petDao) {
        this.petDao = petDao;
    }

    @Transactional(readOnly = true)
    public List<PetResponse> findAll() {
        // Stream.toList() returns an unmodifiable list; DTO mapping is a pure transformation.
        return petDao.findAll()
                .stream()
                .map(PetResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public PetResponse findById(UUID id) {
        return petDao.findById(id)
                .map(PetResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("Питомец с id " + id + " не найден"));
    }

    @Transactional
    public PetResponse create(PetRequest request) {
        Pet pet = petDao.create();
        apply(pet, request);
        return PetResponse.from(petDao.save(pet));
    }

    /** PUT semantics: all writable fields are replaced by the values from the request. */
    @Transactional
    public PetResponse update(UUID id, PetRequest request) {
        Pet pet = petDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Питомец с id " + id + " не найден"));
        apply(pet, request);
        return PetResponse.from(petDao.save(pet));
    }

    @Transactional
    public void delete(UUID id) {
        Pet pet = petDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Питомец с id " + id + " не найден"));
        petDao.delete(pet);
    }

    private static void apply(Pet pet, PetRequest request) {
        pet.setName(request.name());
        pet.setSpecies(request.species());
        pet.setBreed(request.breed());
        pet.setBirthDate(request.birthDate());
        pet.setGender(request.gender());
        pet.setOwnerName(request.ownerName());
    }
}
