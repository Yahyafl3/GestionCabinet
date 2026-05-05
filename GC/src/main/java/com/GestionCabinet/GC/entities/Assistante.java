package com.GestionCabinet.GC.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@DiscriminatorValue("Assistante")
@Data
public class Assistante extends User{

    private String nom;
    private String prenom;
    private String telephone;

    @OneToMany(mappedBy = "assistante", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<RendezVous> rendezVous = new ArrayList<>();

    @OneToOne
    @JoinColumn(name = "calendrier_id")
    private Calendrier calendrier;
}
