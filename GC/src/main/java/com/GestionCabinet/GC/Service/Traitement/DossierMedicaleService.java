package com.GestionCabinet.GC.Service.Traitement;

import com.GestionCabinet.GC.dto.DossierMedicaleDTO;
import java.util.List;

public interface DossierMedicaleService {
    DossierMedicaleDTO createOrUpdate(DossierMedicaleDTO dto);
    DossierMedicaleDTO getByPatientId(Long patientId);
    DossierMedicaleDTO getById(Long id);
    List<DossierMedicaleDTO> getAll();
    void delete(Long id);
}
