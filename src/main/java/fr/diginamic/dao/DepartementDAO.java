package fr.diginamic.dao;

import fr.diginamic.entites.Departement;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import lombok.AllArgsConstructor;

import java.util.List;

/**
 * DAO permettant de gérer les opérations d'accès aux données
 * relatives à l'entité Departement.
 */
@AllArgsConstructor
public class DepartementDAO {

  /**
   * Gestionnaire d'entités JPA permettant d'effectuer les opérations
   * de persistance sur les entités.
   */
  private EntityManager em;

  /**
   * Recherche un département à partir de son code administratif
   *
   * @param code code administratif du département
   * @return le département correspondant ou null s'il n'existe pas
   */
  public Departement findByCode(String code) {
    return em.find(Departement.class, code);
  }

  /**
   * Calcule la population totale d'un département
   *
   * @param code code administratif du département
   * @return la population totale du département ou 0 si le département n'existe pas
   */
  public int findPopulationTotale(String code) {
    TypedQuery<Long> query = em.createQuery("SELECT SUM(v.populationTotale) FROM Departement d " +
            "JOIN d.villes v " +
            "WHERE d.codeDepartement = :code " +
            "GROUP BY d.codeDepartement", Long.class);
    query.setParameter("code", code);

    List<Long> population = query.getResultList();

    if (!population.isEmpty()) {
      return population.getFirst().intValue();
    }

    return 0;
  }

  /**
   * Enregistre un nouveau département en base de données
   *
   * @param departement département à enregistrer
   */
  public void save(Departement departement) {
    em.persist(departement);
  }
}
