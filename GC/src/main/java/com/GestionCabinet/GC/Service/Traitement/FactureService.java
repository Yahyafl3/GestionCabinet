package com.GestionCabinet.GC.Service.Traitement;

import com.GestionCabinet.GC.dto.FactureDTO;
import com.GestionCabinet.GC.entities.Facture;

import java.util.List;

public interface FactureService {
    Facture createFacture(FactureDTO dto) ;
    FactureDTO getFactureById(Long id);
    FactureDTO getFactureByConsultation(Long consultationId);
    FactureDTO updateStatut(Long id, String statut);
    List<FactureDTO> getAllFactures();
    void deleteFactureById(Long id);
}
