package com.GestionCabinet.GC.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PatientDTO {

    private Long id;
    private String nom;
    private String prenom;
    private String cin;
    private String telephone;
    private String email;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date dateNaissance;

    private Long dossierMedicaleId;
}