package com.GestionCabinet.GC.Service.Implementation;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.GestionCabinet.GC.Repository.AssistanteRepository;
import com.GestionCabinet.GC.Repository.CalendrierRepository;
import com.GestionCabinet.GC.Repository.DentisteRrepository;
import com.GestionCabinet.GC.Service.Traitement.CalendrierService;
import com.GestionCabinet.GC.dto.CalendrierDTO;
import com.GestionCabinet.GC.entities.Assistante;
import com.GestionCabinet.GC.entities.Calendrier;
import com.GestionCabinet.GC.entities.Dentiste;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class CalendrierServiceImpl implements CalendrierService {

    private final CalendrierRepository calendrierRepository;
    private final DentisteRrepository dentisteRepository;
    private final AssistanteRepository assistanteRepository;

    @Override
    public CalendrierDTO createCreneau(CalendrierDTO dto) {
        Calendrier calendrier = new Calendrier();
        calendrier.setDate(dto.getDate());
        calendrier.setHeureDebut(dto.getHeureDebut());
        calendrier.setHeureFin(dto.getHeureFin());
        calendrier.setType(dto.getType());

        // Sauvegarder d'abord le calendrier
        Calendrier saved = calendrierRepository.save(calendrier);

        // Assigner le calendrier côté propriétaire
        if (dto.getDentisteId() != null) {
            Dentiste dentiste = dentisteRepository.findById(dto.getDentisteId())
                    .orElseThrow(() -> new RuntimeException("Dentiste non trouvé : " + dto.getDentisteId()));
            dentiste.setCalendrier(saved);
            dentisteRepository.save(dentiste);
        }

        if (dto.getAssistanteId() != null) {
            Assistante assistante = assistanteRepository.findById(dto.getAssistanteId())
                    .orElseThrow(() -> new RuntimeException("Assistante non trouvée : " + dto.getAssistanteId()));
            assistante.setCalendrier(saved);
            assistanteRepository.save(assistante);
        }

        return toDTO(saved);
    }

    @Override
    public List<CalendrierDTO> getCreneauxByDentiste(Long dentisteId) {
        dentisteRepository.findById(dentisteId)
                .orElseThrow(() -> new RuntimeException("Dentiste non trouvé : " + dentisteId));
        return calendrierRepository.findByDentisteId(dentisteId)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<CalendrierDTO> getCreneauxByAssistante(Long assistanteId) {
        assistanteRepository.findById(assistanteId)
                .orElseThrow(() -> new RuntimeException("Assistante non trouvée : " + assistanteId));
        return calendrierRepository.findByAssistanteId(assistanteId)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public void deleteCreneau(Long id) {
        Calendrier calendrier = calendrierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Créneau non trouvé : " + id));
        calendrierRepository.delete(calendrier);
    }

    private CalendrierDTO toDTO(Calendrier c) {
        CalendrierDTO dto = new CalendrierDTO();
        dto.setId(c.getId());
        dto.setDate(c.getDate());
        dto.setHeureDebut(c.getHeureDebut());
        dto.setHeureFin(c.getHeureFin());
        dto.setType(c.getType());
        if (c.getDentiste() != null)   dto.setDentisteId(c.getDentiste().getId());
        if (c.getAssistante() != null) dto.setAssistanteId(c.getAssistante().getId());
        return dto;
    }
}