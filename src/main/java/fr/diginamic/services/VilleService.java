package fr.diginamic.services;

import fr.diginamic.dao.VilleDAO;
import fr.diginamic.entites.Ville;
import jakarta.persistence.EntityManager;

import java.util.List;

/**
 * Service contenant les règles métier liées aux villes
 */
public class VilleService {

  /**
   * DAO permettant l'accès aux données des villes
   */
  private final VilleDAO villeDAO;

  /**
   * Constructeur du service des villes
   * @param em le gestionnaire d'entités utilisé par le DAO
   */
  public VilleService(EntityManager em) {
    this.villeDAO = new VilleDAO(em);
  }

  /**
   * Recherche une ville existante ou la crée si elle n'existe pas
   *
   * @param villeInsert ville à rechercher ou à enregistrer
   * @return la ville existante ou la ville nouvellement créée
   */
  public Ville creerSiAbsent(Ville villeInsert) {
    Ville ville = villeDAO.findByDepartementAndCodeCommune(
            villeInsert.getDepartement().getCodeDepartement(),
            villeInsert.getCodeCommune()
    );

    if (ville == null) {
      villeDAO.save(villeInsert);
      return villeInsert;
    }

    return ville;
  }

  /**
   * Affiche la liste des villes triées par ordre décroissant de population
   */
  public void trierParPopulationDecroissante() {
    List<Ville> villes = villeDAO.findByPopulationDecroissante();villeDAO.findByPopulationDecroissante();

    if (!villes.isEmpty()) {
      for (Ville ville : villes) {
        System.out.println(ville);
      }
    } else {
      System.out.println("Aucune ville trouvée");
    }
  }

  /**
   * Affiche les villes d'un département triées par ordre décroissant de population
   *
   * @param code code administratif du département
   */
  public void trierParPopulationDecroissantePourDepartement(String code) {
    List<Ville> villes = villeDAO.findByPopulationDecroissanteByDepartement(code);

    if (!villes.isEmpty()) {
      for (Ville ville : villes) {
        System.out.println(ville);
      }
    } else {
      System.out.println("Aucune ville trouvée");
    }
  }

  /**
   * Affiche les villes d'une région triées par ordre décroissant de population
   *
   * @param code code administratif de la région
   */
  public void trierParPopulationDecroissantePourRegion(int code) {
    List<Ville> villes = villeDAO.findByPopulationDecroissanteByRegion(code);

    if (!villes.isEmpty()) {
      for (Ville ville : villes) {
        System.out.println(ville);
      }
    } else {
      System.out.println("Aucune ville trouvée");
    }
  }

  /**
   *  Affiche les villes d'un département dont la population est comprise
   *  entre deux valeurs données
   *
   * @param code code administratif du département
   * @param minPop population minimale acceptée
   * @param maxPop population maximale acceptée
   */
  public void afficherVillesPourDepartementDansBornes(String code, int minPop, int maxPop) {
    List<Ville> villes = villeDAO.findByPopulationByDepartementWithinLimits(code, minPop, maxPop);

    if (!villes.isEmpty()) {
      for (Ville ville : villes) {
        System.out.println(ville);
      }
    } else {
      System.out.println("Aucune ville trouvée pour ce département");
    }
  }

  /**
   *  Affiche les villes d'une région dont la population est comprise
   *  entre deux valeurs données
   *
   * @param code code administratif de la région
   * @param minPop population minimale acceptée
   * @param maxPop population maximale acceptée
   */
  public void afficherVillesPourRegionDansBornes(int code, int minPop, int maxPop) {
    List<Ville> villes = villeDAO.findByPopulationByRegionWithinLimits(code, minPop, maxPop);

    if (!villes.isEmpty()) {
      for (Ville ville : villes) {
        System.out.println(ville);
      }
    } else {
      System.out.println("Aucune ville trouvée pour cette région");
    }
  }

  /**
   * Affiche les villes dont la population est comprise entre deux valeurs données
   *
   * @param minPop population minimale acceptée
   * @param maxPop population maximale acceptée
   */
  public void afficherVillesDansBornes(int minPop, int maxPop) {
    List<Ville> villes = villeDAO.findByPopulationWithinLimits(minPop, maxPop);

    if (!villes.isEmpty()) {
      for (Ville ville : villes) {
        System.out.println(ville);
      }
    } else {
      System.out.println("Aucune ville trouvée pour cette région");
    }
  }
}
