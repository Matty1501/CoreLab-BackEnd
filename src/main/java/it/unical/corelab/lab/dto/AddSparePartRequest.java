package it.unical.corelab.lab.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AddSparePartRequest (

        @NotNull(message = "L'ID del componente è obbligatorio")
        Long componentId,

        @NotNull(message = "La quantità è obbligatoria")
        @Positive(message = "La quantità deve essere maggiore di zero")
        Integer quantity,

        @NotNull(message = "La versione attesa (expectedVersion) è obbligatoria")
        Long expectedVersion

) {}
