package com.GestionCabinet.GC.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class ConsultationDTO {

    private Long id;
    private LocalDate date;
    private String diagnostic;
    private String traitment;
    private String notes;
    private Long patientId;
    private Long dentisteId;
    private Long prescriptionId;
    private Long factureId;
}