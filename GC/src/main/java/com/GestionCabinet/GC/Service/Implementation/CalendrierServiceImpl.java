package com.GestionCabinet.GC.Service.Implementation;

import com.GestionCabinet.GC.Repository.CalendrierRepository;
import com.GestionCabinet.GC.Service.Traitement.CalendrierService;
import com.GestionCabinet.GC.dto.CalendrierDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CalendrierServiceImpl implements CalendrierService {

    private CalendrierRepository calendrierRepository;


    @Override
    public CalendrierDTO createCreneau(CalendrierDTO dto) {
        return null;
    }

    @Override
    public List<CalendrierDTO> getCreneauxByDentiste(Long dentisteId) {
        return List.of();
    }

    @Override
    public List<CalendrierDTO> getCreneauxByAssistante(Long assistanteId) {
        return List.of();
    }

    @Override
    public void deleteCreneau(Long id) {

    }
}
