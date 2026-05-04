package com.GestionCabinet.GC.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@DiscriminatorValue("Patient")

public class Patient extends User {
    private String nom;
    private String prenom;
    private String cin;
    private String email;
    private Date dateNaissance;

    @OneToOne
    @JoinColumn(name = "dossier_medical_id")
    private Dossier_medicale dossierMedicale;

}
