package com.chaimaa.bibliothequescolaire.controller;

import com.chaimaa.bibliothequescolaire.dto.PretRequest;
import com.chaimaa.bibliothequescolaire.dto.RetourRequest;
import com.chaimaa.bibliothequescolaire.dto.RetardParMoisDto;
import com.chaimaa.bibliothequescolaire.dto.StatNiveauDto;
import com.chaimaa.bibliothequescolaire.entity.Pret;
import com.chaimaa.bibliothequescolaire.service.PretService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prets")
public class PretController {

    private final PretService pretService;

    public PretController(PretService pretService) {
        this.pretService = pretService;
    }

    @GetMapping
    public List<Pret> getAll() {
        return pretService.getAll();
    }

    @GetMapping("/{id}")
    public Pret getById(@PathVariable Long id) {
        return pretService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Pret create(@Valid @RequestBody PretRequest request) {
        return pretService.create(request);
    }

    @PutMapping("/{id}/retour")
    public Pret enregistrerRetour(@PathVariable Long id, @Valid @RequestBody RetourRequest request) {
        return pretService.enregistrerRetour(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        pretService.delete(id);
    }

    @GetMapping("/retards")
    public List<Pret> retardsParClasse(@RequestParam String classe) {
        return pretService.getRetardsParClasse(classe);
    }

    @GetMapping("/stats/niveau")
    public List<StatNiveauDto> statsParNiveau() {
        return pretService.getStatsPretsParNiveau();
    }

    @GetMapping("/stats/retards-mois")
    public List<RetardParMoisDto> statsRetardsParMois() {
        return pretService.getStatsRetardsParMois();
    }
}
