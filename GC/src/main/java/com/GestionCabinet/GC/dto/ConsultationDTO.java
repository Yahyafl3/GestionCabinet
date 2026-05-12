package com.GestionCabinet.GC.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor

public class ConsultationDTO {
    private Long id;
    private LocalDate date;
    private String diagnostic;
    private String traitment;
    private String notes;
    private Long patientId;
    private String patientNom;
    private Long dentisteId;
    private String dentisteNom;
    private Long prescriptionId;
    private Long factureId;
}