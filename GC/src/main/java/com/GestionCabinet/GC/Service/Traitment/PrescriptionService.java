package com.GestionCabinet.GC.Service.Traitment;

import com.GestionCabinet.GC.dto.PrescriptionDTO;
import com.GestionCabinet.GC.entities.Prescription;

public interface PrescriptionService {

    PrescriptionDTO createPrescription(PrescriptionDTO dto) ;
    PrescriptionDTO getPrescriptionById(Long id);
    PrescriptionDTO getPrescriptionByConsultation(Long consultationId);
    PrescriptionDTO updatePrescription(Long id, PrescriptionDTO dto);
    void deletePrescription(Long id);


}
