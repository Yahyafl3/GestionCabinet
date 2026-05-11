package com.GestionCabinet.GC.entities;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Consultation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private String diagnostic;
    private String traitment;
    private String notes;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    @JsonIgnoreProperties({"consultations", "rendezVous", "scanCIN", "dossierMedicale", "password", "authorities"})
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "dentiste_id")
    @JsonIgnoreProperties({"consultations", "calendrier", "password", "authorities"})
    private Dentiste dentiste;

    @JsonIgnore
    @OneToOne(mappedBy = "consultation", cascade = CascadeType.ALL)
    private Prescription prescription;

    @JsonIgnore
    @OneToOne(mappedBy = "consultation", cascade = CascadeType.ALL)
    private Facture facture;
}