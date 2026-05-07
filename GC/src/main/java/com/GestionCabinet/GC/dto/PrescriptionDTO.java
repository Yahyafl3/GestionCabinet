package com.GestionCabinet.GC.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionDTO {
    private Long id;
    private String medicaments;
    private String dosage;
    private String duree;
    private Long consultationId;
}