package fr.diginamic.services;

import fr.diginamic.dao.RegionDAO;
import fr.diginamic.entites.Region;
import jakarta.persistence.EntityManager;

/**
 * Service contenant les règles métier liées aux régions
 */
public class RegionService {

  /**
   * DAO permettant l'accès aux données des régions.
   */
  private final RegionDAO regionDAO;

  /**
   * Constructeur du service des régions
   * @param em le gestionnaire d'entités utilisé par le DAO
   */
  public RegionService(EntityManager em) {
    this.regionDAO = new RegionDAO(em);
  }

  /**
   * Recherche une région existante ou la crée si elle n'existe pas
   *
   * @param regionInsert région à rechercher ou à enregistrer
   * @return la région existante ou la région nouvellement créée
   */
  public Region creerSiAbsent(Region regionInsert) {

    Region region = regionDAO.findByCode(regionInsert.getCode());

    if (region == null) {
      regionDAO.save(regionInsert);
      return regionInsert;
    }

    return region;
  }

  /**
   * Affiche la population totale d'une région identifiée par son code
   *
   * @param code code administratif de la région
   */
  public void afficherPopulationRegion(int code) {
    int population = regionDAO.findPopulationTotale(76);
    Region region = regionDAO.findByCode(76);

    System.out.println("La population de la région " + region.getNom() + " est de " + population);
  }
}
