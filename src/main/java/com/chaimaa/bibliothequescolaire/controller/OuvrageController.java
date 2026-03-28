package com.chaimaa.bibliothequescolaire.controller;

import com.chaimaa.bibliothequescolaire.entity.Ouvrage;
import com.chaimaa.bibliothequescolaire.service.OuvrageService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ouvrages")
public class OuvrageController {

    private final OuvrageService ouvrageService;

    public OuvrageController(OuvrageService ouvrageService) {
        this.ouvrageService = ouvrageService;
    }

    @GetMapping
    public List<Ouvrage> getAll(@RequestParam(required = false) String niveau,
                                @RequestParam(required = false) Boolean disponible) {
        return ouvrageService.getAll(niveau, disponible);
    }

    @GetMapping("/{id}")
    public Ouvrage getById(@PathVariable Long id) {
        return ouvrageService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Ouvrage create(@Valid @RequestBody Ouvrage ouvrage) {
        return ouvrageService.create(ouvrage);
    }

    @PutMapping("/{id}")
    public Ouvrage update(@PathVariable Long id, @Valid @RequestBody Ouvrage ouvrage) {
        return ouvrageService.update(id, ouvrage);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        ouvrageService.delete(id);
    }
}
