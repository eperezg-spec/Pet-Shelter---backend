package com.pet.app.controller;

import com.pet.app.model.ShelterOwner;
import com.pet.app.service.ShelterOwnerService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/shelterOwners")
public class ShelterOwnerController {
    @Autowired
    private ShelterOwnerService shelterOwnerService;

    @GetMapping
    public List<ShelterOwner> getAllShelterOwners(){
        return shelterOwnerService.getAllShelterOwners();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ShelterOwner> getShelterOwnerById(@PathVariable Long id) {
        return shelterOwnerService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ShelterOwner createShelterOwner(@RequestBody ShelterOwner shelterOwner) {
        return shelterOwnerService.create(shelterOwner);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ShelterOwner> updateShelterOwner(@PathVariable Long id, @RequestBody ShelterOwner shelterOwnerDetails) {
        ShelterOwner updatedShelterOwner = shelterOwnerService.update(id, shelterOwnerDetails);
        if (updatedShelterOwner != null) {
            return ResponseEntity.ok(updatedShelterOwner);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShelterOwner(@PathVariable Long id) {
        shelterOwnerService.delete(id);
        return ResponseEntity.ok().build();
    }
}
