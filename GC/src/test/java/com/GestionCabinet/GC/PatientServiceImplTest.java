package com.GestionCabinet.GC;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.GestionCabinet.GC.Repository.PatientRepository;
import com.GestionCabinet.GC.Repository.ScancinRepository;
import com.GestionCabinet.GC.Service.Implementation.PatientServiceImpl;
import com.GestionCabinet.GC.Service.Traitement.OCRService;
import com.GestionCabinet.GC.dto.PatientDTO;
import com.GestionCabinet.GC.entities.Patient;
import com.GestionCabinet.GC.exception.ResourceNotFoundException;

@ExtendWith(MockitoExtension.class)
class PatientServiceImplTest {

    @Mock PatientRepository patientRepository;
    @Mock ScancinRepository scancinRepository;
    @Mock OCRService ocrService;

    @InjectMocks PatientServiceImpl service;

    private Patient patient;
    private PatientDTO dto;

    @BeforeEach
    void setUp() {
        patient = new Patient();
        patient.setId(1L);
        patient.setNom("Alami");
        patient.setPrenom("Mohammed");
        patient.setCin("AB123456");
        patient.setTelephone("0612345678");
        patient.setEmail("m.alami@email.com");
        patient.setUsername("AB123456");
        patient.setPassword("PATIENT_NO_LOGIN");

        dto = new PatientDTO();
        dto.setNom("Alami");
        dto.setPrenom("Mohammed");
        dto.setCin("AB123456");
        dto.setTelephone("0612345678");
        dto.setEmail("m.alami@email.com");
    }

    // ── createPatient ──────────────────────────────────────────────

    @Test
    void createPatient_shouldSaveAndReturn() {
        when(patientRepository.save(any(Patient.class))).thenReturn(patient);

        Patient result = service.createPatient(dto);

        assertThat(result).isNotNull();
        assertThat(result.getNom()).isEqualTo("Alami");
        assertThat(result.getUsername()).isEqualTo("AB123456");
        verify(patientRepository).save(any(Patient.class));
    }

    @Test
    void createPatient_usesEmailAsUsernameWhenCinNull() {
        dto.setCin(null);
        when(patientRepository.save(any(Patient.class))).thenAnswer(inv -> inv.getArgument(0));

        Patient result = service.createPatient(dto);

        assertThat(result.getUsername()).isEqualTo("m.alami@email.com");
    }

    // ── getPatientById ─────────────────────────────────────────────

    @Test
    void getPatientById_found_returnsDTO() {
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));

        PatientDTO result = service.getPatientById(1L);

        assertThat(result.getNom()).isEqualTo("Alami");
        assertThat(result.getCin()).isEqualTo("AB123456");
    }

    @Test
    void getPatientById_notFound_throwsException() {
        when(patientRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getPatientById(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("99");
    }

    // ── getAllPatients ─────────────────────────────────────────────

    @Test
    void getAllPatients_returnsList() {
        when(patientRepository.findAll()).thenReturn(List.of(patient));

        List<PatientDTO> result = service.getAllPatients();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getNom()).isEqualTo("Alami");
    }

    @Test
    void getAllPatients_empty_returnsEmptyList() {
        when(patientRepository.findAll()).thenReturn(List.of());

        assertThat(service.getAllPatients()).isEmpty();
    }

    // ── updatePatient ──────────────────────────────────────────────

    @Test
    void updatePatient_found_updatesFields() {
        dto.setNom("Bennani");
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));
        when(patientRepository.save(any())).thenReturn(patient);

        PatientDTO result = service.updatePatient(1L, dto);

        verify(patientRepository).save(patient);
        assertThat(patient.getNom()).isEqualTo("Bennani");
    }

    @Test
    void updatePatient_notFound_throwsException() {
        when(patientRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.updatePatient(99L, dto))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    // ── deletePatient ──────────────────────────────────────────────

    @Test
    void deletePatient_exists_deletesSuccessfully() {
        when(patientRepository.existsById(1L)).thenReturn(true);

        service.deletePatient(1L);

        verify(patientRepository).deleteById(1L);
    }

    @Test
    void deletePatient_notFound_throwsException() {
        when(patientRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> service.deletePatient(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("99");
    }
}
