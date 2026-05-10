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

    // Assistante ↔ RendezVous : 1:N, FK sur RendezVous
    @JsonIgnore
    @OneToMany(mappedBy = "assistante", cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    private List<RendezVous> rendezVous = new ArrayList<>();

    // Assistante ↔ Calendrier : 1:1, FK sur Assistante (propriétaire)
    @OneToOne(optional = true)
    @JoinColumn(name = "calendrier_id", nullable = true)
    private Calendrier calendrier;
}
