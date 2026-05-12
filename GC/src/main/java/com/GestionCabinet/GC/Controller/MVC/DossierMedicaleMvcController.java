package com.GestionCabinet.GC.Controller.MVC;

import com.GestionCabinet.GC.Service.Traitement.DossierMedicaleService;
import com.GestionCabinet.GC.Service.Traitement.PatientService;
import com.GestionCabinet.GC.dto.DossierMedicaleDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/dossiers")
@RequiredArgsConstructor
public class DossierMedicaleMvcController {

    private final DossierMedicaleService dossierService;
    private final PatientService patientService;

    /** Liste tous les dossiers — ADMIN, ASSISTANTE, DENTISTE */
    @GetMapping
    public String list(Model model) {
        model.addAttribute("dossiers", dossierService.getAll());
        model.addAttribute("patients", patientService.getAllPatients());
        model.addAttribute("dto", new DossierMedicaleDTO());
        return "dossiers/list";
    }

    /** Voir le dossier d'un patient — tous les rôles authentifiés */
    @GetMapping("/patient/{patientId}")
    public String viewByPatient(@PathVariable Long patientId, Model model) {
        model.addAttribute("dossier", dossierService.getByPatientId(patientId));
        model.addAttribute("patients", patientService.getAllPatients());
        model.addAttribute("dto", dossierService.getByPatientId(patientId));
        return "dossiers/view";
    }

    /** Créer ou modifier un dossier — ADMIN et ASSISTANTE uniquement */
    @PreAuthorize("hasAnyRole('ADMIN','ASSISTANTE')")
    @PostMapping("/save")
    public String save(@ModelAttribute DossierMedicaleDTO dto, RedirectAttributes ra) {
        try {
            dossierService.createOrUpdate(dto);
            ra.addFlashAttribute("success", "Dossier médical enregistré.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Erreur : " + e.getMessage());
        }
        return "redirect:/dossiers";
    }

    /** Supprimer un dossier — ADMIN et ASSISTANTE uniquement */
    @PreAuthorize("hasAnyRole('ADMIN','ASSISTANTE')")
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            dossierService.delete(id);
            ra.addFlashAttribute("success", "Dossier supprimé.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Erreur : " + e.getMessage());
        }
        return "redirect:/dossiers";
    }
}
