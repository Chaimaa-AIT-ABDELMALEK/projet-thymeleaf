package com.chaimaa.bibliothequescolaire.repository;

import com.chaimaa.bibliothequescolaire.entity.Eleve;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EleveRepository extends JpaRepository<Eleve, Long> {
}
