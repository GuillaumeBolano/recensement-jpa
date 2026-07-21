package fr.diginamic.services;

import fr.diginamic.dao.VilleDAO;
import fr.diginamic.entites.Ville;
import lombok.AllArgsConstructor;

/**
 * Service contenant les règles métier liées aux villes
 */
@AllArgsConstructor
public class VilleService {

  /**
   * DAO permettant l'accès aux données des villes
   */
  private VilleDAO villeDAO;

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
}
