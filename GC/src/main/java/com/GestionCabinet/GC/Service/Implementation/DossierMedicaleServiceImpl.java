package com.GestionCabinet.GC.Service.Implementation;

import com.GestionCabinet.GC.Repository.DossierMedicaleRepository;
import com.GestionCabinet.GC.Repository.PatientRepository;
import com.GestionCabinet.GC.Service.Traitement.DossierMedicaleService;
import com.GestionCabinet.GC.dto.DossierMedicaleDTO;
import com.GestionCabinet.GC.entities.Dossier_medicale;
import com.GestionCabinet.GC.entities.Patient;
import com.GestionCabinet.GC.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class DossierMedicaleServiceImpl implements DossierMedicaleService {

    private final DossierMedicaleRepository dossierRepo;
    private final PatientRepository patientRepository;

    @Override
    public DossierMedicaleDTO createOrUpdate(DossierMedicaleDTO dto) {
        Patient patient = patientRepository.findById(dto.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient non trouvé : " + dto.getPatientId()));

        Dossier_medicale dossier;
        if (dto.getId() != null) {
            dossier = dossierRepo.findById(dto.getId())
                    .orElse(new Dossier_medicale());
        } else if (patient.getDossierMedicale() != null) {
            dossier = patient.getDossierMedicale();
        } else {
            dossier = new Dossier_medicale();
        }

        dossier.setAntecedants(dto.getAntecedants());
        dossier.setAllergies(dto.getAllergies());
        dossier.setObservations(dto.getObservations());
        dossier.setNomdentiste(dto.getNomdentiste());
        dossier.setPatient(patient); // IMPORTANT : relation bidirectionnelle

        Dossier_medicale saved = dossierRepo.save(dossier);
        patient.setDossierMedicale(saved);
        patientRepository.save(patient);

        return toDTO(saved, patient);
    }

    @Override
    public DossierMedicaleDTO getByPatientId(Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient non trouvé : " + patientId));
        if (patient.getDossierMedicale() == null) {
            DossierMedicaleDTO dto = new DossierMedicaleDTO();
            dto.setPatientId(patientId);
            dto.setPatientNom(patient.getNom());
            dto.setPatientPrenom(patient.getPrenom());
            dto.setPatientCin(patient.getCin());
            return dto;
        }
        return toDTO(patient.getDossierMedicale(), patient);
    }

    @Override
    public DossierMedicaleDTO getById(Long id) {
        Dossier_medicale dossier = dossierRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dossier non trouvé : " + id));
        Patient patient = dossier.getPatient();
        return toDTO(dossier, patient);
    }

    @Override
    public List<DossierMedicaleDTO> getAll() {
        return dossierRepo.findAll().stream()
                .map(d -> toDTO(d, d.getPatient()))
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        Dossier_medicale dossier = dossierRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dossier non trouvé : " + id));
        Patient patient = dossier.getPatient();
        if (patient != null) {
            patient.setDossierMedicale(null);
            patientRepository.save(patient);
        }
        dossierRepo.delete(dossier);
    }

    private DossierMedicaleDTO toDTO(Dossier_medicale d, Patient patient) {
        DossierMedicaleDTO dto = new DossierMedicaleDTO();
        dto.setId(d.getId());
        dto.setAntecedants(d.getAntecedants());
        dto.setAllergies(d.getAllergies());
        dto.setObservations(d.getObservations());
        dto.setNomdentiste(d.getNomdentiste());
        if (patient != null) {
            dto.setPatientId(patient.getId());
            dto.setPatientNom(patient.getNom());
            dto.setPatientPrenom(patient.getPrenom());
            dto.setPatientCin(patient.getCin());
        }
        return dto;
    }
}
