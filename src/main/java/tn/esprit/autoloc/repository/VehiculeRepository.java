package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule,Long> {

    List<Vehicule> findByMarque(String marque);
    List<Vehicule> findByCategorie(CategorieVehicule categorie);
    List<Vehicule> findByStatut(StatutVehicule statut);

    List<Vehicule> findByMarqueContainingIgnoreCase(String marque);
    List<Vehicule> findByModeleStartingWithIgnoreCase(String modele);

    List<Vehicule> findByTarifJournalierGreaterThan(Double tarif);
    List<Vehicule> findByTarifJournalierLessThan(Double tarif);
    List<Vehicule> findByTarifJournalierGreaterThanEqual(Double tarif);

    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule c1,CategorieVehicule c2);
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, Double tarif);

    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);
    List<Vehicule> findAllByOrderByTarifJournalierDesc();


    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);

    @Query("SELECT v.agence.idAgence, v.agence.nom, COUNT(v) FROM Vehicule v " +
            "GROUP BY v.agence.idAgence, v.agence.nom")
    List<Object[]> countVehiculesByAgence();

}
