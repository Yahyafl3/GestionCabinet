package com.GestionCabinet.GC.Service.Traitement;

import com.GestionCabinet.GC.entities.ScanCIN;
import org.springframework.web.multipart.MultipartFile;

public interface OCRService {

    String extractTextFromImage(MultipartFile file);
    ScanCIN saveScanCIN(ScanCIN scan);
    ScanCIN getScanByPatient(Long patientId);
}
