package com.pet.app.service;

import com.pet.app.model.Pet;
import com.pet.app.repository.PetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class PetService {
    @Autowired
    private PetRepository petRepository;

    public List<Pet> getAllPets() {
        return petRepository.findAll();
    }

    public Optional<Pet> getById(Long id) {
        return petRepository.findById(id);
    }

    public Pet create(Pet pet) {
        pet.setDateIngresion(LocalDate.now());
        return petRepository.save(pet);
    }

    public Pet update(Long id, Pet petDetails) {
        Optional<Pet> pet = petRepository.findById(id);
        if (pet.isPresent()) {
            Pet existingPet = pet.get();
            return petRepository.save(existingPet);
        }
        return null;
    }

    public void delete(Long id) {
        petRepository.deleteById(id);
    }
}
