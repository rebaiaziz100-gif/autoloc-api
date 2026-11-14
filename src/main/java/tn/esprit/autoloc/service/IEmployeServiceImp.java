package tn.esprit.autoloc.service;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.EmployeRepository;

import java.util.List;

@Service
@AllArgsConstructor

public class IEmployeServiceImp implements IEmployeService {


    private final EmployeRepository EmployeRepository;
    private final AgenceRepository AgenceRepository;

    @Override
    public Employe ajouterEmploye(Employe Employe) {
        return EmployeRepository.save(Employe);
    }

    @Override
    public Employe modifierEmploye(Employe Employe) {
        return EmployeRepository.save(Employe);
    }

    @Override
    public List<Employe> afficherToutesEmploye() {
        return EmployeRepository.findAll();
    }

    @Override
    public Employe afficherEmployeById(Long id) {
        return EmployeRepository.findById(id).orElse(null);
    }

    @Override
    public void supprimerEmploye(Long id) {
        EmployeRepository.deleteById(id);

    }
    @Transactional
    @Override
    public Employe desaffecterEmploye(Long idEmploye) {
        Employe employe = EmployeRepository.findById(idEmploye).get();
        employe.setAgence(null);
        return EmployeRepository.save(employe);
    }

    @Transactional
    @Override
    public Employe affecterEmploye(Long idEmploye, Long idAgence) {
        Agence agence = AgenceRepository.findById(idAgence).get();
        Employe employe = EmployeRepository.findById(idEmploye).get();
        employe.setAgence(agence);
        return EmployeRepository.save(employe);
    }
}
