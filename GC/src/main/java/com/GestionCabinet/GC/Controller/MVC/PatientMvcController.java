package com.GestionCabinet.GC.Controller.MVC;

import com.GestionCabinet.GC.Service.Traitement.OCRService;
import com.GestionCabinet.GC.Service.Traitement.PatientService;
import com.GestionCabinet.GC.dto.PatientDTO;
import com.GestionCabinet.GC.dto.ScanCINDTO;
import com.GestionCabinet.GC.entities.ScanCIN;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientMvcController {

    private final PatientService patientService;
    private final OCRService ocrService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("patients", patientService.getAllPatients());
        model.addAttribute("dto", new PatientDTO());
        return "patients/list";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute PatientDTO dto, RedirectAttributes ra) {
        try {
            if (dto.getId() != null) {
                patientService.updatePatient(dto.getId(), dto);
                ra.addFlashAttribute("success", "Patient modifié avec succès.");
            } else {
                patientService.createPatient(dto);
                ra.addFlashAttribute("success", "Patient créé avec succès.");
            }
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Erreur : " + e.getMessage());
        }
        return "redirect:/patients";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            patientService.deletePatient(id);
            ra.addFlashAttribute("success", "Patient supprimé.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Erreur : " + e.getMessage());
        }
        return "redirect:/patients";
    }

    @GetMapping("/scan/{id}")
    public String scanPage(@PathVariable Long id, Model model) {
        model.addAttribute("patient", patientService.getPatientById(id));
        // Essayer de récupérer un scan existant
        try {
            ScanCIN scan = ocrService.getScanByPatient(id);
            ScanCINDTO dto = new ScanCINDTO();
            dto.setId(scan.getId());
            dto.setImage(scan.getImage());
            dto.setTexteExtrait(scan.getTexteExtrait());
            if (scan.getPatient() != null) {
                dto.setPatientId(scan.getPatient().getId());
                dto.setPatientNom(scan.getPatient().getNom());
                dto.setPatientPrenom(scan.getPatient().getPrenom());
                dto.setPatientCin(scan.getPatient().getCin());
            }
            model.addAttribute("scan", dto);
        } catch (Exception e) {
            model.addAttribute("scan", null);
        }
        return "patients/scan";
    }

    @PostMapping("/scan/{id}/upload")
    public String uploadScan(@PathVariable Long id,
                             @RequestParam("file") MultipartFile file,
                             RedirectAttributes ra) {
        try {
            ocrService.saveScanCIN(file, id);
            ra.addFlashAttribute("success", "Scan CIN effectué avec succès !");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Erreur OCR : " + e.getMessage());
        }
        return "redirect:/patients/scan/" + id;
    }
}
