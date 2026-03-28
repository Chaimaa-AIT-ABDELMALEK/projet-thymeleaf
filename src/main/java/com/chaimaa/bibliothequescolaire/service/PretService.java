package com.chaimaa.bibliothequescolaire.service;

import com.chaimaa.bibliothequescolaire.dto.PretRequest;
import com.chaimaa.bibliothequescolaire.dto.RetardParMoisDto;
import com.chaimaa.bibliothequescolaire.dto.RetourRequest;
import com.chaimaa.bibliothequescolaire.dto.StatNiveauDto;
import com.chaimaa.bibliothequescolaire.entity.Eleve;
import com.chaimaa.bibliothequescolaire.entity.Ouvrage;
import com.chaimaa.bibliothequescolaire.entity.Pret;
import com.chaimaa.bibliothequescolaire.repository.EleveRepository;
import com.chaimaa.bibliothequescolaire.repository.OuvrageRepository;
import com.chaimaa.bibliothequescolaire.repository.PretRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PretService {

    private final PretRepository pretRepository;
    private final OuvrageRepository ouvrageRepository;
    private final EleveRepository eleveRepository;

    public PretService(PretRepository pretRepository, OuvrageRepository ouvrageRepository, EleveRepository eleveRepository) {
        this.pretRepository = pretRepository;
        this.ouvrageRepository = ouvrageRepository;
        this.eleveRepository = eleveRepository;
    }

    public List<Pret> getAll() {
        return pretRepository.findAll();
    }

    public Pret getById(Long id) {
        return pretRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Prêt introuvable avec l'id " + id));
    }

    public Pret create(PretRequest request) {
        Ouvrage ouvrage = ouvrageRepository.findById(request.ouvrageId())
                .orElseThrow(() -> new EntityNotFoundException("Ouvrage introuvable avec l'id " + request.ouvrageId()));

        Eleve eleve = eleveRepository.findById(request.eleveId())
                .orElseThrow(() -> new EntityNotFoundException("Élève introuvable avec l'id " + request.eleveId()));

        if (!ouvrage.isDisponible()) {
            throw new IllegalStateException("Cet ouvrage n'est pas disponible pour le prêt");
        }

        if (request.dateRetourPrevu().isBefore(request.datePret())) {
            throw new IllegalArgumentException("La date de retour prévue doit être après ou égale à la date de prêt");
        }

        Pret pret = Pret.builder()
                .datePret(request.datePret())
                .dateRetourPrevu(request.dateRetourPrevu())
                .ouvrage(ouvrage)
                .eleve(eleve)
                .build();

        ouvrage.setDisponible(false);
        ouvrageRepository.save(ouvrage);

        return pretRepository.save(pret);
    }

    public Pret enregistrerRetour(Long pretId, RetourRequest request) {
        Pret pret = getById(pretId);

        if (pret.getDateRetour() != null) {
            throw new IllegalStateException("Le retour de ce prêt a déjà été enregistré");
        }

        if (request.dateRetour().isBefore(pret.getDatePret())) {
            throw new IllegalArgumentException("La date de retour ne peut pas être avant la date de prêt");
        }

        pret.setDateRetour(request.dateRetour());
        pret.getOuvrage().setDisponible(true);
        ouvrageRepository.save(pret.getOuvrage());
        return pretRepository.save(pret);
    }

    public void delete(Long id) {
        Pret pret = getById(id);
        if (pret.getDateRetour() == null && pret.getOuvrage() != null) {
            pret.getOuvrage().setDisponible(true);
            ouvrageRepository.save(pret.getOuvrage());
        }
        pretRepository.delete(pret);
    }

    public List<Pret> getRetardsParClasse(String classe) {
        return pretRepository.findByEleveClasseIgnoreCaseAndDateRetourIsNullAndDateRetourPrevuBefore(classe, LocalDate.now());
    }

    public List<StatNiveauDto> getStatsPretsParNiveau() {
        return pretRepository.countPretsByNiveau();
    }

    public List<RetardParMoisDto> getStatsRetardsParMois() {
        return pretRepository.countRetardsByMonthRaw().stream()
                .map(row -> new RetardParMoisDto(
                        ((Number) row[0]).intValue(),
                        ((Number) row[1]).intValue(),
                        ((Number) row[2]).longValue()
                ))
                .toList();
    }
}
