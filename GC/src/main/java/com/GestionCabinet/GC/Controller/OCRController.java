package com.GestionCabinet.GC.Controller;


import com.GestionCabinet.GC.Repository.ScancinRepository;
import com.GestionCabinet.GC.Service.Implementation.OCRServiceImpl;
import com.GestionCabinet.GC.entities.ScanCIN;
import com.GestionCabinet.GC.Repository.PatientRepository;
import com.GestionCabinet.GC.entities.Patient;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.*;

@RestController
@RequestMapping("/api/ocr")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class OCRController {

    private final OCRServiceImpl serviceOCR;
    private final ScancinRepository scanCINRepository;
    private final PatientRepository patientRepository;

    @PostMapping("/scan/{patientId}")
    public ResponseEntity<ScanCIN> scan(
            @PathVariable Long patientId,
            @RequestParam("image") MultipartFile imageFile) {
        try {

            Patient patient = patientRepository.findById(patientId)
                    .orElseThrow(() -> new RuntimeException("Patient non trouvé : " + patientId));


            String nomFichier = "cin_" + patientId + "_" + imageFile.getOriginalFilename();
            Path chemin = Paths.get("uploads/" + nomFichier);
            Files.createDirectories(chemin.getParent());
            Files.copy(imageFile.getInputStream(), chemin, StandardCopyOption.REPLACE_EXISTING);


            String texte = serviceOCR.extractText(imageFile);


            ScanCIN scan = new ScanCIN();
            scan.setImage(nomFichier);
            scan.setTexteExtrait(texte);
            scan.setPatient(patient);

            return ResponseEntity.ok(scanCINRepository.save(scan));

        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<ScanCIN> getByPatient(@PathVariable Long patientId) {
        return scanCINRepository.findByPatientId(patientId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}