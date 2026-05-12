package com.GestionCabinet.GC.dto;

import lombok.Data;

@Data
public class DossierMedicaleDTO {
    private Long id;
    private String antecedants;
    private String allergies;
    private String observations;
    private String nomdentiste;
    private Long patientId;
    private String patientNom;
    private String patientPrenom;
    private String patientCin;
}
