package com.GestionCabinet.GC.Service.Implementation;

import com.GestionCabinet.GC.Repository.ScancinRepository;
import com.GestionCabinet.GC.Service.Traitement.OCRService;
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
    private final Tesseract tesseract;

    // ─────────────────────────────────────────────
    // OCR - Extraire le texte de l'image
    // ─────────────────────────────────────────────

    @Override
    public String extractTextFromImage(MultipartFile file) {
        try {
            BufferedImage bufferedImage = ImageIO.read(file.getInputStream());
            return tesseract.doOCR(bufferedImage);
        } catch (TesseractException e) {
            throw new RuntimeException("Erreur OCR lors de l'extraction du texte : " + e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException("Erreur lors de la lecture du fichier image : " + e.getMessage());
        }
    }

    // ─────────────────────────────────────────────
    // SAVE
    // ─────────────────────────────────────────────

    @Override
    public ScanCIN saveScanCIN(MultipartFile file, Long patientId) {
        // Extraire le texte via OCR
        String texteExtrait = extractTextFromImage(file);

        // Créer et sauvegarder le ScanCIN
        ScanCIN scan = new ScanCIN();
        scan.setImage(file.getOriginalFilename());
        scan.setText_Extrait(texteExtrait);

        return scancinRepository.save(scan);
    }

    // ─────────────────────────────────────────────
    // READ
    // ─────────────────────────────────────────────

    @Override
    public ScanCIN getScanByPatient(Long patientId) {
        return scancinRepository.findByPatientId(patientId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Aucun scan CIN trouvé pour le patient id : " + patientId));
    }
}