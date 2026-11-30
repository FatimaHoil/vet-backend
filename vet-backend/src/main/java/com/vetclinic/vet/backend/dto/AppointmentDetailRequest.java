package com.vetclinic.vet.backend.dto;

import java.math.BigDecimal;

public record AppointmentDetailRequest(
        Long serviceId,
        Integer quantity,
        BigDecimal unitPrice,
        String notes
) {
}