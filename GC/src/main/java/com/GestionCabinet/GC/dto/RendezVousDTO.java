package com.GestionCabinet.GC.dto;

import com.GestionCabinet.GC.enumration.StatutRendezvous;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class RendezVousDTO {
    private Long id;
    private LocalDate date;
    private LocalTime heure;
    private StatutRendezvous statut;
    private String motif;
    private Long patientId;
    private String patientNom;
    private Long assistanteId;
    private String assistanteNom;
}