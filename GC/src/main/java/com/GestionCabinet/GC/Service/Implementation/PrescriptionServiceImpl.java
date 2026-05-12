package com.GestionCabinet.GC.Service.Implementation;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.GestionCabinet.GC.Repository.ConsultationRepository;
import com.GestionCabinet.GC.Repository.PrescriptionRepository;
import com.GestionCabinet.GC.Service.Traitement.PrescriptionService;
import com.GestionCabinet.GC.dto.PrescriptionDTO;
import com.GestionCabinet.GC.entities.Consultation;
import com.GestionCabinet.GC.entities.Prescription;
import com.GestionCabinet.GC.exception.ResourceNotFoundException;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class PrescriptionServiceImpl implements PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;
    private final ConsultationRepository consultationRepository;

    @Override
    public PrescriptionDTO createPrescription(PrescriptionDTO dto) {
        Prescription prescription = new Prescription();
        prescription.setMedicaments(dto.getMedicaments());
        prescription.setDosage(dto.getDosage());
        prescription.setDuree(dto.getDuree());

        if (dto.getConsultationId() != null) {
            Consultation consultation = consultationRepository.findById(dto.getConsultationId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Consultation introuvable : " + dto.getConsultationId()));
            prescription.setConsultation(consultation);
        }

        return mapToDTO(prescriptionRepository.save(prescription));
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

    private PrescriptionDTO mapToDTO(Prescription p) {
        PrescriptionDTO dto = new PrescriptionDTO();
        dto.setId(p.getId());
        dto.setMedicaments(p.getMedicaments());
        dto.setDosage(p.getDosage());
        dto.setDuree(p.getDuree());
        if (p.getConsultation() != null) dto.setConsultationId(p.getConsultation().getId());
        return dto;
    }
}