package tn.esprit.autoloc.Controller;

import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.service.IMaintenanceService;

import java.time.LocalDate;
import java.util.List;


@RestController
@AllArgsConstructor
@RequestMapping("/Maintenances")


public class MaintenanceController {
    private final IMaintenanceService MaintenanceService;
    @GetMapping("/afficherToutesMaintenance")
    public List<Maintenance> getAllMaintenances(){
        return MaintenanceService.afficherToutesMaintenance();
    }


    @GetMapping("/afficherMaintenanceById/{id}")
    public Maintenance getMaintenanceById(@PathVariable Long id){
        return MaintenanceService.afficherMaintenanceById(id);
    }

    @PostMapping("/ajouterMaintenance")
    public Maintenance ajouterMaintenance(@RequestBody Maintenance Maintenance){
        return MaintenanceService.ajouterMaintenance(Maintenance);
    }

    @PutMapping("/modifierMaintenance")
    public Maintenance modiferMaintenance(@RequestBody Maintenance Maintenance){
        return MaintenanceService.modifierMaintenance(Maintenance);
    }


    @DeleteMapping("/supprimerMaintenance/{idMaintenance}")
    public void supprimerMaintenance(@PathVariable Long idMaintenance){
        MaintenanceService.supprimerMaintenance(idMaintenance);
    }

    @GetMapping("/fin-entre")
    public List<Maintenance> finEntre(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return MaintenanceService.getFinEntre(debut, fin);
    }


}