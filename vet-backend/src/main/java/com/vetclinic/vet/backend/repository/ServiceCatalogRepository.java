package com.vetclinic.vet.backend.repository;

import com.vetclinic.vet.backend.model.ServiceCatalog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceCatalogRepository extends JpaRepository<ServiceCatalog, Long> {
}