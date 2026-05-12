package com.GestionCabinet.GC.Service.Implementation;

import com.GestionCabinet.GC.Repository.FactureRepository;
import com.GestionCabinet.GC.Repository.ConsultationRepository;
import com.GestionCabinet.GC.Service.Traitement.FactureService;
import com.GestionCabinet.GC.dto.FactureDTO;
import com.GestionCabinet.GC.entities.Consultation;
import com.GestionCabinet.GC.entities.Facture;
import com.GestionCabinet.GC.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class FactureServiceImpl implements FactureService {

    private final FactureRepository factureRepository;
    private final ConsultationRepository consultationRepository;



    @Override
    public Facture createFacture(FactureDTO dto) {
        Facture facture = mapToEntity(dto);
        return factureRepository.save(facture);
    }



    @Override
    public FactureDTO getFactureById(Long id) {
        Facture facture = factureRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Facture introuvable avec l'id : " + id));
        return mapToDTO(facture);
    }

    @Override
    public List<FactureDTO> getAllFactures() {
        return factureRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public FactureDTO getFactureByConsultation(Long consultationId) {
        Facture facture = factureRepository.findByConsultationId(consultationId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Facture introuvable pour la consultation id : " + consultationId));
        return mapToDTO(facture);
    }



    @Override
    public FactureDTO updateStatut(Long id, String statut) {
        Facture facture = factureRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Facture introuvable avec l'id : " + id));
        facture.setStatut(statut);
        return mapToDTO(factureRepository.save(facture));
    }



    @Override
    @org.springframework.transaction.annotation.Transactional
    public void deleteFactureById(Long id) {
        Facture facture = factureRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Facture introuvable"));
        if (facture.getConsultation() != null) {
            facture.getConsultation().setFacture(null);
            consultationRepository.save(facture.getConsultation());
            facture.setConsultation(null);
        }
        factureRepository.delete(facture);
    }



    private FactureDTO mapToDTO(Facture facture) {
        FactureDTO dto = new FactureDTO();
        dto.setId(facture.getId());
        dto.setMontant(facture.getMontant());
        dto.setDate(facture.getDate());
        dto.setStatut(facture.getStatut());
        if (facture.getConsultation() != null) {
            dto.setConsultationId(facture.getConsultation().getId());
        }
        return dto;
    }

    private Facture mapToEntity(FactureDTO dto) {
        Facture facture = new Facture();
        facture.setMontant(dto.getMontant());
        facture.setDate(dto.getDate());
        facture.setStatut(dto.getStatut());

        if (dto.getConsultationId() != null) {
            Consultation consultation = consultationRepository.findById(dto.getConsultationId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Consultation introuvable avec l'id : " + dto.getConsultationId()));
            facture.setConsultation(consultation);
        }
        return facture;
    }
}