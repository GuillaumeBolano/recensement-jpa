package fr.diginamic.entites;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente un département administratif
 */
@Entity
@Table(name="departements")
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
@ToString
public class Departement {

  /**
   * Code administratif unique du département
   * Ce code est utilisé comme clé primaire de l'entité
   */
  @Id
  @Column(name = "code_departement")
  @NonNull
  private String codeDepartement;

  /**
   * Région à laquelle appartient ce département
   */
  @ManyToOne
  @JoinColumn(name = "code_region")
  @NonNull
  @ToString.Exclude
  private Region region;

  /**
   * Liste des villes appartenant à ce département
   */
  @OneToMany(mappedBy = "departement")
  @ToString.Exclude
  private List<Ville> villes = new ArrayList<>();
}
