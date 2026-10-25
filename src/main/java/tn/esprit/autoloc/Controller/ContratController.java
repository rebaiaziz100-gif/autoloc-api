package tn.esprit.autoloc.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.service.IContratService;

import java.util.List;


@RestController
@AllArgsConstructor
@RequestMapping("/Contrats")
@Tag(name = "Contrats", description = "Gestion des contrats")


public class ContratController {
    private final IContratService ContratService;
    @GetMapping("/afficherToutesContrat")
    @Operation(summary = "Afficher toutes Contrats")
    public List<Contrat> getAllContrats(){
        return ContratService.afficherToutesContrat();
    }


    @GetMapping("/afficherContratById/{id}")
    @Operation(summary = "Trouver un contrat par ID")
    public Contrat getContratById(@PathVariable Long id){
        return ContratService.afficherContratById(id);
    }

    @PostMapping("/ajouterContrat")
    @Operation(summary = "ajouter Contrat")
    public Contrat ajouterContrat(@RequestBody Contrat Contrat){
        return ContratService.ajouterContrat(Contrat);
    }

    @PutMapping("/modifierContrat")
    @Operation(summary = "Modifier contrat")
    public Contrat modiferContrat(@RequestBody Contrat Contrat){
        return ContratService.modifierContrat(Contrat);
    }


    @DeleteMapping("/supprimerContrat/{idContrat}")
    @Operation(summary = "Supprimer Contrat")
    public void supprimerContrat(@PathVariable Long idContrat){
        ContratService.supprimerContrat(idContrat);
    }


}
