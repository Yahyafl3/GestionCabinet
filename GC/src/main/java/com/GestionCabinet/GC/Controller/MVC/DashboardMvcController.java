package com.GestionCabinet.GC.Controller.MVC;

import com.GestionCabinet.GC.Service.Traitement.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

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

        return "dashboard";
    }
}
