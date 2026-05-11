package com.GestionCabinet.GC.Controller.MVC;

import com.GestionCabinet.GC.Service.Traitement.PatientService;
import com.GestionCabinet.GC.Service.Traitement.AssistanteService;
import com.GestionCabinet.GC.Service.Traitement.RendezVousService;
import com.GestionCabinet.GC.dto.RendezVousDTO;
import com.GestionCabinet.GC.enumration.StatutRendezvous;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/rendezvous")
@RequiredArgsConstructor
public class RendezVousMvcController {

    private final RendezVousService rendezVousService;
    private final PatientService patientService;
    private final AssistanteService assistanteService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("rdvList", rendezVousService.getAllRendezVous());
        model.addAttribute("patients", patientService.getAllPatients());
        model.addAttribute("assistantes", assistanteService.getAllAssistantes());
        model.addAttribute("statuts", StatutRendezvous.values());
        model.addAttribute("dto", new RendezVousDTO());
        return "rendezvous/list";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute RendezVousDTO dto, RedirectAttributes ra) {
        try {
            if (dto.getId() != null) {
                rendezVousService.updateRendezVous(dto.getId(), dto);
                ra.addFlashAttribute("success", "Rendez-vous modifié.");
            } else {
                rendezVousService.createRendezVous(dto);
                ra.addFlashAttribute("success", "Rendez-vous créé.");
            }
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Erreur : " + e.getMessage());
        }
        return "redirect:/rendezvous";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            rendezVousService.deleteRendezVous(id);
            ra.addFlashAttribute("success", "Rendez-vous supprimé.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Erreur : " + e.getMessage());
        }
        return "redirect:/rendezvous";
    }
}
