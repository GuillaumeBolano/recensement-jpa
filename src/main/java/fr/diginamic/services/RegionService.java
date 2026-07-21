package fr.diginamic.services;

import fr.diginamic.dao.RegionDAO;
import fr.diginamic.entites.Region;
import lombok.AllArgsConstructor;

/**
 * Service contenant les règles métier liées aux régions
 */
@AllArgsConstructor
public class RegionService {

  /**
   * DAO permettant l'accès aux données des régions.
   */
  private RegionDAO regionDAO;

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
}
