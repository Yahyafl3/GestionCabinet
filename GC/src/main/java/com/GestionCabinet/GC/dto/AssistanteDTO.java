package com.GestionCabinet.GC.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AssistanteDTO {
    private Long id;
    private String nom;
    private String prenom;
    private String telephone;
    private List<Long> rendezVousIds;
    private Long calendrierId;

}
