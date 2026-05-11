package com.GestionCabinet.GC.Controller.MVC;

import com.GestionCabinet.GC.Service.Traitement.AssistanteService;
import com.GestionCabinet.GC.Service.Traitement.DentisteService;
import com.GestionCabinet.GC.dto.AssistanteDTO;
import com.GestionCabinet.GC.dto.DentisteDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminMvcController {

    private final DentisteService dentisteService;
    private final AssistanteService assistanteService;

    @GetMapping
    public String admin(Model model) {
        model.addAttribute("dentistes", dentisteService.getAllDentistes());
        model.addAttribute("assistantes", assistanteService.getAllAssistantes());
        model.addAttribute("dentisteDto", new DentisteDTO());
        model.addAttribute("assistanteDto", new AssistanteDTO());
        return "admin/index";
    }

    // ── Dentistes ──────────────────────────────────────────────────

    @PostMapping("/dentistes/save")
    public String saveDentiste(@ModelAttribute DentisteDTO dto, RedirectAttributes ra) {
        try {
            if (dto.getId() != null) {
                dentisteService.updateDentiste(dto.getId(), dto);
                ra.addFlashAttribute("success", "Dentiste modifié.");
            } else {
                dentisteService.createDentiste(dto);
                ra.addFlashAttribute("success", "Dentiste créé.");
            }
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Erreur : " + e.getMessage());
        }
        return "redirect:/admin";
    }

    @GetMapping("/dentistes/delete/{id}")
    public String deleteDentiste(@PathVariable Long id, RedirectAttributes ra) {
        try {
            dentisteService.deleteDentiste(id);
            ra.addFlashAttribute("success", "Dentiste supprimé.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Erreur : " + e.getMessage());
        }
        return "redirect:/admin";
    }

    // ── Assistantes ────────────────────────────────────────────────

    @PostMapping("/assistantes/save")
    public String saveAssistante(@ModelAttribute AssistanteDTO dto, RedirectAttributes ra) {
        try {
            if (dto.getId() != null) {
                assistanteService.updateAssistante(dto.getId(), dto);
                ra.addFlashAttribute("success", "Assistante modifiée.");
            } else {
                assistanteService.createAssistante(dto);
                ra.addFlashAttribute("success", "Assistante créée.");
            }
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Erreur : " + e.getMessage());
        }
        return "redirect:/admin";
    }

    @GetMapping("/assistantes/delete/{id}")
    public String deleteAssistante(@PathVariable Long id, RedirectAttributes ra) {
        try {
            assistanteService.deleteAssistante(id);
            ra.addFlashAttribute("success", "Assistante supprimée.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Erreur : " + e.getMessage());
        }
        return "redirect:/admin";
    }
}
