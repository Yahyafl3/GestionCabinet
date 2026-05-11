package com.GestionCabinet.GC.entities;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@DiscriminatorValue("Patient")
@EqualsAndHashCode(callSuper=false)
public class Patient extends User {

    @Column(nullable = true)
    private String nom;

    @Column(nullable = true)
    private String prenom;

    @Column(nullable = true)
    private String cin;

    @Column(nullable = true)
    private String telephone;

    @Column(nullable = true)
    private String email;

    @Column(nullable = true)
    private Date dateNaissance;

    // Patient ↔ DossierMedical : 1:1, FK sur Patient
    @OneToOne(cascade = CascadeType.ALL, optional = true)
    @JoinColumn(name = "dossier_medical_id", nullable = true)
    private Dossier_medicale dossierMedicale;

    // Patient ↔ Consultation : 1:N, FK sur Consultation (mappedBy)
    @JsonIgnore
    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL)
    private java.util.List<Consultation> consultations = new java.util.ArrayList<>();

    // Patient ↔ RendezVous : 1:N, FK sur RendezVous (mappedBy)
    @JsonIgnore
    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL)
    private java.util.List<RendezVous> rendezVous = new java.util.ArrayList<>();

    // Patient ↔ ScanCIN : 1:0..1, FK sur ScanCIN (mappedBy)
    @JsonIgnore
    @OneToOne(mappedBy = "patient", cascade = CascadeType.ALL)
    private ScanCIN scanCIN;
}
