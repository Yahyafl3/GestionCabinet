package com.GestionCabinet.GC.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FactureDTO {
    private Long id;
    private float montant;
    private Date date;
    private String statut;
    private Long consultationId;
}