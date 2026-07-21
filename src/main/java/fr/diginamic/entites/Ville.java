package fr.diginamic.entites;

import jakarta.persistence.*;
import lombok.*;

/**
 * Représente une commune française
 */
@Entity
@Table(name = "villes",
uniqueConstraints =
@UniqueConstraint(columnNames = {"code_departement", "code_commune"}))
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
@ToString
public class Ville {

  /**
   * Identifiant technique généré automatiquement par la base de données
   */
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Setter(AccessLevel.NONE)
  private int id;

  /**
   * Code administratif de la commune
   */
  @Column(name = "code_commune")
  @NonNull
  private int codeCommune;

  /**
   * Nom de la commune.
   */
  @NonNull
  private String nom;

  /**
   * Population totale de la commune
   */
  @Column(name = "pop_totale")
  @NonNull
  private int populationTotale;

  /**
   * Département auquel appartient cette commune
   */
  @ManyToOne
  @JoinColumn(name = "code_departement")
  @ToString.Exclude
  @NonNull
  private Departement departement;

}
