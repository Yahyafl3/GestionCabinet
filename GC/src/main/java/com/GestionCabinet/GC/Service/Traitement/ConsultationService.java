package com.GestionCabinet.GC.Service.Traitement;

import com.GestionCabinet.GC.dto.ConsultationDTO;
import com.GestionCabinet.GC.entities.Consultation;
import org.springframework.stereotype.Service;

import java.util.List;


public interface ConsultationService {
    Consultation createConsultation(ConsultationDTO dto) ;
    ConsultationDTO getConsultationById(Long id) ;
    List<ConsultationDTO> getConsultationsByPatient(Long patientId) ;
    ConsultationDTO updateConsultation(Long id, ConsultationDTO dto) ;
    void deleteConsultation(Long id) ;
    List<ConsultationDTO> getAllConsultations();
}
