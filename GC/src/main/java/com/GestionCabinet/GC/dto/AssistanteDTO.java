package com.GestionCabinet.GC.dto;

import lombok.Data;

import java.util.List;
@Data
public class AssistanteDTO {
    private Long id;
    private String nom;
    private String prenom;
    private String telephone;
    private List<Long> rendezVousIds;
    private Long calendrierId;
}
