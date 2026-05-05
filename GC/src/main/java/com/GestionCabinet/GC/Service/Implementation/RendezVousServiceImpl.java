package com.GestionCabinet.GC.Service.Implementation;

import com.GestionCabinet.GC.Repository.RendezVousRepository;
import com.GestionCabinet.GC.Service.Traitement.RendezVousService;
import com.GestionCabinet.GC.dto.RendezVousDTO;
import com.GestionCabinet.GC.entities.RendezVous;
import com.GestionCabinet.GC.enumration.StatutRendezvous;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class RendezVousServiceImpl implements RendezVousService {
    private final RendezVousRepository rendezVousRepository;

    @Override
    public RendezVous createRendezVous(RendezVousDTO dto) {
        return null;
    }

    @Override
    public RendezVousDTO getRendezVousById(Long id) {
        return null;
    }

    @Override
    public List<RendezVousDTO> getRendezVousByPatient(Long patientId) {
        return List.of();
    }

    @Override
    public RendezVousDTO updateStatut(Long id, StatutRendezvous statut) {
        return null;
    }

    @Override
    public void deleteRendezVous(Long id) {

    }
}
