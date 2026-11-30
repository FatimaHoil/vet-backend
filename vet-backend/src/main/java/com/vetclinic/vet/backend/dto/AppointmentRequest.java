package com.vetclinic.vet.backend.dto;

import java.time.LocalDateTime;
import java.util.List;

public record AppointmentRequest(
        Long petId,
        LocalDateTime appointmentDate,
        String reason,
        String diagnosis,
        String status,
        List<AppointmentDetailRequest> details
) {
}