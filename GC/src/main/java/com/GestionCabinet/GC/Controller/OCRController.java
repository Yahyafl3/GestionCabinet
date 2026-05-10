package com.GestionCabinet.GC.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.GestionCabinet.GC.Service.Traitement.OCRService;
import com.GestionCabinet.GC.dto.ScanCINDTO;
import com.GestionCabinet.GC.entities.ScanCIN;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/ocr")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class OCRController {

    private final OCRService ocrService;

    // Scanner une CIN et lier au patient
    @PostMapping("/scan/{patientId}")
    public ResponseEntity<ScanCINDTO> scan(
            @PathVariable Long patientId,
            @RequestParam("file") MultipartFile file) {
        ScanCIN scan = ocrService.saveScanCIN(file, patientId);
        return ResponseEntity.ok(toDTO(scan));
    }

    // Récupérer le scan d'un patient
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<ScanCINDTO> getScanByPatient(@PathVariable Long patientId) {
        ScanCIN scan = ocrService.getScanByPatient(patientId);
        return ResponseEntity.ok(toDTO(scan));
    }

    // Extraire le texte seulement (sans sauvegarder)
    @PostMapping("/extract")
    public ResponseEntity<String> extractText(@RequestParam("file") MultipartFile file) {
        return ResponseEntity.ok(ocrService.extractTextFromImage(file));
    }

    private ScanCINDTO toDTO(ScanCIN scan) {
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
        return dto;
    }
}
