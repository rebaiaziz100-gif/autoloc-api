package tn.esprit.autoloc.service;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.util.List;

@Service
@AllArgsConstructor

public class IAgenceServiceImp implements IAgenceService {
    //@Autowired
    //private AgenceRepository agenceRepository

    private final AgenceRepository agenceRepository;

    @Override
    public Agence ajouterAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence modifierAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public List<Agence> afficherToutesAgence() {
        return agenceRepository.findAll();
    }

    @Override
    public Agence afficherAgenceById(Long id) {
        return agenceRepository.findById(id).orElse(null);
    }

    @Override
    public void supprimerAgence(Long id) {
        agenceRepository.deleteById(id);

    }
    private final VehiculeRepository vehiculeRepository;

    @Transactional
    @Override
    public Agence ajouterAgenceEtAffecterVehicules(Agence agence) {
        List<Vehicule> vehicules = agence.getVehicule();
        agence.setVehicule(null);
        Agence agenceSaved = agenceRepository.save(agence);

        for (Vehicule v : vehicules) {
            v.setAgence(agenceSaved);
            vehiculeRepository.save(v);
        }
        agenceSaved.setVehicule(vehicules);
        return agenceSaved;
    }
}
