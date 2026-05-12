package com.GestionCabinet.GC.Service.Implementation;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.GestionCabinet.GC.Repository.ConsultationRepository;
import com.GestionCabinet.GC.Repository.DentisteRrepository;
import com.GestionCabinet.GC.Repository.PatientRepository;
import com.GestionCabinet.GC.Service.Traitement.ConsultationService;
import com.GestionCabinet.GC.dto.ConsultationDTO;
import com.GestionCabinet.GC.entities.Consultation;
import com.GestionCabinet.GC.entities.Dentiste;
import com.GestionCabinet.GC.entities.Patient;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class ConsultationServiceImpl implements ConsultationService {

    private final ConsultationRepository consultationRepository;
    private final PatientRepository patientRepository;
    private final DentisteRrepository dentisteRepository;

    @Override
    public List<ConsultationDTO> getAllConsultations() {
        return consultationRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    @Override
    public Consultation createConsultation(ConsultationDTO dto) {

        Consultation consultation = new Consultation();
        consultation.setDate(dto.getDate());
        consultation.setDiagnostic(dto.getDiagnostic());
        consultation.setTraitment(dto.getTraitment());
        consultation.setNotes(dto.getNotes());

        if (dto.getPatientId() != null) {
            Patient patient = patientRepository.findById(dto.getPatientId())
                    .orElseThrow(() -> new RuntimeException("Patient non trouvé : " + dto.getPatientId()));
            consultation.setPatient(patient);
        }

        if (dto.getDentisteId() != null) {
            Dentiste dentiste = dentisteRepository.findById(dto.getDentisteId())
                    .orElseThrow(() -> new RuntimeException("Dentiste non trouvé : " + dto.getDentisteId()));
            consultation.setDentiste(dentiste);
        }

        return consultationRepository.save(consultation);
    }


    @Override
    public ConsultationDTO getConsultationById(Long id) {
        Consultation consultation = consultationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consultation non trouvée : " + id));
        return toDTO(consultation);
    }


    @Override
    public List<ConsultationDTO> getConsultationsByPatient(Long patientId) {

        // ✅ Vérifier si le patient existe
        patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient non trouvé : " + patientId));

        return consultationRepository.findByPatientId(patientId)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }


    @Override
    public ConsultationDTO updateConsultation(Long id, ConsultationDTO dto) {

        Consultation consultation = consultationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consultation non trouvée : " + id));

        consultation.setDate(dto.getDate());
        consultation.setDiagnostic(dto.getDiagnostic());
        consultation.setTraitment(dto.getTraitment());
        consultation.setNotes(dto.getNotes());

        if (dto.getPatientId() != null) {
            Patient patient = patientRepository.findById(dto.getPatientId())
                    .orElseThrow(() -> new RuntimeException("Patient non trouvé : " + dto.getPatientId()));
            consultation.setPatient(patient);
        }

        if (dto.getDentisteId() != null) {
            Dentiste dentiste = dentisteRepository.findById(dto.getDentisteId())
                    .orElseThrow(() -> new RuntimeException("Dentiste non trouvé : " + dto.getDentisteId()));
            consultation.setDentiste(dentiste);
        }

        return toDTO(consultationRepository.save(consultation));
    }

    @Override
    public void deleteConsultation(Long id) {
        Consultation consultation = consultationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consultation non trouvée : " + id));
        consultationRepository.delete(consultation);
    }

    private ConsultationDTO toDTO(Consultation c) {
        ConsultationDTO dto = new ConsultationDTO();
        dto.setId(c.getId());
        dto.setDate(c.getDate());
        dto.setDiagnostic(c.getDiagnostic());
        dto.setTraitment(c.getTraitment());
        dto.setNotes(c.getNotes());
        if (c.getPatient()  != null) {
            dto.setPatientId(c.getPatient().getId());
            dto.setPatientNom(c.getPatient().getNom() + " " + c.getPatient().getPrenom());
        }
        if (c.getDentiste() != null) {
            dto.setDentisteId(c.getDentiste().getId());
            dto.setDentisteNom(c.getDentiste().getNom() + " " + c.getDentiste().getPrenom());
        }
        return dto;
    }
}