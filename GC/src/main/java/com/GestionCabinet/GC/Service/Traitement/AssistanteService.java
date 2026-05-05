package com.GestionCabinet.GC.Service.Traitement;

import com.GestionCabinet.GC.dto.AssistanteDTO;
import com.GestionCabinet.GC.entities.Assistante;

import java.util.List;

public interface AssistanteService {
    Assistante createAssistante(AssistanteDTO dto) ;
    Assistante getAssistanteById(Long id) ;
    List<Assistante> getAllAssistantes() ;
    Assistante updateAssistante(Long id, AssistanteDTO dto) ;
    void deleteAssistante(Long id) ;
}
