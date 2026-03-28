package com.chaimaa.bibliothequescolaire.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record PretRequest(
        @NotNull(message = "La date de prêt est obligatoire")
        LocalDate datePret,

        @NotNull(message = "La date de retour prévue est obligatoire")
        @FutureOrPresent(message = "La date de retour prévue doit être aujourd'hui ou dans le futur")
        LocalDate dateRetourPrevu,

        @NotNull(message = "L'identifiant de l'ouvrage est obligatoire")
        Long ouvrageId,

        @NotNull(message = "L'identifiant de l'élève est obligatoire")
        Long eleveId
) {
}
