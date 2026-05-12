package com.GestionCabinet.GC.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FactureDTO {
    private Long id;
    private float montant;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;
    
    private String statut;
    private Long consultationId;
}