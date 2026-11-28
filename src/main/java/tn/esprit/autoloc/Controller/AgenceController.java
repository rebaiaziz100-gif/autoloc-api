package tn.esprit.autoloc.Controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.service.IAgenceService;

import java.util.List;


@RestController
@AllArgsConstructor
@RequestMapping("/agences")


public class AgenceController {
    private final IAgenceService agenceService;
    @GetMapping("/afficherToutesAgence")
    public List<Agence> getAllAgences(){
        return agenceService.afficherToutesAgence();
    }


    @GetMapping("/afficherAgenceById/{id}")
    public Agence getAgenceById(@PathVariable Long id){
         return agenceService.afficherAgenceById(id);
    }

    @PostMapping("/ajouterAgence")
    public Agence ajouterAgence(@RequestBody Agence agence){
        return agenceService.ajouterAgence(agence);
    }

    @PutMapping("/modifierAgence")
    public Agence modiferAgence(@RequestBody Agence agence){
        return agenceService.modifierAgence(agence);
    }


    @DeleteMapping("/supprimerAgence/{idAgence}")
    public void supprimerAgence(@PathVariable Long idAgence){
        agenceService.supprimerAgence(idAgence);
    }

    @PostMapping("/ajouterAgenceEtAffecterVehicules")
    public Agence ajouterAgenceEtAffecterVehicules(@RequestBody Agence agence) {
        return agenceService.ajouterAgenceEtAffecterVehicules(agence);
    }

    @GetMapping("/ville/{ville}")
    public List<Agence> ByVille(@PathVariable String ville) {
        return agenceService.getByVille(ville);
    }

    @GetMapping("/nom-termine/{nom}")
    public List<Agence> nomTermine(@PathVariable String nom) {
        return agenceService.searchByNomFin(nom);
    }

}
