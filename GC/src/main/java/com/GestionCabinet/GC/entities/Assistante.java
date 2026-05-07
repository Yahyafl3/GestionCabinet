package com.GestionCabinet.GC.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@DiscriminatorValue("Assistante")
@Data
@EqualsAndHashCode(callSuper=false)
public class Assistante extends User{

    @Column(nullable = true)
    private String nom;
    
    @Column(nullable = true)
    private String prenom;
    
    @Column(nullable = true)
    private String telephone;

    @OneToMany(mappedBy = "assistante", cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = false)
    private List<RendezVous> rendezVous = new ArrayList<>();

    @OneToOne(optional = true)
    @JoinColumn(name = "calendrier_id", nullable = true)
    private Calendrier calendrier;
}
