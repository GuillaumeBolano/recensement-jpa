package fr.diginamic.services;

import fr.diginamic.dao.DepartementDAO;
import fr.diginamic.entites.Departement;
import lombok.AllArgsConstructor;

/**
 * Service contenant les règles métier liées aux départements
 */
@AllArgsConstructor
public class DepartementService {

  /**
   * DAO permettant l'accès aux données des départements
   */
  private DepartementDAO departementDAO;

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
}
