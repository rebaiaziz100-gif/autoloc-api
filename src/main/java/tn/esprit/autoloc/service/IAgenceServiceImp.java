package tn.esprit.autoloc.service;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
//import org.springframework.beans.factory.annotation.Autowired;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
@AllArgsConstructor
@Slf4j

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

    public List<Agence> getByVille(String ville) {
        return agenceRepository.findByVille(ville);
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

    /*@Scheduled(fixedDelay = 2, timeUnit = TimeUnit.MINUTES)
    public void suivreNombreAgences() {
        List<Agence> agences = agenceRepository.findAll();
        log.info("Nombre total d'agences : " + agences.size());
        log.info("Date de vérification : " + new Date());
    }*/


    @Override
    public List<Agence> searchByNomFin(String nom) {
        return agenceRepository.findByNomEndingWithIgnoreCase(nom);
    }
}
