package com.GestionCabinet.GC;

import java.time.LocalDate;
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

import com.GestionCabinet.GC.Repository.ConsultationRepository;
import com.GestionCabinet.GC.Repository.DentisteRrepository;
import com.GestionCabinet.GC.Repository.PatientRepository;
import com.GestionCabinet.GC.Service.Implementation.ConsultationServiceImpl;
import com.GestionCabinet.GC.dto.ConsultationDTO;
import com.GestionCabinet.GC.entities.Consultation;
import com.GestionCabinet.GC.entities.Dentiste;
import com.GestionCabinet.GC.entities.Patient;

@ExtendWith(MockitoExtension.class)
class ConsultationServiceImplTest {

    @Mock ConsultationRepository consultationRepository;
    @Mock PatientRepository patientRepository;
    @Mock DentisteRrepository dentisteRepository;

    @InjectMocks ConsultationServiceImpl service;

    private Patient patient;
    private Dentiste dentiste;
    private Consultation consultation;
    private ConsultationDTO dto;

    @BeforeEach
    void setUp() {
        patient = new Patient();
        patient.setId(1L);
        patient.setNom("Alami");

        dentiste = new Dentiste();
        dentiste.setId(2L);
        dentiste.setNom("Bennani");

        consultation = new Consultation();
        consultation.setId(5L);
        consultation.setDate(LocalDate.of(2026, 5, 15));
        consultation.setDiagnostic("Carie");
        consultation.setTraitment("Obturation");
        consultation.setNotes("RAS");
        consultation.setPatient(patient);
        consultation.setDentiste(dentiste);

        dto = new ConsultationDTO();
        dto.setDate(LocalDate.of(2026, 5, 15));
        dto.setDiagnostic("Carie");
        dto.setTraitment("Obturation");
        dto.setNotes("RAS");
        dto.setPatientId(1L);
        dto.setDentisteId(2L);
    }

    // ── createConsultation ─────────────────────────────────────────

    @Test
    void createConsultation_success() {
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));
        when(dentisteRepository.findById(2L)).thenReturn(Optional.of(dentiste));
        when(consultationRepository.save(any())).thenReturn(consultation);

        Consultation result = service.createConsultation(dto);

        assertThat(result.getDiagnostic()).isEqualTo("Carie");
        assertThat(result.getPatient().getId()).isEqualTo(1L);
        verify(consultationRepository).save(any());
    }

    @Test
    void createConsultation_patientNotFound_throws() {
        when(patientRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.createConsultation(dto))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Patient");
    }

    @Test
    void createConsultation_dentisteNotFound_throws() {
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));
        when(dentisteRepository.findById(2L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.createConsultation(dto))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Dentiste");
    }

    // ── getAllConsultations ────────────────────────────────────────

    @Test
    void getAllConsultations_returnsList() {
        when(consultationRepository.findAll()).thenReturn(List.of(consultation));

        List<ConsultationDTO> result = service.getAllConsultations();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getDiagnostic()).isEqualTo("Carie");
        assertThat(result.get(0).getPatientId()).isEqualTo(1L);
        assertThat(result.get(0).getDentisteId()).isEqualTo(2L);
    }

    // ── getConsultationById ────────────────────────────────────────

    @Test
    void getConsultationById_found() {
        when(consultationRepository.findById(5L)).thenReturn(Optional.of(consultation));

        ConsultationDTO result = service.getConsultationById(5L);

        assertThat(result.getId()).isEqualTo(5L);
        assertThat(result.getTraitment()).isEqualTo("Obturation");
    }

    @Test
    void getConsultationById_notFound_throws() {
        when(consultationRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getConsultationById(99L))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("99");
    }

    // ── getConsultationsByPatient ──────────────────────────────────

    @Test
    void getConsultationsByPatient_success() {
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));
        when(consultationRepository.findByPatientId(1L)).thenReturn(List.of(consultation));

        List<ConsultationDTO> result = service.getConsultationsByPatient(1L);

        assertThat(result).hasSize(1);
    }

    @Test
    void getConsultationsByPatient_patientNotFound_throws() {
        when(patientRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getConsultationsByPatient(99L))
                .isInstanceOf(RuntimeException.class);
    }

    // ── updateConsultation ────────────────────────────────────────

    @Test
    void updateConsultation_success() {
        dto.setDiagnostic("Gingivite");
        when(consultationRepository.findById(5L)).thenReturn(Optional.of(consultation));
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));
        when(dentisteRepository.findById(2L)).thenReturn(Optional.of(dentiste));
        when(consultationRepository.save(any())).thenReturn(consultation);

        service.updateConsultation(5L, dto);

        assertThat(consultation.getDiagnostic()).isEqualTo("Gingivite");
        verify(consultationRepository).save(consultation);
    }

    // ── deleteConsultation ────────────────────────────────────────

    @Test
    void deleteConsultation_success() {
        when(consultationRepository.findById(5L)).thenReturn(Optional.of(consultation));

        service.deleteConsultation(5L);

        verify(consultationRepository).delete(consultation);
    }

    @Test
    void deleteConsultation_notFound_throws() {
        when(consultationRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.deleteConsultation(99L))
                .isInstanceOf(RuntimeException.class);
    }
}
