package com.GestionCabinet.GC.Service.Implementation;

import com.GestionCabinet.GC.Repository.AssistanteRepository;
import com.GestionCabinet.GC.Service.Traitement.AssistanteService;
import com.GestionCabinet.GC.dto.AssistanteDTO;
import com.GestionCabinet.GC.entities.Assistante;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@RequiredArgsConstructor
@Service
public class AssistanteServiceImpl implements AssistanteService {
    private final AssistanteRepository assistanteRepository;


    @Override
    public Assistante createAssistante(AssistanteDTO dto) {
        return null;
    }

    @Override
    public AssistanteDTO getAssistanteById(Long id) {
        return null;
    }

    @Override
    public List<AssistanteDTO> getAllAssistantes() {
        return List.of();
    }

    @Override
    public AssistanteDTO updateAssistante(Long id, AssistanteDTO dto) {
        return null;
    }

    @Override
    public void deleteAssistante(Long id) {

    }
}
