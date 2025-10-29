package com.pet.app.repository;

import com.pet.app.model.ShelterOwner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShelterOwnerRepository extends JpaRepository<ShelterOwner, Long> {
}
