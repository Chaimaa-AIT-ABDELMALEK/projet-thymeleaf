package com.chaimaa.bibliothequescolaire.service;

import com.chaimaa.bibliothequescolaire.entity.Eleve;
import com.chaimaa.bibliothequescolaire.repository.EleveRepository;
import com.chaimaa.bibliothequescolaire.repository.PretRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EleveService {

    private final EleveRepository eleveRepository;
    private final PretRepository pretRepository;

    public EleveService(EleveRepository eleveRepository, PretRepository pretRepository) {
        this.eleveRepository = eleveRepository;
        this.pretRepository = pretRepository;
    }

    public List<Eleve> getAll() {
        return eleveRepository.findAll();
    }

    public Eleve getById(Long id) {
        return eleveRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Élève introuvable avec l'id " + id));
    }

    public Eleve create(Eleve eleve) {
        eleve.setId(null);
        return eleveRepository.save(eleve);
    }

    public Eleve update(Long id, Eleve updatedEleve) {
        Eleve existing = getById(id);
        existing.setNom(updatedEleve.getNom());
        existing.setClasse(updatedEleve.getClasse());
        existing.setMatricule(updatedEleve.getMatricule());
        return eleveRepository.save(existing);
    }

    @Transactional
    public void delete(Long id) {
        Eleve eleve = getById(id);

        pretRepository.findByEleveId(id).stream()
                .filter(pret -> pret.getDateRetour() == null && pret.getOuvrage() != null)
                .forEach(pret -> pret.getOuvrage().setDisponible(true));

        pretRepository.deleteByEleveId(id);
        eleveRepository.delete(eleve);
    }
}
