package com.GestionCabinet.GC.Service.Traitement;

import com.GestionCabinet.GC.dto.RendezVousDTO;
import com.GestionCabinet.GC.entities.RendezVous;
import com.GestionCabinet.GC.enumration.StatutRendezvous;

import java.util.List;

public interface RendezVousService {
    RendezVous createRendezVous(RendezVousDTO dto);
    RendezVousDTO  getRendezVousById(Long id) ;
    List<RendezVousDTO> getRendezVousByPatient(Long patientId) ;
    RendezVousDTO updateStatut(Long id, StatutRendezvous statut);
    void deleteRendezVous(Long id);
    RendezVousDTO updateRendezVous(Long id, RendezVousDTO dto);
    List<RendezVousDTO> getAllRendezVous();

}
