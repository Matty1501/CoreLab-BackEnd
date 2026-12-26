package it.unical.corelab.lab.dto;

import jakarta.validation.constraints.NotNull;

public record AssignTicketRequest (

        @NotNull(message = "L'ID del tecnico è obbligatorio")
        Long technicianId,

        @NotNull(message = "La versione attesa (expectedVersion) è obbligatoria")
        Long expectedVersion

)  {}
