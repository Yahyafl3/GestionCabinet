package com.GestionCabinet.GC.Service.Implementation;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.GestionCabinet.GC.Repository.PatientRepository;
import com.GestionCabinet.GC.Repository.ScancinRepository;
import com.GestionCabinet.GC.Service.Traitement.OCRService;
import com.GestionCabinet.GC.entities.Patient;
import com.GestionCabinet.GC.entities.ScanCIN;
import com.GestionCabinet.GC.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;

@Service
@RequiredArgsConstructor
public class OCRServiceImpl implements OCRService {

    private final ScancinRepository scancinRepository;
    private final PatientRepository patientRepository;
    private final Tesseract tesseract;

    @Override
    public String extractTextFromImage(MultipartFile file) {
        try {
            BufferedImage bufferedImage = ImageIO.read(file.getInputStream());
            if (bufferedImage == null) {
                throw new RuntimeException("Fichier image invalide ou format non supporté.");
            }
            return tesseract.doOCR(bufferedImage);
        } catch (TesseractException e) {
            // Tesseract non installé ou tessdata manquant → retourner message clair
            return "[OCR non disponible] Tesseract n'est pas configuré sur ce serveur. " +
                   "Veuillez saisir les informations manuellement. Erreur : " + e.getMessage();
        } catch (IOException e) {
            throw new RuntimeException("Erreur lecture fichier image : " + e.getMessage());
        }
    }

    @Override
    public String extractText(MultipartFile file) {
        return extractTextFromImage(file);
    }

    @Override
    public ScanCIN saveScanCIN(MultipartFile file, Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Patient non trouvé : " + patientId));

        // Extraire le texte (ne bloque pas même si OCR échoue)
        String texteExtrait = extractTextFromImage(file);

        ScanCIN scan = new ScanCIN();
        scan.setImage(file.getOriginalFilename());
        scan.setTexteExtrait(texteExtrait);
        scan.setPatient(patient);

        return scancinRepository.save(scan);
    }

    @Override
    public ScanCIN getScanByPatient(Long patientId) {
        return scancinRepository.findByPatientId(patientId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Aucun scan CIN trouvé pour le patient : " + patientId));
    }
}