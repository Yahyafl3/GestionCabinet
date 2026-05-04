package com.GestionCabinet.GC.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScanCINDTO {
    private Long id;
    private String image;
    private String text_Extrait;
    private Long patientId;
}