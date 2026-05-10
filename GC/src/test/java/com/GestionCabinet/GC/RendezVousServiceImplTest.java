package com.GestionCabinet.GC;

import java.time.LocalDate;
import java.time.LocalTime;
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

import com.GestionCabinet.GC.Repository.AssistanteRepository;
import com.GestionCabinet.GC.Repository.PatientRepository;
import com.GestionCabinet.GC.Repository.RendezVousRepository;
import com.GestionCabinet.GC.Service.Implementation.RendezVousServiceImpl;
import com.GestionCabinet.GC.dto.RendezVousDTO;
import com.GestionCabinet.GC.entities.Assistante;
import com.GestionCabinet.GC.entities.Patient;
import com.GestionCabinet.GC.entities.RendezVous;
import com.GestionCabinet.GC.enumration.StatutRendezvous;
import com.GestionCabinet.GC.exception.ResourceNotFoundException;

@ExtendWith(MockitoExtension.class)
class RendezVousServiceImplTest {

    @Mock RendezVousRepository rendezVousRepository;
    @Mock PatientRepository patientRepository;
    @Mock AssistanteRepository assistanteRepository;

    @InjectMocks RendezVousServiceImpl service;

    private Patient patient;
    private Assistante assistante;
    private RendezVous rdv;
    private RendezVousDTO dto;

    @BeforeEach
    void setUp() {
        patient = new Patient();
        patient.setId(1L);
        patient.setNom("Alami");

        assistante = new Assistante();
        assistante.setId(2L);
        assistante.setNom("Idrissi");

        rdv = new RendezVous();
        rdv.setId(10L);
        rdv.setDate(LocalDate.of(2026, 5, 15));
        rdv.setHeure(LocalTime.of(10, 30));
        rdv.setStatut(StatutRendezvous.PLANIFIE);
        rdv.setMotif("Consultation");
        rdv.setPatient(patient);
        rdv.setAssistante(assistante);

        dto = new RendezVousDTO();
        dto.setDate(LocalDate.of(2026, 5, 15));
        dto.setHeure(LocalTime.of(10, 30));
        dto.setStatut(StatutRendezvous.PLANIFIE);
        dto.setMotif("Consultation");
        dto.setPatientId(1L);
        dto.setAssistanteId(2L);
    }

    // ── createRendezVous ───────────────────────────────────────────

    @Test
    void createRendezVous_success() {
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));
        when(assistanteRepository.findById(2L)).thenReturn(Optional.of(assistante));
        when(rendezVousRepository.save(any())).thenReturn(rdv);

        RendezVous result = service.createRendezVous(dto);

        assertThat(result.getMotif()).isEqualTo("Consultation");
        assertThat(result.getStatut()).isEqualTo(StatutRendezvous.PLANIFIE);
        verify(rendezVousRepository).save(any());
    }

    @Test
    void createRendezVous_patientNotFound_throws() {
        when(patientRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.createRendezVous(dto))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Patient");
    }

    @Test
    void createRendezVous_assistanteNotFound_throws() {
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));
        when(assistanteRepository.findById(2L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.createRendezVous(dto))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Assistante");
    }

    // ── getAllRendezVous ───────────────────────────────────────────

    @Test
    void getAllRendezVous_returnsList() {
        when(rendezVousRepository.findAll()).thenReturn(List.of(rdv));

        List<RendezVousDTO> result = service.getAllRendezVous();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getMotif()).isEqualTo("Consultation");
        assertThat(result.get(0).getPatientId()).isEqualTo(1L);
    }

    // ── getRendezVousById ──────────────────────────────────────────

    @Test
    void getRendezVousById_found() {
        when(rendezVousRepository.findById(10L)).thenReturn(Optional.of(rdv));

        RendezVousDTO result = service.getRendezVousById(10L);

        assertThat(result.getId()).isEqualTo(10L);
    }

    @Test
    void getRendezVousById_notFound_throws() {
        when(rendezVousRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getRendezVousById(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    // ── getRendezVousByPatient ─────────────────────────────────────

    @Test
    void getRendezVousByPatient_returnsList() {
        when(rendezVousRepository.findByPatientId(1L)).thenReturn(List.of(rdv));

        List<RendezVousDTO> result = service.getRendezVousByPatient(1L);

        assertThat(result).hasSize(1);
    }

    // ── updateStatut ───────────────────────────────────────────────

    @Test
    void updateStatut_success() {
        when(rendezVousRepository.findById(10L)).thenReturn(Optional.of(rdv));
        when(rendezVousRepository.save(any())).thenReturn(rdv);

        RendezVousDTO result = service.updateStatut(10L, StatutRendezvous.TERMINE);

        assertThat(rdv.getStatut()).isEqualTo(StatutRendezvous.TERMINE);
        verify(rendezVousRepository).save(rdv);
    }

    @Test
    void updateStatut_notFound_throws() {
        when(rendezVousRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.updateStatut(99L, StatutRendezvous.ANNULE))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    // ── deleteRendezVous ───────────────────────────────────────────

    @Test
    void deleteRendezVous_exists_deletes() {
        when(rendezVousRepository.existsById(10L)).thenReturn(true);

        service.deleteRendezVous(10L);

        verify(rendezVousRepository).deleteById(10L);
    }

    @Test
    void deleteRendezVous_notFound_throws() {
        when(rendezVousRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> service.deleteRendezVous(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
