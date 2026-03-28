package com.chaimaa.bibliothequescolaire.repository;

import com.chaimaa.bibliothequescolaire.entity.Ouvrage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OuvrageRepository extends JpaRepository<Ouvrage, Long> {
    List<Ouvrage> findByNiveauIgnoreCase(String niveau);
    List<Ouvrage> findByDisponible(boolean disponible);
    List<Ouvrage> findByNiveauIgnoreCaseAndDisponible(String niveau, boolean disponible);
    boolean existsByCodeBarres(String codeBarres);
}
