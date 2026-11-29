package com.vetclinic.vet.backend.repository;

import com.vetclinic.vet.backend.model.Owner;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OwnerRepository extends JpaRepository<Owner, Long> {
}