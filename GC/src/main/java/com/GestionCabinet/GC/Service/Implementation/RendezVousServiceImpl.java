package com.GestionCabinet.GC.Service.Implementation;

import com.GestionCabinet.GC.Repository.AssistanteRepository;
import com.GestionCabinet.GC.Repository.PatientRepository;
import com.GestionCabinet.GC.Repository.RendezVousRepository;
import com.GestionCabinet.GC.Service.Traitement.RendezVousService;
import com.GestionCabinet.GC.dto.RendezVousDTO;
import com.GestionCabinet.GC.entities.Assistante;
import com.GestionCabinet.GC.entities.Patient;
import com.GestionCabinet.GC.entities.RendezVous;
import com.GestionCabinet.GC.enumration.StatutRendezvous;
import com.GestionCabinet.GC.exception.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class RendezVousServiceImpl implements RendezVousService {

    private final RendezVousRepository rendezVousRepository;
    private final PatientRepository patientRepository;
    private final AssistanteRepository assistanteRepository;


    @Override
    public RendezVous createRendezVous(RendezVousDTO dto) {
        Patient patient = patientRepository.findById(dto.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Patient introuvable avec l'id : " + dto.getPatientId()));

        Assistante assistante = assistanteRepository.findById(dto.getAssistanteId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Assistante introuvable avec l'id : " + dto.getAssistanteId()));

        RendezVous rendezVous = mapToEntity(dto, patient, assistante);
        return rendezVousRepository.save(rendezVous);
    }


    @Override
    public List<RendezVousDTO> getAllRendezVous() {
        return rendezVousRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public RendezVousDTO updateRendezVous(Long id, RendezVousDTO dto) {
        RendezVous rendezVous = rendezVousRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "RendezVous introuvable avec l'id : " + id));

        rendezVous.setDate(dto.getDate());
        rendezVous.setHeure(dto.getHeure());
        rendezVous.setStatut(dto.getStatut());
        rendezVous.setMotif(dto.getMotif());

        if (dto.getPatientId() != null) {
            Patient patient = patientRepository.findById(dto.getPatientId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Patient introuvable avec l'id : " + dto.getPatientId()));
            rendezVous.setPatient(patient);
        }

        if (dto.getAssistanteId() != null) {
            Assistante assistante = assistanteRepository.findById(dto.getAssistanteId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Assistante introuvable avec l'id : " + dto.getAssistanteId()));
            rendezVous.setAssistante(assistante);
        }

        return mapToDTO(rendezVousRepository.save(rendezVous));
    }
    @Override
    public RendezVousDTO getRendezVousById(Long id) {
        RendezVous rendezVous = rendezVousRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "RendezVous introuvable avec l'id : " + id));
        return mapToDTO(rendezVous);
    }

    @Override
    public List<RendezVousDTO> getRendezVousByPatient(Long patientId) {
        return rendezVousRepository.findByPatientId(patientId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }


    @Override
    public RendezVousDTO updateStatut(Long id, StatutRendezvous statut) {
        RendezVous rendezVous = rendezVousRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "RendezVous introuvable avec l'id : " + id));

        rendezVous.setStatut(statut);
        return mapToDTO(rendezVousRepository.save(rendezVous));
    }



    @Override
    public void deleteRendezVous(Long id) {
        if (!rendezVousRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "RendezVous introuvable avec l'id : " + id);
        }
        rendezVousRepository.deleteById(id);
    }



    private RendezVousDTO mapToDTO(RendezVous rendezVous) {
        RendezVousDTO dto = new RendezVousDTO();
        dto.setId(rendezVous.getId());
        dto.setDate(rendezVous.getDate());
        dto.setHeure(rendezVous.getHeure());
        dto.setStatut(rendezVous.getStatut());
        dto.setMotif(rendezVous.getMotif());

        if (rendezVous.getPatient() != null) {
            dto.setPatientId(rendezVous.getPatient().getId());
            String nomComplet = (rendezVous.getPatient().getNom() != null ? rendezVous.getPatient().getNom() : "") + " " + 
                                (rendezVous.getPatient().getPrenom() != null ? rendezVous.getPatient().getPrenom() : "");
            dto.setPatientNom(nomComplet.trim().isEmpty() ? "Patient #" + rendezVous.getPatient().getId() : nomComplet.trim());
        }
        if (rendezVous.getAssistante() != null) {
            dto.setAssistanteId(rendezVous.getAssistante().getId());
            dto.setAssistanteNom(rendezVous.getAssistante().getUsername());
        }

        return dto;
    }

    private RendezVous mapToEntity(RendezVousDTO dto, Patient patient, Assistante assistante) {
        RendezVous rendezVous = new RendezVous();
        rendezVous.setDate(dto.getDate());
        rendezVous.setHeure(dto.getHeure());
        rendezVous.setStatut(dto.getStatut());
        rendezVous.setMotif(dto.getMotif());
        rendezVous.setPatient(patient);
        rendezVous.setAssistante(assistante);
        return rendezVous;
    }
}