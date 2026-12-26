package it.unical.corelab.lab.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TicketSparePartResponse (

        Long id,
        Long componentId,
        String componentName,
        Integer quantity,
        BigDecimal unitPrice,
        LocalDateTime addedAt

) {}
