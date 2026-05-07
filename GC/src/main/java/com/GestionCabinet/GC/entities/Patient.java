package com.GestionCabinet.GC.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Date;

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

    @OneToOne(optional = true)
    @JoinColumn(name = "dossier_medical_id", nullable = true)
    private Dossier_medicale dossierMedicale;
}
