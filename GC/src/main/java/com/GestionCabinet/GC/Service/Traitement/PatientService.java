package com.GestionCabinet.GC.Service.Traitement;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.GestionCabinet.GC.dto.PatientDTO;
import com.GestionCabinet.GC.entities.Patient;
import com.GestionCabinet.GC.entities.ScanCIN;

public interface PatientService {
    Patient createPatient(PatientDTO dto);
    PatientDTO getPatientById(Long id);
    List<PatientDTO> getAllPatients();
    PatientDTO updatePatient(Long id, PatientDTO dto);
    void deletePatient(Long id);
    ScanCIN scanCIN(MultipartFile file);
}
