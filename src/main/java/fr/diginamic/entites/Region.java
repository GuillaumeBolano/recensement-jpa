package fr.diginamic.entites;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente une région administrative
 */
@Entity
@Table(name = "regions")
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
@ToString
public class Region {

  /**
   * Code administratif unique de la région
   * Ce code est utilisé comme clé primaire de l'entité
   */
  @Id
  @NonNull
  private int code;

  /**
   * Nom de la région
   */
  @Column(length = 100)
  @NonNull
  private String nom;

  /**
   * Liste des départements appartenant à cette région
   */
  @OneToMany(mappedBy = "region")
  @ToString.Exclude
  private List<Departement> departements = new ArrayList<>();
}
