package com.GestionCabinet.GC.entities;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor
@DiscriminatorValue("Dentiste")
@Entity
@Data
@EqualsAndHashCode(callSuper=false)
public class Dentiste extends User {

    @Column(nullable = true)
    private String nom;
    
    @Column(nullable = true)
    private String prenom;
    
    @Column(nullable = true)
    private String specialite;
    
    @Column(nullable = true)
    private String telephone;

    // Dentiste ↔ Consultation : 1:N, FK sur Consultation
    @JsonIgnore
    @OneToMany(mappedBy = "dentiste", cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    private List<Consultation> consultations = new ArrayList<>();

    // Dentiste ↔ Calendrier : 1:1, FK sur Dentiste (propriétaire)
    @OneToOne(optional = true)
    @JoinColumn(name = "calendrier_id", nullable = true)
    private Calendrier calendrier;
}
