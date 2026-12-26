package it.unical.corelab.lab.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateTicketRequest (

    @NotNull(message = "L'ID del cliente è obbligatorio")
    Long customerId,

    @NotBlank(message = "Il nome del dispositivo è obbligatorio")
    @Size(max = 100)
    String deviceName,

    @NotBlank(message = "La descrizione del problema è obbligatoria")
    @Size(max = 500)
    String issueDescription,

    Boolean inWarranty

) {}
