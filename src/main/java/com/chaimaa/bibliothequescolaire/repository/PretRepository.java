package com.chaimaa.bibliothequescolaire.repository;

import com.chaimaa.bibliothequescolaire.dto.RetardParMoisDto;
import com.chaimaa.bibliothequescolaire.dto.StatNiveauDto;
import com.chaimaa.bibliothequescolaire.entity.Pret;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface PretRepository extends JpaRepository<Pret, Long> {

    List<Pret> findByEleveClasseIgnoreCaseAndDateRetourIsNullAndDateRetourPrevuBefore(String classe, LocalDate date);

    boolean existsByEleveId(Long eleveId);

    boolean existsByOuvrageId(Long ouvrageId);

    List<Pret> findByEleveId(Long eleveId);

    List<Pret> findByOuvrageId(Long ouvrageId);

    void deleteByEleveId(Long eleveId);

    void deleteByOuvrageId(Long ouvrageId);

    @Query("""
            select new com.chaimaa.bibliothequescolaire.dto.StatNiveauDto(p.ouvrage.niveau, count(p))
            from Pret p
            group by p.ouvrage.niveau
            order by p.ouvrage.niveau
            """)
    List<StatNiveauDto> countPretsByNiveau();

    @Query(value = """
            select year(date_retour_prevu) as annee,
                   month(date_retour_prevu) as mois,
                   count(*) as nombreRetards
            from pret
            where (date_retour is null and date_retour_prevu < current_date())
               or (date_retour is not null and date_retour > date_retour_prevu)
            group by year(date_retour_prevu), month(date_retour_prevu)
            order by year(date_retour_prevu), month(date_retour_prevu)
            """, nativeQuery = true)
    List<Object[]> countRetardsByMonthRaw();

    @Query("select p from Pret p where p.id = :id")
    Pret findPretById(@Param("id") Long id);
}
