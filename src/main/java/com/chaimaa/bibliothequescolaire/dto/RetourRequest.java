package com.chaimaa.bibliothequescolaire.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record RetourRequest(
        @NotNull(message = "La date de retour est obligatoire")
        LocalDate dateRetour
) {
}
