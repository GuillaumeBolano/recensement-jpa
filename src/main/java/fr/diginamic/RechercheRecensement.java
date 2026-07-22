package fr.diginamic;

import fr.diginamic.services.DepartementService;
import fr.diginamic.services.RegionService;
import fr.diginamic.services.VilleService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class RechercheRecensement {

  public static void main(String[] args) {
    EntityManagerFactory emf = Persistence.createEntityManagerFactory("recensement_db");
    EntityManager em = emf.createEntityManager();

    VilleService villeService = new VilleService(em);
    DepartementService dptService = new DepartementService(em);
    RegionService regionService = new RegionService(em);

    // Pour ne pas encombrer la console, j'ai commenté les méthodes au fur et à mesure
    // Pour tester, décommenter la méthode souhaitée.

    // Recherchez les villes dans l’ordre de population décroissante
//     villeService.trierParPopulationDecroissante();

    // Recherchez les villes dans l’ordre de population décroissante pour un département
    //donné.
//    villeService.trierParPopulationDecroissantePourDepartement("11");

    // Recherchez les villes dans l’ordre de population décroissante pour une région
    //donnée.
//    villeService.trierParPopulationDecroissantePourRegion(76);

    // Recherchez la population d’un département donné (avec une requête group by)
    // J'ai utilisé le GROUP BY mais j'ai le même résultat sans
//    dptService.afficherPopulationDepartment("11");

    // Recherchez la population d’une région donnée (avec une requête group by)
//    regionService.afficherPopulationRegion(76);

    // Recherchez toutes les villes dont la population est comprise entre un min et un max
    //pour un département donné
//    villeService.afficherVillesPourDepartementDansBornes("11", 1000, 2000);

    // Recherchez toutes les villes dont la population est comprise entre un min et un max
    //pour une région donnée
//    villeService.afficherVillesPourRegionDansBornes(76, 1000, 2000);

    // Recherchez toutes les villes dont la population est comprise entre un min et un max
    //pour l’ensemble de la France.
    villeService.afficherVillesDansBornes(1000, 2000);


    em.close();
    emf.close();
  }
}
