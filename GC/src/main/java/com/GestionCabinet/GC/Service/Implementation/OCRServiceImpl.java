package com.GestionCabinet.GC.Service.Implementation;

import com.GestionCabinet.GC.Repository.ScancinRepository;
import com.GestionCabinet.GC.Service.Traitment.OCRService;
import com.GestionCabinet.GC.entities.RendezVous;
import com.GestionCabinet.GC.entities.ScanCIN;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class OCRServiceImpl implements OCRService {

    private final ScancinRepository scancinRepository;

    @Override
    public String extractTextFromImage(MultipartFile file) {
        return "";
    }

    @Override
    public ScanCIN saveScanCIN(ScanCIN scan) {
        return null;
    }

    @Override
    public ScanCIN getScanByPatient(Long patientId) {
        return null;
    }
}
