package com.GestionCabinet.GC.Controller.MVC;

import com.GestionCabinet.GC.Service.Traitement.*;
import com.GestionCabinet.GC.dto.RendezVousDTO;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;
import java.util.HashMap;

@Controller
@RequiredArgsConstructor
public class DashboardMvcController {

    private final PatientService patientService;
    private final RendezVousService rendezVousService;
    private final ConsultationService consultationService;
    private final FactureService factureService;
    private final PrescriptionService prescriptionService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        try { model.addAttribute("totalPatients", patientService.getAllPatients().size()); }
        catch (Exception e) { model.addAttribute("totalPatients", 0); }

        try { model.addAttribute("totalRdv", rendezVousService.getAllRendezVous().size()); }
        catch (Exception e) { model.addAttribute("totalRdv", 0); }

        try { model.addAttribute("totalConsultations", consultationService.getAllConsultations().size()); }
        catch (Exception e) { model.addAttribute("totalConsultations", 0); }

        try { model.addAttribute("totalFactures", factureService.getAllFactures().size()); }
        catch (Exception e) { model.addAttribute("totalFactures", 0); }

        try { model.addAttribute("totalPrescriptions", prescriptionService.getAllPrescriptions().size()); }
        catch (Exception e) { model.addAttribute("totalPrescriptions", 0); }

        // Calendrier — Préparer les événements pour FullCalendar
        try {
            List<RendezVousDTO> rdvList = rendezVousService.getAllRendezVous();
            List<Map<String, Object>> calEvents = rdvList.stream()
                .filter(r -> r.getDate() != null)
                .map(r -> {
                    Map<String, Object> ev = new HashMap<>();
                    ev.put("id", r.getId());
                    ev.put("title", r.getMotif() != null && !r.getMotif().isEmpty()
                            ? r.getMotif()
                            : "Rendez-vous #" + r.getId());
                    String dateStr = r.getDate().toString();
                    if (r.getHeure() != null) {
                        dateStr += "T" + r.getHeure().toString().substring(0, 5);
                    }
                    ev.put("start", dateStr);
                    String statut = r.getStatut() != null ? r.getStatut().name() : "PLANIFIE";
                    String color = switch (statut) {
                        case "CONFIRME"  -> "#17a2b8";
                        case "TERMINE"   -> "#28a745";
                        case "ANNULE"    -> "#dc3545";
                        case "EN_ATTENTE"-> "#6c757d";
                        default          -> "#0d6efd";
                    };
                    ev.put("color", color);
                    ev.put("statut", statut);
                    return ev;
                })
                .collect(Collectors.toList());

            ObjectMapper mapper = new ObjectMapper();
            model.addAttribute("calendarEventsJson", mapper.writeValueAsString(calEvents));
        } catch (Exception e) {
            model.addAttribute("calendarEventsJson", "[]");
        }

        return "dashboard";
    }
}

