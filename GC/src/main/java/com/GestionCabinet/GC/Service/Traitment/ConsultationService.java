package com.GestionCabinet.GC.Service.Traitment;

import com.GestionCabinet.GC.dto.ConsultationDTO;

import java.util.List;

public interface ConsultationService {
        ConsultationDTO createConsultation(ConsultationDTO dto);
        ConsultationDTO getConsultationById(Long id);
        List<ConsultationDTO> getConsultationsByPatient(Long patientId);
        ConsultationDTO updateConsultation(Long id, ConsultationDTO dto);
        void deleteConsultation(Long id);
    }

