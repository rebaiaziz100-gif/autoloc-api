package tn.esprit.autoloc.Controller;

import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ReservationResponseDTO;
import tn.esprit.autoloc.service.IReservationService;

import java.time.LocalDate;
import java.util.List;


@RestController
@AllArgsConstructor
@RequestMapping("/Reservations")


public class ReservationController {
    private final IReservationService ReservationService;
    @GetMapping("/afficherToutesReservation")
    public List<Reservation> getAllReservations(){
        return ReservationService.afficherToutesReservation();
    }


    @GetMapping("/afficherReservationById/{id}")
    public Reservation getReservationById(@PathVariable Long id){
        return ReservationService.afficherReservationById(id);
    }

    @PostMapping("/ajouterReservation")
    public Reservation ajouterReservation(@RequestBody Reservation Reservation){
        return ReservationService.ajouterReservation(Reservation);
    }

    @PutMapping("/modifierReservation")
    public Reservation modiferReservation(@RequestBody Reservation Reservation){
        return ReservationService.modifierReservation(Reservation);
    }


    @DeleteMapping("/supprimerReservation/{idReservation}")
    public void supprimerReservation(@PathVariable Long idReservation){
        ReservationService.supprimerReservation(idReservation);
    }


    @GetMapping("/debut-apres")
    public List<Reservation> debutApres(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ReservationService.getDebutApres(date);
    }

    @GetMapping("/fin-avant")
    public List<Reservation> finAvant(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ReservationService.getFinAvant(date);
    }

    @GetMapping("/client/{idClient}")
    public List<Reservation> getReservationsByClient(@PathVariable Long idClient) {
        return ReservationService.getReservationsByClient(idClient);
    }

    @GetMapping("/count-by-client")
    public List<Object[]> countReservationsByClient() {
        return ReservationService.countReservationsByClient();
    }

    @GetMapping("/AllreservationsDTO")
    public List<ReservationResponseDTO> getAllReservationsDto() {
        return ReservationService.getAllReservationsDto();
    }

    @GetMapping("/GetReservationsByClient/client/{idClient}")
    public List<ReservationResponseDTO> getReservationsDtoByClient(@PathVariable Long idClient) {
        return ReservationService.getReservationsDtoByClient(idClient);
    }


}
