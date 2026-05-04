package com.GestionCabinet.GC.Service.Implementation;

import com.GestionCabinet.GC.Repository.FactureRepository;
import com.GestionCabinet.GC.Service.Traitement.FactureService;
import com.GestionCabinet.GC.dto.FactureDTO;
import com.GestionCabinet.GC.entities.Facture;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class FactureServiceImpl implements FactureService {

    private final FactureRepository factureRepository;

    @Override
    public Facture createFacture(FactureDTO dto) {
        return null;
    }

    @Override
    public FactureDTO getFactureById(Long id) {
        return null;
    }

    @Override
    public FactureDTO getFactureByConsultation(Long consultationId) {
        return null;
    }

    @Override
    public FactureDTO updateStatut(Long id, String statut) {
        return null;
    }

    @Override
    public List<FactureDTO> getAllFactures() {
        return List.of();
    }

    @Override
    public void deleteFactureById(Long id) {

    }
}
