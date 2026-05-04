package com.GestionCabinet.GC.Service.Implementation;

import com.GestionCabinet.GC.Repository.PrescriptionRepository;
import com.GestionCabinet.GC.Service.Traitement.PrescriptionService;
import com.GestionCabinet.GC.dto.PrescriptionDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PrescriptionServiceImpl implements PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;

    @Override
    public PrescriptionDTO createPrescription(PrescriptionDTO dto) {
        return null;
    }

    @Override
    public PrescriptionDTO getPrescriptionById(Long id) {
        return null;
    }

    @Override
    public PrescriptionDTO getPrescriptionByConsultation(Long consultationId) {
        return null;
    }

    @Override
    public PrescriptionDTO updatePrescription(Long id, PrescriptionDTO dto) {
        return null;
    }

    @Override
    public void deletePrescription(Long id) {

    }
}
