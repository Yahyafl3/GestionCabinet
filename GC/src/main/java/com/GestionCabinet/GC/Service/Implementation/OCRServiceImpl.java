package com.GestionCabinet.GC.Service.Implementation;

import com.GestionCabinet.GC.Repository.PatientRepository;
import com.GestionCabinet.GC.Repository.ScancinRepository;
import com.GestionCabinet.GC.Service.Traitement.OCRService;
import com.GestionCabinet.GC.entities.Patient;
import com.GestionCabinet.GC.entities.ScanCIN;
import com.GestionCabinet.GC.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

@Service
@RequiredArgsConstructor
public class OCRServiceImpl implements OCRService {

    private final ScancinRepository scancinRepository;
    private final PatientRepository patientRepository; // ✅ ajouté
    private final Tesseract tesseract;

    // ─── extractTextFromImage ─────────────────────────────────────
    @Override
    public String extractTextFromImage(MultipartFile file) {
        try {
            BufferedImage bufferedImage = ImageIO.read(file.getInputStream());
            return tesseract.doOCR(bufferedImage);
        } catch (TesseractException e) {
            throw new RuntimeException("Erreur OCR : " + e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException("Erreur lecture fichier : " + e.getMessage());
        }
    }

    // ─── extractText (alias) ──────────────────────────────────────
    @Override
    public String extractText(MultipartFile file) {
        return extractTextFromImage(file); // ✅ délègue simplement
    }

    // ─── saveScanCIN ──────────────────────────────────────────────
    @Override
    public ScanCIN saveScanCIN(MultipartFile file, Long patientId) {

        // ✅ Vérifier que le patient existe
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Patient non trouvé : " + patientId));

        String texteExtrait = extractTextFromImage(file);

        ScanCIN scan = new ScanCIN();
        scan.setImage(file.getOriginalFilename());
        scan.setTexteExtrait(texteExtrait);
        scan.setPatient(patient); // ✅ lié au patient

        return scancinRepository.save(scan);
    }

    // ─── getScanByPatient ─────────────────────────────────────────
    @Override
    public ScanCIN getScanByPatient(Long patientId) {
        return scancinRepository.findByPatientId(patientId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Aucun scan CIN trouvé pour le patient : " + patientId));
    }
}