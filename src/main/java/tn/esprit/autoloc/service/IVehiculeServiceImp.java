package tn.esprit.autoloc.service;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.EquipementRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.util.List;

@Service
@AllArgsConstructor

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
}
