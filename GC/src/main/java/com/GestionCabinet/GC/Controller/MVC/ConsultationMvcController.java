package com.GestionCabinet.GC.Controller.MVC;

import com.GestionCabinet.GC.Service.Traitement.ConsultationService;
import com.GestionCabinet.GC.Service.Traitement.DentisteService;
import com.GestionCabinet.GC.Service.Traitement.PatientService;
import com.GestionCabinet.GC.dto.ConsultationDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/consultations")
@RequiredArgsConstructor
public class ConsultationMvcController {

    private final ConsultationService consultationService;
    private final PatientService patientService;
    private final DentisteService dentisteService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("consultations", consultationService.getAllConsultations());
        model.addAttribute("patients", patientService.getAllPatients());
        model.addAttribute("dentistes", dentisteService.getAllDentistes());
        model.addAttribute("dto", new ConsultationDTO());
        return "consultations/list";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute ConsultationDTO dto, RedirectAttributes ra) {
        try {
            if (dto.getId() != null) {
                consultationService.updateConsultation(dto.getId(), dto);
                ra.addFlashAttribute("success", "Consultation modifiée.");
            } else {
                consultationService.createConsultation(dto);
                ra.addFlashAttribute("success", "Consultation créée.");
            }
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Erreur : " + e.getMessage());
        }
        return "redirect:/consultations";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            consultationService.deleteConsultation(id);
            ra.addFlashAttribute("success", "Consultation supprimée.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Erreur : " + e.getMessage());
        }
        return "redirect:/consultations";
    }
}
