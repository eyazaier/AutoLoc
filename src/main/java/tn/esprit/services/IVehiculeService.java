package tn.esprit.services;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {

    List<Vehicule> findAll();

    List<Vehicule> findByMarque(String marque);

    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    List<Vehicule> findByStatut(StatutVehicule statut);

    List<Vehicule> findByMarqueContaining(String marque);

    List<Vehicule> findByModeleStartingWith(String modele);

    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule categorie1, CategorieVehicule categorie2);

    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);

    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    List<Vehicule> findByOrderByTarifJournalierDesc();

    Vehicule findById(Long id);

    Vehicule save(Vehicule entity);

    void deleteById(Long id);

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
}
