package tn.esprit.autoloc.Controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;

import java.util.List;


@RestController
@AllArgsConstructor
@RequestMapping("/Vehicules")


public class VehiculeController {
    private final IVehiculeService VehiculeService;
    @GetMapping("/afficherToutesVehicule")
    public List<Vehicule> getAllVehicules(){
        return VehiculeService.afficherToutesVehicule();
    }


    @GetMapping("/afficherVehiculeById/{id}")
    public Vehicule getVehiculeById(@PathVariable Long id){
        return VehiculeService.afficherVehiculeById(id);
    }

    @PostMapping("/ajouterVehicule")
    public Vehicule ajouterVehicule(@RequestBody Vehicule Vehicule){
        return VehiculeService.ajouterVehicule(Vehicule);
    }

    @PutMapping("/modifierVehicule")
    public Vehicule modiferVehicule(@RequestBody Vehicule Vehicule){
        return VehiculeService.modifierVehicule(Vehicule);
    }


    @DeleteMapping("/supprimerVehicule/{idVehicule}")
    public void supprimerVehicule(@PathVariable Long idVehicule){
        VehiculeService.supprimerVehicule(idVehicule);
    }

    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return VehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return VehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }


    @GetMapping("/afficherparMarque/{b}")
    public List<Vehicule> afficherVehiculesMarques(@PathVariable String b){
        return VehiculeService.retournerVehiculeParMarque(b);
    }

    @GetMapping("/marque/{marque}")
    public List<Vehicule> byMarque(@PathVariable String marque) {
        return VehiculeService.retournerVehiculeParMarque(marque);
    }

    @GetMapping("/categorie/{categorie}")
    public List<Vehicule> byCategorie(@PathVariable CategorieVehicule categorie) {
        return VehiculeService.getByCategorie(categorie);
    }

    @GetMapping("/disponibles")
    public List<Vehicule> disponibles() {
        return VehiculeService.getDisponibles();
    }

    @GetMapping("/marque-contient/{marque}")
    public List<Vehicule> marqueContient(@PathVariable String marque) {
        return VehiculeService.searchByMarque(marque);
    }

    @GetMapping("/modele-commence/{modele}")
    public List<Vehicule> modeleCommence(@PathVariable String modele) {
        return VehiculeService.searchByModeleDebut(modele);
    }

    @GetMapping("/tarif-superieur/{tarif}")
    public List<Vehicule> tarifSup(@PathVariable Double tarif) {
        return VehiculeService.getTarifSuperieur(tarif);
    }

    @GetMapping("/tarif-inferieur/{tarif}")
    public List<Vehicule> tarifInf(@PathVariable Double tarif) {
        return VehiculeService.getTarifInferieur(tarif);
    }

    @GetMapping("/tarif-superieur-egal/{tarif}")
    public List<Vehicule> tarifSupEgal(@PathVariable Double tarif) {
        return VehiculeService.getTarifSuperieurOuEgal(tarif);
    }


    @GetMapping("/marque-disponible/{marque}")
    public List<Vehicule> marqueDisponible(@PathVariable String marque) {
        return VehiculeService.getByMarqueDisponible(marque);
    }

    @GetMapping("/suv-ou-berline")
    public List<Vehicule> suvOuBerline() {
        return VehiculeService.getSuvOuBerline();
    }

    @GetMapping("/marque-tarif-inf-100/{marque}")
    public List<Vehicule> marqueTarifInf100(@PathVariable String marque) {
        return VehiculeService.getByMarqueTarifInferieur100(marque);
    }


    @GetMapping("/disponibles-tarif-croissant")
    public List<Vehicule> disponiblesTarifCroissant() {
        return VehiculeService.getDisponiblesParTarifCroissant();
    }

    @GetMapping("/tarif-decroissant")
    public List<Vehicule> tarifDecroissant() {
        return VehiculeService.getParTarifDecroissant();
    }

    @GetMapping("/agence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return VehiculeService.getVehiculesByAgence(idAgence);
    }

    @GetMapping("/count-by-agence")
    public List<Object[]> countVehiculesByAgence() {
        return VehiculeService.countVehiculesByAgence();
    }


}
