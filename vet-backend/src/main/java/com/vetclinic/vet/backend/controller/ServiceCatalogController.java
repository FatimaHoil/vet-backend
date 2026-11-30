package com.vetclinic.vet.backend.controller;

import com.vetclinic.vet.backend.model.ServiceCatalog;
import com.vetclinic.vet.backend.repository.ServiceCatalogRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
public class ServiceCatalogController {

    private final ServiceCatalogRepository serviceCatalogRepository;

    public ServiceCatalogController(ServiceCatalogRepository serviceCatalogRepository) {
        this.serviceCatalogRepository = serviceCatalogRepository;
    }

    @GetMapping
    public List<ServiceCatalog> findAll() {
        return serviceCatalogRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<ServiceCatalog> create(@RequestBody ServiceCatalog service) {
        return ResponseEntity.status(HttpStatus.CREATED).body(serviceCatalogRepository.save(service));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!serviceCatalogRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        serviceCatalogRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}