package com.GestionCabinet.GC.Service.Implementation;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.GestionCabinet.GC.Repository.CalendrierRepository;
import com.GestionCabinet.GC.Repository.ConsultationRepository;
import com.GestionCabinet.GC.Repository.DentisteRrepository;
import com.GestionCabinet.GC.Service.Traitement.DentisteService;
import com.GestionCabinet.GC.dto.DentisteDTO;
import com.GestionCabinet.GC.entities.Calendrier;
import com.GestionCabinet.GC.entities.Consultation;
import com.GestionCabinet.GC.entities.Dentiste;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class DentisteServiceImpl implements DentisteService {

    private final DentisteRrepository dentisteRrepository;
    private final CalendrierRepository calendrierRepository;
    private final ConsultationRepository consultationRepository;

    // ─── CREATE ───────────────────────────────────────────────────
    @Override
    public Dentiste createDentiste(DentisteDTO dto) {

        Dentiste dentiste = new Dentiste();
        
        // Champs obligatoires de User (classe parente)
        dentiste.setUsername(dto.getNom() + "." + dto.getPrenom());
        dentiste.setPassword("TEMP_PASSWORD"); // À changer lors de la première connexion
        
        // Champs spécifiques au Dentiste
        dentiste.setNom(dto.getNom());
        dentiste.setPrenom(dto.getPrenom());
        dentiste.setSpecialite(dto.getSpecialite());
        dentiste.setTelephone(dto.getTelephone());


        if (dto.getCalendrierId() != null) {
            Calendrier calendrier = calendrierRepository.findById(dto.getCalendrierId())
                    .orElseThrow(() -> new RuntimeException("Calendrier non trouvé : " + dto.getCalendrierId()));
            dentiste.setCalendrier(calendrier);
        }


        if (dto.getConsultationIds() != null && !dto.getConsultationIds().isEmpty()) {
            List<Consultation> consultations = consultationRepository.findAllById(dto.getConsultationIds());
            dentiste.setConsultations(consultations);
        }

        return dentisteRrepository.save(dentiste);
    }

    // ─── GET BY ID ────────────────────────────────────────────────
    @Override
    public DentisteDTO getDentisteById(Long id) {
        Dentiste dentiste = dentisteRrepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dentiste non trouvé : " + id));
        return toDTO(dentiste);
    }

    // ─── GET ALL ──────────────────────────────────────────────────
    @Override
    public List<DentisteDTO> getAllDentistes() {
        return dentisteRrepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // ─── UPDATE ───────────────────────────────────────────────────
    @Override
    public DentisteDTO updateDentiste(Long id, DentisteDTO dto) {

        Dentiste dentiste = dentisteRrepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dentiste non trouvé : " + id));

        dentiste.setNom(dto.getNom());
        dentiste.setPrenom(dto.getPrenom());
        dentiste.setSpecialite(dto.getSpecialite());
        dentiste.setTelephone(dto.getTelephone());


        if (dto.getCalendrierId() != null) {
            Calendrier calendrier = calendrierRepository.findById(dto.getCalendrierId())
                    .orElseThrow(() -> new RuntimeException("Calendrier non trouvé : " + dto.getCalendrierId()));
            dentiste.setCalendrier(calendrier);
        }


        if (dto.getConsultationIds() != null && !dto.getConsultationIds().isEmpty()) {
            List<Consultation> consultations = consultationRepository.findAllById(dto.getConsultationIds());
            dentiste.setConsultations(consultations);
        }

        return toDTO(dentisteRrepository.save(dentiste));
    }

    @Override
    public void deleteDentiste(Long id) {
        Dentiste dentiste = dentisteRrepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dentiste non trouvé : " + id));
        // Désassocier les consultations (mettre dentiste à null) avant suppression
        if (dentiste.getConsultations() != null) {
            dentiste.getConsultations().forEach(c -> c.setDentiste(null));
            consultationRepository.saveAll(dentiste.getConsultations());
            dentiste.getConsultations().clear();
        }
        dentisteRrepository.delete(dentiste);
    }

    private DentisteDTO toDTO(Dentiste d) {
        DentisteDTO dto = new DentisteDTO();
        dto.setId(d.getId());
        dto.setNom(d.getNom());
        dto.setPrenom(d.getPrenom());
        dto.setSpecialite(d.getSpecialite());
        dto.setTelephone(d.getTelephone());

        if (d.getCalendrier() != null) {
            dto.setCalendrierId(d.getCalendrier().getId());
        }


        if (d.getConsultations() != null) {
            dto.setConsultationIds(
                    d.getConsultations()
                            .stream()
                            .map(Consultation::getId)
                            .collect(Collectors.toList())
            );
        }

        return dto;
    }
}