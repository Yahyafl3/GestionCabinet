package com.GestionCabinet.GC.entities;
import java.time.LocalDate;
import java.time.LocalTime;

import com.GestionCabinet.GC.enumration.StatutRendezvous;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RendezVous {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate date;
    private LocalTime heure;
    @Enumerated(EnumType.STRING)
    @jakarta.persistence.Column(length = 20)
    private StatutRendezvous statut;
    private String motif;

    @ManyToOne
    @JoinColumn(name = "assistante_id")
    @JsonIgnoreProperties({"rendezVous", "calendrier", "password", "authorities"})
    private Assistante assistante;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    @JsonIgnoreProperties({"rendezVous", "consultation", "scanCIN", "dossierMedicale", "password", "authorities"})
    private Patient patient;
}
