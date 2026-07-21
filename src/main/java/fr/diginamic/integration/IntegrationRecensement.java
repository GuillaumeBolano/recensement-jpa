package fr.diginamic.integration;

import fr.diginamic.dao.DepartementDAO;
import fr.diginamic.dao.RegionDAO;
import fr.diginamic.dao.VilleDAO;
import fr.diginamic.entites.Departement;
import fr.diginamic.entites.Region;
import fr.diginamic.entites.Ville;
import fr.diginamic.services.DepartementService;
import fr.diginamic.services.RegionService;
import fr.diginamic.services.VilleService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class IntegrationRecensement {
  public static void main(String[] args) throws IOException {
    Path pathFile = Paths.get("src/main/resources/recensement.csv");
    List<String> lignes = Files.readAllLines(pathFile, StandardCharsets.UTF_8);
    EntityManagerFactory emf = Persistence.createEntityManagerFactory("recensement_db");
    EntityManager em = emf.createEntityManager();
    EntityTransaction transaction = em.getTransaction();

    RegionDAO regionDAO = new RegionDAO(em);
    RegionService regionService = new RegionService(regionDAO);
    DepartementDAO departementDAO = new DepartementDAO(em);
    DepartementService departementService = new DepartementService(departementDAO);
    VilleDAO villeDAO = new VilleDAO(em);
    VilleService villeService = new VilleService(villeDAO);

    lignes.removeFirst();

    transaction.begin();

    for (String ligne : lignes) {
      String[] tokens = ligne.split(";");

      Region regionCSV = new Region(Integer.parseInt(tokens[0]), tokens[1]);
      Region region = regionService.creerSiAbsent(regionCSV);

      Departement departementCSV = new Departement(tokens[2], region);
      Departement departement = departementService.creerSiAbsent(departementCSV);

      Ville villeCSV = new Ville(Integer.parseInt(tokens[5]),
              tokens[6],
              Integer.parseInt(tokens[9].replace(" ", "")),
              departement
      );
      villeService.creerSiAbsent(villeCSV);
    }

    transaction.commit();

    em.close();
    emf.close();
  }
}
