package com.pet.app.service;

import com.pet.app.model.Shelter;
import com.pet.app.repository.ShelterRepository;
import com.pet.app.repository.ShelterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ShelterService {
    @Autowired
    private ShelterRepository shelterRepository;

    public List<Shelter> getAllShelters() {
        return shelterRepository.findAll();
    }

    public Optional<Shelter> getById(Long id) {
        return shelterRepository.findById(id);
    }

    public Shelter create(Shelter shelter) {
        shelter.setDateFoundation(LocalDate.now());
        return shelterRepository.save(shelter);
    }

    public Shelter update(Long id, Shelter shelterDetails) {
        Optional<Shelter> shelter = shelterRepository.findById(id);
        if (shelter.isPresent()) {
            Shelter existingShelter = shelter.get();
            return shelterRepository.save(existingShelter);
        }
        return null;
    }

    public void delete(Long id) {
        shelterRepository.deleteById(id);
    }
}
