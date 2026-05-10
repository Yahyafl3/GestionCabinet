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
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.GestionCabinet.GC.Repository.ConsultationRepository;
import com.GestionCabinet.GC.Repository.PrescriptionRepository;
import com.GestionCabinet.GC.Service.Implementation.PrescriptionServiceImpl;
import com.GestionCabinet.GC.dto.PrescriptionDTO;
import com.GestionCabinet.GC.entities.Consultation;
import com.GestionCabinet.GC.entities.Prescription;
import com.GestionCabinet.GC.exception.ResourceNotFoundException;

@ExtendWith(MockitoExtension.class)
class PrescriptionServiceImplTest {

    @Mock PrescriptionRepository prescriptionRepository;
    @Mock ConsultationRepository consultationRepository;

    @InjectMocks PrescriptionServiceImpl service;

    private Consultation consultation;
    private Prescription prescription;
    private PrescriptionDTO dto;

    @BeforeEach
    void setUp() {
        consultation = new Consultation();
        consultation.setId(1L);

        prescription = new Prescription();
        prescription.setId(5L);
        prescription.setMedicaments("Ibuprofène 400mg");
        prescription.setDosage("3x/jour");
        prescription.setDuree("5 jours");
        prescription.setConsultation(consultation);

        dto = new PrescriptionDTO();
        dto.setMedicaments("Ibuprofène 400mg");
        dto.setDosage("3x/jour");
        dto.setDuree("5 jours");
        dto.setConsultationId(1L);
    }

    // ── createPrescription ─────────────────────────────────────────

    @Test
    void createPrescription_success() {
        when(consultationRepository.findById(1L)).thenReturn(Optional.of(consultation));
        when(prescriptionRepository.save(any())).thenReturn(prescription);

        PrescriptionDTO result = service.createPrescription(dto);

        assertThat(result.getMedicaments()).isEqualTo("Ibuprofène 400mg");
        assertThat(result.getConsultationId()).isEqualTo(1L);
        verify(prescriptionRepository).save(any());
    }

    @Test
    void createPrescription_consultationNotFound_throws() {
        when(consultationRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.createPrescription(dto))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Consultation");
    }

    @Test
    void createPrescription_withoutConsultation_saves() {
        dto.setConsultationId(null);
        when(prescriptionRepository.save(any())).thenReturn(prescription);

        PrescriptionDTO result = service.createPrescription(dto);

        assertThat(result).isNotNull();
        verify(consultationRepository, never()).findById(any());
    }

    // ── getAllPrescriptions ────────────────────────────────────────

    @Test
    void getAllPrescriptions_returnsList() {
        when(prescriptionRepository.findAll()).thenReturn(List.of(prescription));

        List<PrescriptionDTO> result = service.getAllPrescriptions();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getDosage()).isEqualTo("3x/jour");
    }

    // ── getPrescriptionById ────────────────────────────────────────

    @Test
    void getPrescriptionById_found() {
        when(prescriptionRepository.findById(5L)).thenReturn(Optional.of(prescription));

        PrescriptionDTO result = service.getPrescriptionById(5L);

        assertThat(result.getDuree()).isEqualTo("5 jours");
    }

    @Test
    void getPrescriptionById_notFound_throws() {
        when(prescriptionRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getPrescriptionById(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    // ── getPrescriptionByConsultation ──────────────────────────────

    @Test
    void getPrescriptionByConsultation_found() {
        when(prescriptionRepository.findByConsultationId(1L)).thenReturn(Optional.of(prescription));

        PrescriptionDTO result = service.getPrescriptionByConsultation(1L);

        assertThat(result.getMedicaments()).isEqualTo("Ibuprofène 400mg");
    }

    @Test
    void getPrescriptionByConsultation_notFound_throws() {
        when(prescriptionRepository.findByConsultationId(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getPrescriptionByConsultation(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    // ── updatePrescription ────────────────────────────────────────

    @Test
    void updatePrescription_success() {
        dto.setMedicaments("Paracétamol 1g");
        when(prescriptionRepository.findById(5L)).thenReturn(Optional.of(prescription));
        when(prescriptionRepository.save(any())).thenReturn(prescription);

        service.updatePrescription(5L, dto);

        assertThat(prescription.getMedicaments()).isEqualTo("Paracétamol 1g");
        verify(prescriptionRepository).save(prescription);
    }

    @Test
    void updatePrescription_notFound_throws() {
        when(prescriptionRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.updatePrescription(99L, dto))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    // ── deletePrescription ────────────────────────────────────────

    @Test
    void deletePrescription_exists_deletes() {
        when(prescriptionRepository.existsById(5L)).thenReturn(true);

        service.deletePrescription(5L);

        verify(prescriptionRepository).deleteById(5L);
    }

    @Test
    void deletePrescription_notFound_throws() {
        when(prescriptionRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> service.deletePrescription(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
