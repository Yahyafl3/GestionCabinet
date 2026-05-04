package com.GestionCabinet.GC.Service.Traitement;

import com.GestionCabinet.GC.dto.CalendrierDTO;

import java.util.List;

public interface CalendrierService {
    CalendrierDTO createCreneau(CalendrierDTO dto) ;
    List<CalendrierDTO> getCreneauxByDentiste(Long dentisteId);
    List<CalendrierDTO> getCreneauxByAssistante(Long assistanteId);
    void deleteCreneau(Long id) ;
}
