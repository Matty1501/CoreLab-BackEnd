package it.unical.corelab.lab.dto;

import it.unical.corelab.lab.entity.TicketStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record RepairTicketResponse (

        Long id,
        Long customerId,
        String customerUsername,
        Long technicianId,
        String technicianUsername,
        String deviceName,
        String issueDescription,
        TicketStatus status,
        Boolean inWarranty,
        BigDecimal estimatedCost,
        Long version,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        List<TicketSparePartResponse> spareParts

) {}
