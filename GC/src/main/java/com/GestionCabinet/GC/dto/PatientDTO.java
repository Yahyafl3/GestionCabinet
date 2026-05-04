package com.GestionCabinet.GC.dto;

import lombok.Data;
import java.util.Date;

@Data
public class PatientDTO {

    private Long id;
    private String nom;
    private String prenom;
    private String cin;
    private String email;
    private Date dateNaissance;
    private Long dossierMedicaleId;
}