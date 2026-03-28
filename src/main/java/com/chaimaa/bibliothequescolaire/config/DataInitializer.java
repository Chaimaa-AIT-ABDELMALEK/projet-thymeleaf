package com.chaimaa.bibliothequescolaire.config;

import com.chaimaa.bibliothequescolaire.entity.Eleve;
import com.chaimaa.bibliothequescolaire.entity.Ouvrage;
import com.chaimaa.bibliothequescolaire.entity.Pret;
import com.chaimaa.bibliothequescolaire.repository.EleveRepository;
import com.chaimaa.bibliothequescolaire.repository.OuvrageRepository;
import com.chaimaa.bibliothequescolaire.repository.PretRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(OuvrageRepository ouvrageRepository,
                               EleveRepository eleveRepository,
                               PretRepository pretRepository) {
        return args -> {
            if (ouvrageRepository.count() > 0 || eleveRepository.count() > 0 || pretRepository.count() > 0) {
                return;
            }

            List<Ouvrage> ouvrages = new ArrayList<>();
            ouvrages.add(ouvrageRepository.save(ouvrage("Mathématiques 1ère année", "Collège", "OUV-1001", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Physique Terminale", "Lycée", "OUV-1002", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Français 6ème", "Primaire", "OUV-1003", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("SVT Collège", "Collège", "OUV-1004", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Anglais 5ème", "Collège", "OUV-1005", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Histoire-Géo 4ème", "Collège", "OUV-1006", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Sciences 3AP", "Primaire", "OUV-1007", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Lecture CE2", "Primaire", "OUV-1008", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Grammaire CM1", "Primaire", "OUV-1009", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Mathématiques 2BAC", "Lycée", "OUV-1010", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Chimie 1BAC", "Lycée", "OUV-1011", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Philosophie Terminale", "Lycée", "OUV-1012", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Programmation Python", "Lycée", "OUV-1013", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Géométrie 6ème", "Collège", "OUV-1014", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Orthographe CE1", "Primaire", "OUV-1015", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Éducation Islamique 2AC", "Collège", "OUV-1016", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Économie 1BAC", "Lycée", "OUV-1017", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Informatique 3AC", "Collège", "OUV-1018", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Conte et Lecture CP", "Primaire", "OUV-1019", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Analyse Mathématique", "Lycée", "OUV-1020", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Atelier de Lecture", "Primaire", "OUV-1021", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Exercices de Chimie", "Lycée", "OUV-1022", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Éducation Civique 6ème", "Collège", "OUV-1023", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Français 2BAC", "Lycée", "OUV-1024", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Algorithmique avancée", "Lycée", "OUV-1025", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Atelier d'écriture CE2", "Primaire", "OUV-1026", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Mathématiques 3AC", "Collège", "OUV-1027", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("SVT 1BAC", "Lycée", "OUV-1028", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Poésie CM2", "Primaire", "OUV-1029", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Technologie 2AC", "Collège", "OUV-1030", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Culture générale", "Lycée", "OUV-1031", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Calcul mental CE1", "Primaire", "OUV-1032", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Lecture suivie 5ème", "Collège", "OUV-1033", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Géographie BAC", "Lycée", "OUV-1034", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Expressions écrites CM1", "Primaire", "OUV-1035", true)));
            ouvrages.add(ouvrageRepository.save(ouvrage("Robotique scolaire", "Collège", "OUV-1036", true)));

            List<Eleve> eleves = new ArrayList<>();
            eleves.add(eleveRepository.save(eleve("Chaimaa Ait Abdelmalek", "2BAC-SM", "MAT-001")));
            eleves.add(eleveRepository.save(eleve("Zakia Azizi", "1BAC-SE", "MAT-002")));
            eleves.add(eleveRepository.save(eleve("Youssef El Amrani", "3AC-1", "MAT-003")));
            eleves.add(eleveRepository.save(eleve("Sara Bennani", "6AP-A", "MAT-004")));
            eleves.add(eleveRepository.save(eleve("Amine Tazi", "TC-SCI", "MAT-005")));
            eleves.add(eleveRepository.save(eleve("Noura Idrissi", "2BAC-PC", "MAT-006")));
            eleves.add(eleveRepository.save(eleve("Hamza Alaoui", "5AP-B", "MAT-007")));
            eleves.add(eleveRepository.save(eleve("Lina Berrada", "1BAC-LSH", "MAT-008")));
            eleves.add(eleveRepository.save(eleve("Mehdi Chraibi", "2AC-2", "MAT-009")));
            eleves.add(eleveRepository.save(eleve("Aya Saidi", "4AP-A", "MAT-010")));
            eleves.add(eleveRepository.save(eleve("Omar Fassi", "3AC-2", "MAT-011")));
            eleves.add(eleveRepository.save(eleve("Salma Tahiri", "2BAC-ECO", "MAT-012")));
            eleves.add(eleveRepository.save(eleve("Rania Kabbaj", "CE2-A", "MAT-013")));
            eleves.add(eleveRepository.save(eleve("Yassine Mernissi", "1BAC-SM", "MAT-014")));
            eleves.add(eleveRepository.save(eleve("Imane Laghzaoui", "CM1-B", "MAT-015")));
            eleves.add(eleveRepository.save(eleve("Adil El Fihri", "6AP-B", "MAT-016")));
            eleves.add(eleveRepository.save(eleve("Meriem Oufkir", "TC-LET", "MAT-017")));
            eleves.add(eleveRepository.save(eleve("Hicham Naciri", "2BAC-SVT", "MAT-018")));
            eleves.add(eleveRepository.save(eleve("Kenza Bouzid", "CP-A", "MAT-019")));
            eleves.add(eleveRepository.save(eleve("Sofiane Bousfiha", "2AC-1", "MAT-020")));
            eleves.add(eleveRepository.save(eleve("Nadia El Gharbi", "CE1-B", "MAT-021")));
            eleves.add(eleveRepository.save(eleve("Taha Benkirane", "3AP-A", "MAT-022")));
            eleves.add(eleveRepository.save(eleve("Ikram Amani", "1BAC-SE", "MAT-023")));
            eleves.add(eleveRepository.save(eleve("Reda Lahbabi", "4AP-B", "MAT-024")));
            eleves.add(eleveRepository.save(eleve("Mouad Bennis", "2BAC-SM", "MAT-025")));
            eleves.add(eleveRepository.save(eleve("Asmae Chakir", "1BAC-SE", "MAT-026")));
            eleves.add(eleveRepository.save(eleve("Ilham El Yazidi", "3AC-3", "MAT-027")));
            eleves.add(eleveRepository.save(eleve("Walid El Mansouri", "5AP-A", "MAT-028")));
            eleves.add(eleveRepository.save(eleve("Fatima Zahra El Idrissi", "TC-SCI", "MAT-029")));
            eleves.add(eleveRepository.save(eleve("Khadija Ouhammou", "2BAC-PC", "MAT-030")));
            eleves.add(eleveRepository.save(eleve("Anas Boulahya", "CE2-B", "MAT-031")));
            eleves.add(eleveRepository.save(eleve("Oumaima El Fassi", "CM2-A", "MAT-032")));
            eleves.add(eleveRepository.save(eleve("Soufiane Ezzoubi", "2AC-3", "MAT-033")));
            eleves.add(eleveRepository.save(eleve("Hajar Lamrani", "1BAC-LSH", "MAT-034")));
            eleves.add(eleveRepository.save(eleve("Ayoub Serghini", "6AP-C", "MAT-035")));
            eleves.add(eleveRepository.save(eleve("Salwa Jabrane", "4AP-C", "MAT-036")));

            creerPret(pretRepository, ouvrages.get(0), eleves.get(1), LocalDate.now().minusDays(20), LocalDate.now().minusDays(12), LocalDate.now().minusDays(10));
            creerPret(pretRepository, ouvrages.get(1), eleves.get(0), LocalDate.now().minusDays(14), LocalDate.now().minusDays(4), null);
            creerPret(pretRepository, ouvrages.get(2), eleves.get(3), LocalDate.now().minusDays(8), LocalDate.now().plusDays(3), null);
            creerPret(pretRepository, ouvrages.get(3), eleves.get(2), LocalDate.now().minusDays(26), LocalDate.now().minusDays(16), LocalDate.now().minusDays(14));
            creerPret(pretRepository, ouvrages.get(4), eleves.get(4), LocalDate.now().minusDays(18), LocalDate.now().minusDays(7), null);
            creerPret(pretRepository, ouvrages.get(5), eleves.get(8), LocalDate.now().minusDays(9), LocalDate.now().plusDays(5), null);
            creerPret(pretRepository, ouvrages.get(6), eleves.get(6), LocalDate.now().minusDays(30), LocalDate.now().minusDays(21), LocalDate.now().minusDays(19));
            creerPret(pretRepository, ouvrages.get(7), eleves.get(12), LocalDate.now().minusDays(11), LocalDate.now().minusDays(2), null);
            creerPret(pretRepository, ouvrages.get(8), eleves.get(14), LocalDate.now().minusDays(6), LocalDate.now().plusDays(7), null);
            creerPret(pretRepository, ouvrages.get(9), eleves.get(5), LocalDate.now().minusDays(15), LocalDate.now().minusDays(5), LocalDate.now().minusDays(2));
            creerPret(pretRepository, ouvrages.get(10), eleves.get(11), LocalDate.now().minusDays(12), LocalDate.now().minusDays(1), null);
            creerPret(pretRepository, ouvrages.get(11), eleves.get(7), LocalDate.now().minusDays(25), LocalDate.now().minusDays(15), LocalDate.now().minusDays(13));
            creerPret(pretRepository, ouvrages.get(12), eleves.get(13), LocalDate.now().minusDays(7), LocalDate.now().plusDays(8), null);
            creerPret(pretRepository, ouvrages.get(13), eleves.get(10), LocalDate.now().minusDays(17), LocalDate.now().minusDays(6), LocalDate.now().minusDays(4));
            creerPret(pretRepository, ouvrages.get(14), eleves.get(20), LocalDate.now().minusDays(13), LocalDate.now().minusDays(3), null);
            creerPret(pretRepository, ouvrages.get(15), eleves.get(19), LocalDate.now().minusDays(5), LocalDate.now().plusDays(9), null);
            creerPret(pretRepository, ouvrages.get(16), eleves.get(16), LocalDate.now().minusDays(24), LocalDate.now().minusDays(12), LocalDate.now().minusDays(11));
            creerPret(pretRepository, ouvrages.get(17), eleves.get(22), LocalDate.now().minusDays(16), LocalDate.now().minusDays(4), null);
            creerPret(pretRepository, ouvrages.get(18), eleves.get(18), LocalDate.now().minusDays(10), LocalDate.now().plusDays(2), null);
            creerPret(pretRepository, ouvrages.get(19), eleves.get(17), LocalDate.now().minusDays(28), LocalDate.now().minusDays(18), LocalDate.now().minusDays(17));
            creerPret(pretRepository, ouvrages.get(20), eleves.get(21), LocalDate.now().minusDays(4), LocalDate.now().plusDays(10), null);
            creerPret(pretRepository, ouvrages.get(21), eleves.get(23), LocalDate.now().minusDays(22), LocalDate.now().minusDays(8), LocalDate.now().minusDays(6));
            creerPret(pretRepository, ouvrages.get(22), eleves.get(15), LocalDate.now().minusDays(19), LocalDate.now().minusDays(5), null);
            creerPret(pretRepository, ouvrages.get(23), eleves.get(9), LocalDate.now().minusDays(3), LocalDate.now().plusDays(11), null);
            creerPret(pretRepository, ouvrages.get(24), eleves.get(24), LocalDate.now().minusDays(21), LocalDate.now().minusDays(10), LocalDate.now().minusDays(8));
            creerPret(pretRepository, ouvrages.get(25), eleves.get(30), LocalDate.now().minusDays(7), LocalDate.now().plusDays(6), null);
            creerPret(pretRepository, ouvrages.get(26), eleves.get(26), LocalDate.now().minusDays(18), LocalDate.now().minusDays(7), null);
            creerPret(pretRepository, ouvrages.get(27), eleves.get(29), LocalDate.now().minusDays(12), LocalDate.now().minusDays(2), LocalDate.now().minusDays(1));
            creerPret(pretRepository, ouvrages.get(28), eleves.get(31), LocalDate.now().minusDays(5), LocalDate.now().plusDays(8), null);
            creerPret(pretRepository, ouvrages.get(29), eleves.get(32), LocalDate.now().minusDays(16), LocalDate.now().minusDays(4), null);
            creerPret(pretRepository, ouvrages.get(30), eleves.get(33), LocalDate.now().minusDays(11), LocalDate.now().plusDays(5), null);
            creerPret(pretRepository, ouvrages.get(31), eleves.get(35), LocalDate.now().minusDays(23), LocalDate.now().minusDays(12), LocalDate.now().minusDays(10));
            creerPret(pretRepository, ouvrages.get(32), eleves.get(27), LocalDate.now().minusDays(9), LocalDate.now().plusDays(4), null);
            creerPret(pretRepository, ouvrages.get(33), eleves.get(25), LocalDate.now().minusDays(20), LocalDate.now().minusDays(9), LocalDate.now().minusDays(6));
            creerPret(pretRepository, ouvrages.get(34), eleves.get(34), LocalDate.now().minusDays(6), LocalDate.now().plusDays(9), null);
            creerPret(pretRepository, ouvrages.get(35), eleves.get(28), LocalDate.now().minusDays(14), LocalDate.now().minusDays(3), null);

            ouvrageRepository.saveAll(ouvrages);
        };
    }

    private Ouvrage ouvrage(String titre, String niveau, String codeBarres, boolean disponible) {
        return Ouvrage.builder()
                .titre(titre)
                .niveau(niveau)
                .codeBarres(codeBarres)
                .disponible(disponible)
                .build();
    }

    private Eleve eleve(String nom, String classe, String matricule) {
        return Eleve.builder()
                .nom(nom)
                .classe(classe)
                .matricule(matricule)
                .build();
    }

    private void creerPret(PretRepository pretRepository,
                           Ouvrage ouvrage,
                           Eleve eleve,
                           LocalDate datePret,
                           LocalDate dateRetourPrevu,
                           LocalDate dateRetour) {
        if (dateRetour == null) {
            ouvrage.setDisponible(false);
        }

        pretRepository.save(Pret.builder()
                .datePret(datePret)
                .dateRetourPrevu(dateRetourPrevu)
                .dateRetour(dateRetour)
                .ouvrage(ouvrage)
                .eleve(eleve)
                .build());
    }
}
