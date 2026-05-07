package com.GestionCabinet.GC.Controller;

import com.GestionCabinet.GC.Service.Traitement.OCRService;
import com.GestionCabinet.GC.entities.ScanCIN;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/ocr")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class OCRController {

    private final OCRService ocrService;



    @PostMapping("/scan/{patientId}")
    public ResponseEntity<ScanCIN> scan(
            @PathVariable Long patientId,
            @RequestParam("file") MultipartFile file) {
        return ResponseEntity.ok(ocrService.saveScanCIN(file, patientId));
    }



    @GetMapping("/patient/{patientId}")
    public ResponseEntity<ScanCIN> getScanByPatient(@PathVariable Long patientId) {
        return ResponseEntity.ok(ocrService.getScanByPatient(patientId));
    }



    @PostMapping("/extract")
    public ResponseEntity<String> extractText(
            @RequestParam("file") MultipartFile file) {
        return ResponseEntity.ok(ocrService.extractTextFromImage(file));
    }
}