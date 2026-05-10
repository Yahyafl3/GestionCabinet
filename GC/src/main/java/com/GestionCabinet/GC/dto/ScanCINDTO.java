package com.GestionCabinet.GC.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScanCINDTO {
    private Long id;
    private String image;
    private String texteExtrait;
    private Long patientId;
    private String patientNom;
    private String patientPrenom;
    private String patientCin;
}
