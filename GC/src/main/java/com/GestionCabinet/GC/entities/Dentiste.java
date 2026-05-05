package com.GestionCabinet.GC.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;


@NoArgsConstructor
@AllArgsConstructor
@DiscriminatorValue("Dentiste")
@Entity
@Data
public class Dentiste extends User {

    private String nom;
    private String prenom;
    private String specialite;
    private String telephone;


    @OneToMany(mappedBy = "dentiste", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Consultation> consultations = new ArrayList<>();

    @OneToOne
    @JoinColumn(name = "calendrier_id")
    private Calendrier  calendrier;


}
