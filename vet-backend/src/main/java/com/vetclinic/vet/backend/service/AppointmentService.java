package com.vetclinic.vet.backend.service;

import com.vetclinic.vet.backend.dto.AppointmentDetailRequest;
import com.vetclinic.vet.backend.dto.AppointmentRequest;
import com.vetclinic.vet.backend.model.Appointment;
import com.vetclinic.vet.backend.model.AppointmentDetail;
import com.vetclinic.vet.backend.model.Pet;
import com.vetclinic.vet.backend.model.ServiceCatalog;
import com.vetclinic.vet.backend.repository.AppointmentRepository;
import com.vetclinic.vet.backend.repository.PetRepository;
import com.vetclinic.vet.backend.repository.ServiceCatalogRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PetRepository petRepository;
    private final ServiceCatalogRepository serviceCatalogRepository;

    public AppointmentService(AppointmentRepository appointmentRepository,
                              PetRepository petRepository,
                              ServiceCatalogRepository serviceCatalogRepository) {
        this.appointmentRepository = appointmentRepository;
        this.petRepository = petRepository;
        this.serviceCatalogRepository = serviceCatalogRepository;
    }

    public List<Appointment> findAll() {
        return appointmentRepository.findAll();
    }

    public Appointment findById(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Appointment not found with id: " + id));
    }

    @Transactional
    public Appointment create(AppointmentRequest request) {
        Pet pet = petRepository.findById(request.petId())
                .orElseThrow(() -> new IllegalArgumentException("Pet not found with id: " + request.petId()));

        Appointment appointment = new Appointment();
        appointment.setPet(pet);
        appointment.setAppointmentDate(request.appointmentDate());
        appointment.setReason(request.reason());
        appointment.setDiagnosis(request.diagnosis());
        appointment.setStatus(request.status() != null ? request.status() : "SCHEDULED");
        appointment.setTotalAmount(BigDecimal.ZERO);
        appointment.setDetails(new ArrayList<>());

        BigDecimal total = BigDecimal.ZERO;

        if (request.details() != null) {
            for (AppointmentDetailRequest detailReq : request.details()) {
                ServiceCatalog service = serviceCatalogRepository.findById(detailReq.serviceId())
                        .orElseThrow(() -> new IllegalArgumentException("Service not found with id: " + detailReq.serviceId()));

                int qty = (detailReq.quantity() != null && detailReq.quantity() > 0) ? detailReq.quantity() : 1;
                BigDecimal unitPrice = (detailReq.unitPrice() != null) ? detailReq.unitPrice() : service.getPrice();
                BigDecimal subtotal = unitPrice.multiply(BigDecimal.valueOf(qty));

                AppointmentDetail detail = new AppointmentDetail();
                detail.setAppointment(appointment);
                detail.setService(service);
                detail.setQuantity(qty);
                detail.setUnitPrice(unitPrice);
                detail.setSubtotal(subtotal);
                detail.setNotes(detailReq.notes());

                appointment.getDetails().add(detail);
                total = total.add(subtotal);
            }
        }

        appointment.setTotalAmount(total);
        return appointmentRepository.save(appointment);
    }

    @Transactional
    public void delete(Long id) {
        if (!appointmentRepository.existsById(id)) {
            throw new IllegalArgumentException("Appointment not found with id: " + id);
        }
        appointmentRepository.deleteById(id);
    }
}