package com.GestionCabinet.GC.Service.Implementation;

import com.GestionCabinet.GC.Repository.PrescriptionRepository;
import com.GestionCabinet.GC.Service.Traitement.PrescriptionService;
import com.GestionCabinet.GC.dto.PrescriptionDTO;
import com.GestionCabinet.GC.entities.Prescription;
import com.GestionCabinet.GC.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PrescriptionServiceImpl implements PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;



    @Override
    public PrescriptionDTO createPrescription(PrescriptionDTO dto) {
        Prescription prescription = mapToEntity(dto);
        Prescription saved = prescriptionRepository.save(prescription);
        return mapToDTO(saved);
    }
    @Override
    public List<PrescriptionDTO> getAllPrescriptions() {
        return prescriptionRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }


    @Override
    public PrescriptionDTO getPrescriptionById(Long id) {
        Prescription prescription = prescriptionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Prescription introuvable avec l'id : " + id));
        return mapToDTO(prescription);
    }

    @Override
    public PrescriptionDTO getPrescriptionByConsultation(Long consultationId) {
        Prescription prescription = prescriptionRepository.findByConsultationId(consultationId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Prescription introuvable pour la consultation id : " + consultationId));
        return mapToDTO(prescription);
    }


    @Override
    public PrescriptionDTO updatePrescription(Long id, PrescriptionDTO dto) {
        Prescription prescription = prescriptionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Prescription introuvable avec l'id : " + id));

        prescription.setMedicaments(dto.getMedicaments());
        prescription.setDosage(dto.getDosage());
        prescription.setDuree(dto.getDuree());

        return mapToDTO(prescriptionRepository.save(prescription));
    }



    @Override
    public void deletePrescription(Long id) {
        if (!prescriptionRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Prescription introuvable avec l'id : " + id);
        }
        prescriptionRepository.deleteById(id);
    }



    private PrescriptionDTO mapToDTO(Prescription prescription) {
        PrescriptionDTO dto = new PrescriptionDTO();
        dto.setId(prescription.getId());
        dto.setMedicaments(prescription.getMedicaments());
        dto.setDosage(prescription.getDosage());
        dto.setDuree(prescription.getDuree());
        return dto;
    }

    private Prescription mapToEntity(PrescriptionDTO dto) {
        Prescription prescription = new Prescription();
        prescription.setMedicaments(dto.getMedicaments());
        prescription.setDosage(dto.getDosage());
        prescription.setDuree(dto.getDuree());
        return prescription;
    }
}