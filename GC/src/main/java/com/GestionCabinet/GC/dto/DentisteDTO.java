package com.GestionCabinet.GC.dto;

import lombok.Data;
import java.util.List;

@Data
public class DentisteDTO {

    private Long id;
    private String nom;
    private String prenom;
    private String specialite;
    private String telephone;
    private List<Long> consultationIds;
    private Long calendrierId;
}