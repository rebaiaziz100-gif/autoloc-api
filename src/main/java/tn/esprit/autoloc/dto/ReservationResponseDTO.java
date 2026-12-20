package tn.esprit.autoloc.dto;

import lombok.*;
import tn.esprit.autoloc.domain.StatutReservation;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservationResponseDTO {
    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutReservation statut;
    private String nomClient;
    private String prenomClient;
    private String marque;
    private String modele;
    private String immatriculation;
}