package com.GestionCabinet.GC.Service.Implementation;

import com.GestionCabinet.GC.Repository.PatientRepository;
import com.GestionCabinet.GC.Service.Traitement.PatientService;
import com.GestionCabinet.GC.dto.PatientDTO;
import com.GestionCabinet.GC.entities.Patient;
import com.GestionCabinet.GC.entities.ScanCIN;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
@RequiredArgsConstructor
@Service
public class PatientServiceImpl implements PatientService {
    private final PatientRepository patientRepository;
    @Override
    public Patient createPatient(PatientDTO dto) {
        return null;
    }

    @Override
    public PatientDTO getPatientById(Long id) {
        return null;
    }

    @Override
    public List<PatientDTO> getAllPatients() {
        return List.of();
    }

    @Override
    public PatientDTO updatePatient(Long id, PatientDTO dto) {
        return null;
    }

    @Override
    public void deletePatient(Long id) {

    }

    @Override
    public ScanCIN scanCIN(MultipartFile file) {
        return null;
    }
}
