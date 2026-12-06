package tn.esprit.autoloc.service;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
//import org.springframework.beans.factory.annotation.Autowired;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.EquipementRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.util.Date;
import java.util.List;

@Service
@AllArgsConstructor
@Slf4j

public class IVehiculeServiceImp implements IVehiculeService {
    //@Autowired
    //private VehiculeRepository VehiculeRepository

    private final VehiculeRepository VehiculeRepository;

    @Override
    public Vehicule ajouterVehicule(Vehicule Vehicule) {
        return VehiculeRepository.save(Vehicule);
    }

    @Override
    public Vehicule modifierVehicule(Vehicule Vehicule) {
        return VehiculeRepository.save(Vehicule);
    }

    @Override
    public List<Vehicule> afficherToutesVehicule() {
        return VehiculeRepository.findAll();
    }

    @Override
    public Vehicule afficherVehiculeById(Long id) {
        return VehiculeRepository.findById(id).orElse(null);
    }

    @Override
    public void supprimerVehicule(Long id) {
        VehiculeRepository.deleteById(id);

    }


    private final VehiculeRepository vehiculeRepository;

    public List<Vehicule> getByMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }
    public List<Vehicule> getByCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }
    public List<Vehicule> getDisponibles() {
        return vehiculeRepository.findByStatut(StatutVehicule.DISPONIBLE);
    }


    private final EquipementRepository equipementRepository;

    @Transactional
    @Override
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).get();
        Equipement equipement = equipementRepository.findById(idEquipement).get();
        vehicule.getEquipements().add(equipement);   // côté parent
        return vehiculeRepository.save(vehicule);
    }

    @Transactional
    @Override
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).get();
        Equipement equipement = equipementRepository.findById(idEquipement).get();
        vehicule.getEquipements().remove(equipement);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public List<Vehicule> retournerVehiculeParMarque(String m) {
        return vehiculeRepository.findByMarque(m);
    }

    @Scheduled(fixedRate = 60000, initialDelay = 5000)
    public void actualiserEtatVehicule() {
        List<Vehicule> vehicules = vehiculeRepository.findAll();
        System.out.println("Actualisation des vehicules");

        throw new RuntimeException("Test de l'aspect d'exception");
    }


    /*@Scheduled(initialDelay = 5000, fixedRate = 60000)
    public void actualiserEtatVehicules() {
        List<Vehicule> vehicules = vehiculeRepository.findAll();
        log.info("Nombre total de véhicules : " + vehicules.size());
        log.info("Date d'actualisation : " + new Date());
    }*/

    @Scheduled(cron = "0 0 9 * * MON")
    public void genererRapportVehicules() {
        List<Vehicule> vehicules = vehiculeRepository.findAll();
        int total = vehicules.size();

        log.info("===== Rapport des véhicules =====");
        log.info("Nombre total de véhicules : " + total);
        log.info("Date de génération : " + new Date());
    }

    @Override
    public List<Vehicule> searchByMarque(String marque) {
        return vehiculeRepository.findByMarqueContainingIgnoreCase(marque);
    }
    @Override
    public List<Vehicule> searchByModeleDebut(String modele) {
        return vehiculeRepository.findByModeleStartingWithIgnoreCase(modele);
    }

    @Override
    public List<Vehicule> getTarifSuperieur(Double tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThan(tarif);
    }
    @Override
    public List<Vehicule> getTarifInferieur(Double tarif) {
        return vehiculeRepository.findByTarifJournalierLessThan(tarif);
    }
    @Override
    public List<Vehicule> getTarifSuperieurOuEgal(Double tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqual(tarif);
    }


    @Override
    public List<Vehicule> getByMarqueDisponible(String marque) {
        return vehiculeRepository.findByMarqueAndStatut(marque, StatutVehicule.DISPONIBLE);
    }
    @Override
    public List<Vehicule> getSuvOuBerline() {
        return vehiculeRepository.findByCategorieOrCategorie(CategorieVehicule.SUV, CategorieVehicule.BERLINE);
    }
    @Override
    public List<Vehicule> getByMarqueTarifInferieur100(String marque) {
        return vehiculeRepository.findByMarqueAndTarifJournalierLessThan(marque, 100.0);
    }

    @Override
    public List<Vehicule> getDisponiblesParTarifCroissant() {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }
    @Override
    public List<Vehicule> getParTarifDecroissant() {
        return vehiculeRepository.findAllByOrderByTarifJournalierDesc();
    }

    @Override
    public List<Vehicule> getVehiculesByAgence(Long idAgence) {
        return vehiculeRepository.getVehiculesByAgence(idAgence);
    }

    @Override
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeRepository.countVehiculesByAgence();
    }

}
