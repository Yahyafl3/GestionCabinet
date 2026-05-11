package com.GestionCabinet.GC.Controller.MVC;

import com.GestionCabinet.GC.Service.Traitement.ConsultationService;
import com.GestionCabinet.GC.Service.Traitement.PrescriptionService;
import com.GestionCabinet.GC.dto.PrescriptionDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/prescriptions")
@RequiredArgsConstructor
public class PrescriptionMvcController {

    private final PrescriptionService prescriptionService;
    private final ConsultationService consultationService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("prescriptions", prescriptionService.getAllPrescriptions());
        model.addAttribute("consultations", consultationService.getAllConsultations());
        model.addAttribute("dto", new PrescriptionDTO());
        return "prescriptions/list";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute PrescriptionDTO dto, RedirectAttributes ra) {
        try {
            if (dto.getId() != null) {
                prescriptionService.updatePrescription(dto.getId(), dto);
                ra.addFlashAttribute("success", "Prescription modifiée.");
            } else {
                prescriptionService.createPrescription(dto);
                ra.addFlashAttribute("success", "Prescription créée.");
            }
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Erreur : " + e.getMessage());
        }
        return "redirect:/prescriptions";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            prescriptionService.deletePrescription(id);
            ra.addFlashAttribute("success", "Prescription supprimée.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Erreur : " + e.getMessage());
        }
        return "redirect:/prescriptions";
    }
}
