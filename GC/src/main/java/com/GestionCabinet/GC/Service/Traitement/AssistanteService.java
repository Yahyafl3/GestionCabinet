package com.GestionCabinet.GC.Service.Traitement;

import com.GestionCabinet.GC.dto.AssistanteDTO;
import com.GestionCabinet.GC.entities.Assistante;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface AssistanteService {
    Assistante createAssistante(AssistanteDTO dto) ;
    AssistanteDTO getAssistanteById(Long id) ;
    List<AssistanteDTO> getAllAssistantes() ;
    AssistanteDTO updateAssistante(Long id, AssistanteDTO dto) ;
    void deleteAssistante(Long id) ;
}
