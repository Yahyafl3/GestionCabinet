package com.GestionCabinet.GC.dto;

import com.GestionCabinet.GC.enumration.StatutRendezvous;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RendezVousDTO {
    private Long id;
    private LocalDate date;
    private LocalTime heure;
    private StatutRendezvous statut;
    private String motif;
    private Long assistanteId;
    private Long patientId;
}