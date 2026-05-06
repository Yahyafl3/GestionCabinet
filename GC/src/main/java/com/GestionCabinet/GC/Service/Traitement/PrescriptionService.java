package com.GestionCabinet.GC.Service.Traitement;

import com.GestionCabinet.GC.dto.PrescriptionDTO;

import java.util.List;

public interface PrescriptionService {

    PrescriptionDTO createPrescription(PrescriptionDTO dto) ;
    PrescriptionDTO getPrescriptionById(Long id);
    PrescriptionDTO getPrescriptionByConsultation(Long consultationId);
    PrescriptionDTO updatePrescription(Long id, PrescriptionDTO dto);
    void deletePrescription(Long id);
    List<PrescriptionDTO> getAllPrescriptions();


}
