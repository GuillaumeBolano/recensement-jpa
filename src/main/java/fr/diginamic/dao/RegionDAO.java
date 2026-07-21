package fr.diginamic.dao;

import fr.diginamic.entites.Region;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import lombok.AllArgsConstructor;

import java.util.List;

/**
 * DAO permettant de gérer les opérations d'accès aux données
 * relatives à l'entité Region.
 */
@AllArgsConstructor
public class RegionDAO {

  /**
   * Gestionnaire d'entités JPA permettant d'effectuer les opérations
   * de persistance sur les entités.
   */
  private EntityManager em;

  /**
   * Recherche une région à partir de son code administratif
   *
   * @param code code administratif de la région
   * @return la région correspondante ou null si elle n'existe pas
   */
  public Region findByCode(int code) {
    return em.find(Region.class, code);
  }

  /**
   * Calcule la population totale d'une région
   *
   * @param code code administratif de la région
   * @return la population totale de la région ou 0 si la région n'existe pas
   */
  public int findPopulationTotale(int code) {
    TypedQuery<Long> query = em.createQuery("SELECT SUM(v.populationTotale) FROM Region r " +
            "JOIN r.departements d " +
            "JOIN d.villes v " +
            "WHERE r.code = :code " +
            "GROUP BY r.code", Long.class);
    query.setParameter("code", code);

    List<Long> population = query.getResultList();

    if (!population.isEmpty()) {
      return population.getFirst().intValue();
    }

    return 0;
  }

  /**
   * Enregistre une nouvelle région en base de données
   *
   * @param region région à enregistrer
   */
  public void save(Region region) {
    em.persist(region);
  }

}
