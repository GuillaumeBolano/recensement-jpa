package fr.diginamic.services;

import fr.diginamic.dao.DepartementDAO;
import fr.diginamic.entites.Departement;
import jakarta.persistence.EntityManager;

/**
 * Service contenant les règles métier liées aux départements
 */
public class DepartementService {

  /**
   * DAO permettant l'accès aux données des départements
   */
  private final DepartementDAO departementDAO;

  /**
   * Constructeur du service des départements
   * @param em le gestionnaire d'entités utilisé par le DAO
   */
  public DepartementService(EntityManager em) {
    this.departementDAO = new DepartementDAO(em);
  }

  /**
   * Recherche un département existant ou le crée s'il n'existe pas
   *
   * @param departementInsert département à rechercher ou à enregistrer
   * @return le département existant ou le département nouvellement créé
   */
  public Departement creerSiAbsent(Departement departementInsert) {
    Departement departement = departementDAO.findByCode(departementInsert.getCodeDepartement());

    if (departement == null) {
      departementDAO.save(departementInsert);
      return departementInsert;
    }

    return departement;
  }

  /**
   * Affiche la population totale d'un département identifié par son code
   *
   * @param code code administratif du département
   */
  public void afficherPopulationDepartment(String code) {
    int population = departementDAO.findPopulationTotale("11");
    Departement dpt = departementDAO.findByCode("11");

    System.out.println("La population totale du département est de " + population + " personnes");
  }
}
