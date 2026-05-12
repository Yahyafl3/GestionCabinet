package com.GestionCabinet.GC.Controller.MVC;

import com.GestionCabinet.GC.Service.Traitement.ConsultationService;
import com.GestionCabinet.GC.Service.Traitement.FactureService;
import com.GestionCabinet.GC.dto.FactureDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.security.access.prepost.PreAuthorize;

@Controller
@RequestMapping("/factures")
@RequiredArgsConstructor
public class FactureMvcController {

    private final FactureService factureService;
    private final ConsultationService consultationService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("factures", factureService.getAllFactures());
        model.addAttribute("consultations", consultationService.getAllConsultations());
        model.addAttribute("dto", new FactureDTO());
        return "factures/list";
    }

    @PreAuthorize("hasAnyRole('ADMIN','ASSISTANTE')")
    @PostMapping("/save")
    public String save(@ModelAttribute FactureDTO dto, RedirectAttributes ra) {
        try {
            factureService.createFacture(dto);
            ra.addFlashAttribute("success", "Facture créée.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Erreur : " + e.getMessage());
        }
        return "redirect:/factures";
    }

    @GetMapping("/payer/{id}")
    public String payer(@PathVariable Long id, RedirectAttributes ra) {
        try {
            factureService.updateStatut(id, "PAYEE");
            ra.addFlashAttribute("success", "Facture marquée comme payée.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Erreur : " + e.getMessage());
        }
        return "redirect:/factures";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            factureService.deleteFactureById(id);
            ra.addFlashAttribute("success", "Facture supprimée.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Erreur : " + e.getMessage());
        }
        return "redirect:/factures";
    }
}
