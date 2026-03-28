package com.chaimaa.bibliothequescolaire.controller;

import com.chaimaa.bibliothequescolaire.entity.Eleve;
import com.chaimaa.bibliothequescolaire.service.EleveService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/eleves")
public class EleveController {

    private final EleveService eleveService;

    public EleveController(EleveService eleveService) {
        this.eleveService = eleveService;
    }

    @GetMapping
    public List<Eleve> getAll() {
        return eleveService.getAll();
    }

    @GetMapping("/{id}")
    public Eleve getById(@PathVariable Long id) {
        return eleveService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Eleve create(@Valid @RequestBody Eleve eleve) {
        return eleveService.create(eleve);
    }

    @PutMapping("/{id}")
    public Eleve update(@PathVariable Long id, @Valid @RequestBody Eleve eleve) {
        return eleveService.update(id, eleve);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        eleveService.delete(id);
    }
}
