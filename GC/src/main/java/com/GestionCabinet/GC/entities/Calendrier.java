package com.GestionCabinet.GC.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@NoArgsConstructor
@Data
@AllArgsConstructor
public class Calendrier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate date;
    private LocalTime heureDebut;
    private LocalTime heureFin;
    private String type;

    @OneToOne(mappedBy = "calendrier")
    private Dentiste dentiste;


    @OneToOne(mappedBy = "calendrier")
    private Assistante assistante;
}