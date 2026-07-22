package fr.diginamic.dao;

import fr.diginamic.entites.Ville;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import lombok.AllArgsConstructor;

import java.util.List;

/**
 * DAO permettant de gérer les opérations d'accès aux données
 * relatives à l'entité Ville.
 */
@AllArgsConstructor
public class VilleDAO {

  /**
   * Gestionnaire d'entités JPA permettant d'effectuer les opérations
   * de persistance sur les entités.
   */
  private EntityManager em;

  /**
   * Recherche une ville à partir de son département et de son code commune.
   * Le code commune n'étant pas unique au niveau national, il est nécessaire de
   * le coupler au code du département pour l'identifier de manière unique.
   *
   * @param codeDpt code administratif du département
   * @param codeCom code administratif de la commune
   * @return la ville correspondante ou null si elle n'existe pas
   */
  public Ville findByDepartementAndCodeCommune(String codeDpt, int codeCom) {
    TypedQuery<Ville> query = em.createQuery("SELECT v FROM Ville v WHERE v.codeCommune = :commune AND v.departement.codeDepartement = :dept", Ville.class);
    query.setParameter("commune", codeCom);
    query.setParameter("dept", codeDpt);
    List<Ville> villes = query.getResultList();

    if (!villes.isEmpty()) {
      return villes.getFirst();
    }

    return null;
  }

  /**
   * Recherche toutes les villes classées par population décroissante
   *
   * @return liste des villes triées de la plus peuplée à la moins peuplée
   */
  public List<Ville> findByPopulationDecroissante() {
    TypedQuery<Ville> query = em.createQuery("SELECT v FROM Ville v ORDER BY v.populationTotale DESC", Ville.class);

    return query.getResultList();
  }

  /**
   * Recherche les villes d'un département classées par population décroissante
   *
   * @param codeDpt code administratif du département
   * @return liste des villes du département triées par population décroissante
   */
  public List<Ville> findByPopulationDecroissanteByDepartement(String codeDpt) {
    TypedQuery<Ville> query = em.createQuery("SELECT v FROM Ville v " +
            "JOIN v.departement d " +
            "WHERE d.codeDepartement = :code " +
            "ORDER BY v.populationTotale DESC", Ville.class);
    query.setParameter("code", codeDpt);

    return query.getResultList();
  }

  /**
   * Recherche les villes d'une région classées par population décroissante
   *
   * @param code code administratif de la région
   * @return liste des villes de la région triées par population décroissante
   */
  public List<Ville> findByPopulationDecroissanteByRegion(int code) {
    TypedQuery<Ville> query = em.createQuery("SELECT v FROM Ville v " +
            "JOIN v.departement d " +
            "JOIN d.region r " +
            "WHERE r.code = :code " +
            "ORDER BY v.populationTotale DESC", Ville.class);
    query.setParameter("code", code);

    return query.getResultList();
  }

  /**
   * Recherche les villes d'un département dont la population est comprise
   * entre deux valeurs
   *
   * @param codeDpt code administratif du département
   * @param borneMin population minimale incluse
   * @param borneMax population maximale incluse
   * @return liste des villes correspondant au critère de population
   */
  public List<Ville> findByPopulationByDepartementWithinLimits(String codeDpt, int borneMin, int borneMax) {
    TypedQuery<Ville> query = em.createQuery("SELECT v FROM Ville v " +
            "JOIN v.departement d " +
            "WHERE d.codeDepartement = :code " +
            "AND v.populationTotale BETWEEN :min AND :max", Ville.class);
    query.setParameter("code", codeDpt);
    query.setParameter("min", borneMin);
    query.setParameter("max", borneMax);

    return query.getResultList();
  }

  /**
   * Recherche les villes d'une région dont la population est comprise
   * entre deux valeurs
   *
   * @param code code administratif de la région
   * @param borneMin population minimale incluse
   * @param borneMax population maximale incluse
   * @return liste des villes correspondant au critère de population
   */
  public List<Ville> findByPopulationByRegionWithinLimits(int code, int borneMin, int borneMax) {
    TypedQuery<Ville> query = em.createQuery("SELECT v FROM Ville v " +
            "JOIN v.departement d " +
            "JOIN d.region r " +
            "WHERE r.code = :code " +
            "AND v.populationTotale BETWEEN :min AND :max", Ville.class);
    query.setParameter("code", code);
    query.setParameter("min", borneMin);
    query.setParameter("max", borneMax);

    return query.getResultList();
  }

  /**
   * Recherche les villes dont la population est comprise entre deux valeurs
   *
   * @param borneMin population minimale incluse
   * @param borneMax population maximale incluse
   * @return liste des villes correspondant au critère de population
   */
  public List<Ville> findByPopulationWithinLimits(int borneMin, int borneMax) {
    TypedQuery<Ville> query = em.createQuery("SELECT v FROM Ville v " +
            "WHERE v.populationTotale BETWEEN :min AND :max", Ville.class);
    query.setParameter("min", borneMin);
    query.setParameter("max", borneMax);

    return query.getResultList();
  }

  /**
   *Enregistre une nouvelle ville en base de données
   *
   * @param ville ville à enregistrer
   */
  public void save(Ville ville) {
    em.persist(ville);
  }
}
