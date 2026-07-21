package fr.diginamic;

import fr.diginamic.dao.DepartementDAO;
import fr.diginamic.dao.RegionDAO;
import fr.diginamic.dao.VilleDAO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class RechercheRecensement {

  public static void main(String[] args) {
    EntityManagerFactory emf = Persistence.createEntityManagerFactory("recensement_db");
    EntityManager em = emf.createEntityManager();

    VilleDAO villeDAO = new VilleDAO(em);
    DepartementDAO departementDAO = new DepartementDAO(em);
    RegionDAO regionDAO = new RegionDAO(em);

    /**
     * A DECOMMENTER POUR TESTER
     */

    // Recherchez les villes dans l’ordre de population décroissante
//    List<Ville> villes = villeDAO.findByPopulationDecroissante();

//    for (Ville ville : villes) {
//      System.out.println(ville);
//    }

    // Recherchez les villes dans l’ordre de population décroissante pour un département
    //donné.
//    List<Ville> villes2 = villeDAO.findByPopulationDecroissanteByDepartement("11");
//
//    for (Ville ville : villes2) {
//      System.out.println(ville);
//    }

    // Recherchez les villes dans l’ordre de population décroissante pour une région
    //donnée.
//    List<Ville> villes3 = villeDAO.findByPopulationDecroissanteByRegion(76);
//
//    for (Ville ville : villes3) {
//      System.out.println(ville);
//    }

    // Recherchez la population d’un département donné (avec une requête group by)
    // J'ai utilisé le GROUP BY mais j'ai le même résultat sans
//    int popDepartement = departementDAO.findPopulationTotale("11");
//
//    System.out.println(popDepartement);

    // Recherchez la population d’une région donnée (avec une requête group by)
//    int popRegion = regionDAO.findPopulationTotale(76);
//
//    System.out.println(popRegion);

    // Recherchez toutes les villes dont la population est comprise entre un min et un max
    //pour un département donné
//    List<Ville> villes4 = villeDAO.findByPopulationByDepartementWithLimits("11", 1000, 2000);
//
//    for (Ville ville : villes4) {
//      System.out.println(ville);
//    }

    // Recherchez toutes les villes dont la population est comprise entre un min et un max
    //pour une région donnée
//    List<Ville> villes5 = villeDAO.findByPopulationByRegionWithLimits(76, 1000, 2000);
//
//    for (Ville ville : villes5) {
//      System.out.println(ville);
//    }

    // Recherchez toutes les villes dont la population est comprise entre un min et un max
    //pour l’ensemble de la France.
//    List<Ville> villes6 = villeDAO.findByPopulationWithLimits(1000, 2000);
//
//    for (Ville ville : villes6) {
//      System.out.println(ville);
//    }


    em.close();
    emf.close();
  }
}
