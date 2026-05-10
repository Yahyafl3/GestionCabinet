package com.GestionCabinet.GC.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Dossier_medicale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String antecedants;
    private String allergies;
    private String observations;
    private String nomdentiste;

    // Dossier ↔ Patient : 1:1, FK sur Patient (mappedBy)
    @JsonIgnore
    @OneToOne(mappedBy = "dossierMedicale")
    private Patient patient;
}
