package com.chaimaa.bibliothequescolaire.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pret {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate datePret;

    @Column(nullable = false)
    private LocalDate dateRetourPrevu;

    private LocalDate dateRetour;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ouvrage_id", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Ouvrage ouvrage;

    @ManyToOne(optional = false)
    @JoinColumn(name = "eleve_id", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Eleve eleve;
}
