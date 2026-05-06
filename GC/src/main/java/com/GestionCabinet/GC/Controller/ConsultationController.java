package com.GestionCabinet.GC.Controller;
import com.GestionCabinet.GC.Service.Traitement.ConsultationService;
import com.GestionCabinet.GC.dto.ConsultationDTO;
import com.GestionCabinet.GC.entities.Consultation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/consultations")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class ConsultationController {
    private final ConsultationService consultationService;

    @GetMapping
    public ResponseEntity<List<ConsultationDTO>> getAll() {
        return ResponseEntity.ok(consultationService.getAllConsultations());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ConsultationDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(consultationService.getConsultationById(id));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<ConsultationDTO>> getByPatient(
            @PathVariable Long patientId) {
        return ResponseEntity.ok(consultationService.getConsultationsByPatient(patientId));
    }

    @PostMapping
    public ResponseEntity<Consultation> create(@RequestBody ConsultationDTO dto) {
        return ResponseEntity.ok(consultationService.createConsultation(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ConsultationDTO> update(@PathVariable Long id,
                                                  @RequestBody ConsultationDTO dto) {
        return ResponseEntity.ok(consultationService.updateConsultation(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        consultationService.deleteConsultation(id);
        return ResponseEntity.noContent().build();
    }
}