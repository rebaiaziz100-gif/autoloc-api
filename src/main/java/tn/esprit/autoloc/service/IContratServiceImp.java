package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.repository.ContratRepository;

import java.util.List;

@Service
@AllArgsConstructor

public class IContratServiceImp implements IContratService {
    //@Autowired
    //private ContratRepository ContratRepository

    private final ContratRepository ContratRepository;

    @Override
    public Contrat ajouterContrat(Contrat Contrat) {
        return ContratRepository.save(Contrat);
    }

    @Override
    public Contrat modifierContrat(Contrat Contrat) {
        return ContratRepository.save(Contrat);
    }

    @Override
    public List<Contrat> afficherToutesContrat() {
        return ContratRepository.findAll();
    }

    @Override
    public Contrat afficherContratById(Long id) {
        return ContratRepository.findById(id).orElse(null);
    }

    @Override
    public void supprimerContrat(Long id) {
        ContratRepository.deleteById(id);

    }
}

