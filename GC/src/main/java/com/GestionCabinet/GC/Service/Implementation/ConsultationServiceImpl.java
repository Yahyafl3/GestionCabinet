package com.GestionCabinet.GC.Service.Implementation;

import com.GestionCabinet.GC.Repository.ConsultationRepository;
import com.GestionCabinet.GC.Service.Traitement.ConsultationService;
import com.GestionCabinet.GC.dto.ConsultationDTO;
import com.GestionCabinet.GC.entities.Consultation;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@RequiredArgsConstructor
@Service
public class ConsultationServiceImpl implements ConsultationService {
    private final ConsultationRepository consultationRepository;

    @Override
    public Consultation createConsultation(ConsultationDTO dto) {
        return null;
    }

    @Override
    public ConsultationDTO getConsultationById(Long id) {
        return null;
    }

    @Override
    public List<ConsultationDTO> getConsultationsByPatient(Long patientId) {
        return List.of();
    }

    @Override
    public ConsultationDTO updateConsultation(Long id, ConsultationDTO dto) {
        return null;
    }

    @Override
    public void deleteConsultation(Long id) {

    }
}
