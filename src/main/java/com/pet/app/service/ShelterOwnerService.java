package com.pet.app.service;

import com.pet.app.model.ShelterOwner;
import com.pet.app.repository.ShelterOwnerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ShelterOwnerService {
    @Autowired
    private ShelterOwnerRepository shelterOwnerRepository;

    public List<ShelterOwner> getAllShelterOwners() {
        return shelterOwnerRepository.findAll();
    }

    public Optional<ShelterOwner> getById(Long id) {
        return shelterOwnerRepository.findById(id);
    }

    public ShelterOwner create(ShelterOwner shelterOwner) {
//        shelterOwner.setDateIngresion(LocalDate.now());
        return shelterOwnerRepository.save(shelterOwner);
    }

    public ShelterOwner update(Long id, ShelterOwner shelterOwnerDetails) {
        Optional<ShelterOwner> shelter = shelterOwnerRepository.findById(id);
        if (shelter.isPresent()) {
            ShelterOwner existingShelterOwner = shelter.get();
            return shelterOwnerRepository.save(existingShelterOwner);
        }
        return null;
    }

    public void delete(Long id) {
        shelterOwnerRepository.deleteById(id);
    }
}
