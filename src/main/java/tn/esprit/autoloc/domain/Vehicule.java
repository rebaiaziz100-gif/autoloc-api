package tn.esprit.autoloc.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Vehicule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idVehicule;
    String immatriculation;
    String marque;
    String modele;
    @Enumerated(EnumType.STRING)
    CategorieVehicule categorie;
    BigDecimal tarifJournalier;
    @Enumerated(EnumType.STRING)
    StatutVehicule statut;
    @ManyToMany(fetch = FetchType.EAGER)
    List<Equipement> equipements = new ArrayList<>();
    @OneToMany(mappedBy = "vehicule")
            @JsonIgnore
    List<Reservation> reservations = new ArrayList<>();
    @OneToMany(mappedBy = "vehicule")
            @JsonIgnore
    List<Maintenance> maintenances = new ArrayList<>();
    @ManyToOne
    Agence agence;



}
