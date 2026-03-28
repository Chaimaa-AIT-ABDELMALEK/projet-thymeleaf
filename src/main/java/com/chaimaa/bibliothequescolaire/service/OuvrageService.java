package com.chaimaa.bibliothequescolaire.service;

import com.chaimaa.bibliothequescolaire.entity.Ouvrage;
import com.chaimaa.bibliothequescolaire.repository.OuvrageRepository;
import com.chaimaa.bibliothequescolaire.repository.PretRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OuvrageService {

    private final OuvrageRepository ouvrageRepository;
    private final PretRepository pretRepository;

    public OuvrageService(OuvrageRepository ouvrageRepository, PretRepository pretRepository) {
        this.ouvrageRepository = ouvrageRepository;
        this.pretRepository = pretRepository;
    }

    public List<Ouvrage> getAll(String niveau, Boolean disponible) {
        if (niveau != null && disponible != null) {
            return ouvrageRepository.findByNiveauIgnoreCaseAndDisponible(niveau, disponible);
        }
        if (niveau != null) {
            return ouvrageRepository.findByNiveauIgnoreCase(niveau);
        }
        if (disponible != null) {
            return ouvrageRepository.findByDisponible(disponible);
        }
        return ouvrageRepository.findAll();
    }

    public Ouvrage getById(Long id) {
        return ouvrageRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Ouvrage introuvable avec l'id " + id));
    }

    public Ouvrage create(Ouvrage ouvrage) {
        ouvrage.setId(null);
        if (ouvrageRepository.existsByCodeBarres(ouvrage.getCodeBarres())) {
            throw new IllegalArgumentException("Un autre ouvrage utilise déjà ce code-barres.");
        }
        return ouvrageRepository.save(ouvrage);
    }

    public Ouvrage update(Long id, Ouvrage updatedOuvrage) {
        Ouvrage existing = getById(id);
        if (!existing.getCodeBarres().equals(updatedOuvrage.getCodeBarres())
                && ouvrageRepository.existsByCodeBarres(updatedOuvrage.getCodeBarres())) {
            throw new IllegalArgumentException("Un autre ouvrage utilise déjà ce code-barres.");
        }
        existing.setTitre(updatedOuvrage.getTitre());
        existing.setNiveau(updatedOuvrage.getNiveau());
        existing.setCodeBarres(updatedOuvrage.getCodeBarres());
        existing.setDisponible(updatedOuvrage.isDisponible());
        return ouvrageRepository.save(existing);
    }

    @Transactional
    public void delete(Long id) {
        Ouvrage ouvrage = getById(id);
        pretRepository.deleteByOuvrageId(id);
        ouvrageRepository.delete(ouvrage);
    }
}
