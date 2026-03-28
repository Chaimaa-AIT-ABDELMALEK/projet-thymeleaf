package com.chaimaa.bibliothequescolaire.web.form;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class PretForm {
    @NotNull(message = "La date de prêt est obligatoire")
    private LocalDate datePret;

    @NotNull(message = "La date de retour prévue est obligatoire")
    @FutureOrPresent(message = "La date de retour prévue doit être aujourd'hui ou dans le futur")
    private LocalDate dateRetourPrevu;

    @NotNull(message = "L'identifiant de l'ouvrage est obligatoire")
    private Long ouvrageId;

    @NotNull(message = "L'identifiant de l'élève est obligatoire")
    private Long eleveId;

    public LocalDate getDatePret() { return datePret; }
    public void setDatePret(LocalDate datePret) { this.datePret = datePret; }
    public LocalDate getDateRetourPrevu() { return dateRetourPrevu; }
    public void setDateRetourPrevu(LocalDate dateRetourPrevu) { this.dateRetourPrevu = dateRetourPrevu; }
    public Long getOuvrageId() { return ouvrageId; }
    public void setOuvrageId(Long ouvrageId) { this.ouvrageId = ouvrageId; }
    public Long getEleveId() { return eleveId; }
    public void setEleveId(Long eleveId) { this.eleveId = eleveId; }
}
