package it.unical.corelab.lab.dto;

import it.unical.corelab.lab.entity.TicketStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateTicketStatusRequest (

        @NotNull(message = "Il nuovo stato è obbligatorio")
        TicketStatus newStatus,

        @NotNull(message = "La versione attesa (expectedVersion) è obbligatoria")
        Long expectedVersion

) {}
