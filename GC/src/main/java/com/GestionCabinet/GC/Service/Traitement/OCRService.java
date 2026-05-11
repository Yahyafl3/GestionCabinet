package com.GestionCabinet.GC.Service.Traitement;

import com.GestionCabinet.GC.entities.ScanCIN;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

public interface OCRService {
    String extractTextFromImage(MultipartFile file);
    String extractText(MultipartFile file);
    ScanCIN saveScanCIN(MultipartFile file, Long patientId);
    ScanCIN getScanByPatient(Long patientId);
    Map<String, String> extractFromCIN(MultipartFile file) throws Exception;
}