package com.GestionCabinet.GC.Service.Implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.GestionCabinet.GC.Repository.AssistanteRepository;
import com.GestionCabinet.GC.Repository.CalendrierRepository;
import com.GestionCabinet.GC.Repository.RendezVousRepository;
import com.GestionCabinet.GC.Service.Traitement.AssistanteService;
import com.GestionCabinet.GC.dto.AssistanteDTO;
import com.GestionCabinet.GC.entities.Assistante;
import com.GestionCabinet.GC.entities.Calendrier;
import com.GestionCabinet.GC.entities.RendezVous;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
@Transactional
public class AssistanteServiceImpl implements AssistanteService {
    private final AssistanteRepository assistanteRepository;
    private final RendezVousRepository rendezVousRepository;
    private final CalendrierRepository calendrierRepository;


    @Override
    public Assistante createAssistante(AssistanteDTO dto) {

        Assistante assistante = new Assistante();

        // Champs obligatoires de User (classe parente)
        assistante.setUsername(dto.getNom() + "." + dto.getPrenom());
        assistante.setPassword("TEMP_PASSWORD"); // À changer lors de la première connexion
        
        // Champs spécifiques à l'Assistante
        assistante.setNom(dto.getNom());
        assistante.setPrenom(dto.getPrenom());
        assistante.setTelephone(dto.getTelephone());

        if (dto.getCalendrierId() != null) {
            Calendrier calendrier = calendrierRepository.findById(dto.getCalendrierId())
                    .orElseThrow(() -> new RuntimeException("Calendrier non trouvé : " + dto.getCalendrierId()));
            assistante.setCalendrier(calendrier);
        }

        if (dto.getRendezVousIds() != null && !dto.getRendezVousIds().isEmpty()) {
            List<RendezVous> rendezVousList = rendezVousRepository.findAllById(dto.getRendezVousIds());
            assistante.setRendezVous(rendezVousList);
        }

        return assistanteRepository.save(assistante);
    }


    @Override
    public Assistante getAssistanteById(Long id) {

        return assistanteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Assistante non trouvée : " + id));
    }


    @Override
    public List<Assistante> getAllAssistantes() {
        return assistanteRepository.findAll();
    }


    @Override
    public Assistante updateAssistante(Long id, AssistanteDTO dto) {

        Assistante assistante = assistanteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Assistante non trouvée : " + id));


            assistante.setNom(dto.getNom());
            assistante.setPrenom(dto.getPrenom());
            assistante.setTelephone(dto.getTelephone());

        if (dto.getCalendrierId() != null) {
            Calendrier calendrier = calendrierRepository.findById(dto.getCalendrierId())
                    .orElseThrow(() -> new RuntimeException("Calendrier non trouvé : " + dto.getCalendrierId()));
            assistante.setCalendrier(calendrier);
        }

        if (dto.getRendezVousIds() != null && !dto.getRendezVousIds().isEmpty()) {
            List<RendezVous> rendezVousList = rendezVousRepository.findAllById(dto.getRendezVousIds());
            assistante.setRendezVous(rendezVousList);
        }

        return assistanteRepository.save(assistante);



    }

    @Override
    public void deleteAssistante(Long id) {
        Assistante assistante = assistanteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Assistante non trouvée : " + id));
        // Désassocier les rendez-vous avant suppression pour éviter les contraintes FK
        if (assistante.getRendezVous() != null) {
            assistante.getRendezVous().forEach(r -> r.setAssistante(null));
            rendezVousRepository.saveAll(assistante.getRendezVous());
            assistante.getRendezVous().clear();
        }
        assistanteRepository.delete(assistante);
    }
}
