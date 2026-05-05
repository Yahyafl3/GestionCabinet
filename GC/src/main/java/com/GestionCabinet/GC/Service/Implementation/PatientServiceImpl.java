package com.GestionCabinet.GC.Service.Implementation;

import com.GestionCabinet.GC.Repository.PatientRepository;
import com.GestionCabinet.GC.Repository.ScancinRepository;
import com.GestionCabinet.GC.Service.Traitement.OCRService;
import com.GestionCabinet.GC.Service.Traitement.PatientService;
import com.GestionCabinet.GC.dto.PatientDTO;
import com.GestionCabinet.GC.entities.Patient;
import com.GestionCabinet.GC.entities.ScanCIN;
import com.GestionCabinet.GC.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;
    private final ScancinRepository scancinRepository;
    private final OCRService ocrService;



    @Override
    public Patient createPatient(PatientDTO dto) {
        Patient patient = mapToEntity(dto);
        return patientRepository.save(patient);
    }



    @Override
    public PatientDTO getPatientById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Patient introuvable avec l'id : " + id));
        return mapToDTO(patient);
    }

    @Override
    public List<PatientDTO> getAllPatients() {
        return patientRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }



    @Override
    public PatientDTO updatePatient(Long id, PatientDTO dto) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Patient introuvable avec l'id : " + id));

        patient.setNom(dto.getNom());
        patient.setPrenom(dto.getPrenom());
        patient.setCin(dto.getCin());
        patient.setEmail(dto.getEmail());
        patient.setDateNaissance(dto.getDateNaissance());

        return mapToDTO(patientRepository.save(patient));
    }



    @Override
    public void deletePatient(Long id) {
        if (!patientRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Patient introuvable avec l'id : " + id);
        }
        patientRepository.deleteById(id);
    }



    @Override
    public ScanCIN scanCIN(MultipartFile file) {
        // Extraire le texte via OCR
        String texteExtrait = ocrService.extractTextFromImage(file);

        // Créer et sauvegarder le ScanCIN
        ScanCIN scan = new ScanCIN();
        scan.setImage(file.getOriginalFilename());
        scan.setText_Extrait(texteExtrait);

        return scancinRepository.save(scan);
    }



    private PatientDTO mapToDTO(Patient patient) {
        PatientDTO dto = new PatientDTO();
        dto.setId(patient.getId());
        dto.setNom(patient.getNom());
        dto.setPrenom(patient.getPrenom());
        dto.setCin(patient.getCin());
        dto.setEmail(patient.getEmail());
        dto.setDateNaissance(patient.getDateNaissance());

        if (patient.getDossierMedicale() != null) {
            dto.setDossierMedicaleId(patient.getDossierMedicale().getId());
        }

        return dto;
    }

    private Patient mapToEntity(PatientDTO dto) {
        Patient patient = new Patient();
        patient.setNom(dto.getNom());
        patient.setPrenom(dto.getPrenom());
        patient.setCin(dto.getCin());
        patient.setEmail(dto.getEmail());
        patient.setDateNaissance(dto.getDateNaissance());
        return patient;
    }
}