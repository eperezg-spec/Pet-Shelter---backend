package com.pet.app.controller;

import com.pet.app.model.Shelter;
import com.pet.app.service.ShelterService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/shelters")
public class ShelterController {
    @Autowired
    private ShelterService shelterService;

    @GetMapping
    public List<Shelter> getAllShelters(){
        return shelterService.getAllShelters();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Shelter> getShelterById(@PathVariable Long id) {
        return shelterService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Shelter createShelter(@RequestBody Shelter shelter) {
        return shelterService.create(shelter);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Shelter> updateShelter(@PathVariable Long id, @RequestBody Shelter shelterDetails) {
        Shelter updatedShelter = shelterService.update(id, shelterDetails);
        if (updatedShelter != null) {
            return ResponseEntity.ok(updatedShelter);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShelter(@PathVariable Long id) {
        shelterService.delete(id);
        return ResponseEntity.ok().build();
    }
}
