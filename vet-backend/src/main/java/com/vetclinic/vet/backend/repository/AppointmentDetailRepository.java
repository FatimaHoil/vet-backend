package com.vetclinic.vet.backend.repository;

import com.vetclinic.vet.backend.model.AppointmentDetail;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentDetailRepository extends JpaRepository<AppointmentDetail, Long> {
}