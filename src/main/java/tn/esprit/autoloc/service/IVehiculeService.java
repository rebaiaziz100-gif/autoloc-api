package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;

public interface IVehiculeService {
    Vehicule ajouterVehicule(Vehicule Vehicule);
    Vehicule modifierVehicule(Vehicule Vehicule);
    List<Vehicule> afficherToutesVehicule();
    Vehicule afficherVehiculeById(Long id);

    void supprimerVehicule(Long id);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    public List<Vehicule> retournerVehiculeParMarque(String m);

    public List<Vehicule> getByCategorie(CategorieVehicule categorie);
    public List<Vehicule> getDisponibles();

    List<Vehicule> searchByMarque(String marque);
    List<Vehicule> searchByModeleDebut(String modele);

    List<Vehicule> getTarifSuperieur(Double tarif);
    List<Vehicule> getTarifInferieur(Double tarif);
    List<Vehicule> getTarifSuperieurOuEgal(Double tarif);

    List<Vehicule> getByMarqueDisponible(String marque);
    List<Vehicule> getSuvOuBerline();
    List<Vehicule> getByMarqueTarifInferieur100(String marque);

    List<Vehicule> getDisponiblesParTarifCroissant();
    List<Vehicule> getParTarifDecroissant();

    List<Vehicule> getVehiculesByAgence(Long idAgence);
    List<Object[]> countVehiculesByAgence();

}
