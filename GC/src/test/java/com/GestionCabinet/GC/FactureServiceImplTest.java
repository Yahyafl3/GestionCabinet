package com.GestionCabinet.GC;

import java.util.Date;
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
import com.GestionCabinet.GC.Repository.FactureRepository;
import com.GestionCabinet.GC.Service.Implementation.FactureServiceImpl;
import com.GestionCabinet.GC.dto.FactureDTO;
import com.GestionCabinet.GC.entities.Consultation;
import com.GestionCabinet.GC.entities.Facture;
import com.GestionCabinet.GC.exception.ResourceNotFoundException;

@ExtendWith(MockitoExtension.class)
class FactureServiceImplTest {

    @Mock FactureRepository factureRepository;
    @Mock ConsultationRepository consultationRepository;

    @InjectMocks FactureServiceImpl service;

    private Consultation consultation;
    private Facture facture;
    private FactureDTO dto;

    @BeforeEach
    void setUp() {
        consultation = new Consultation();
        consultation.setId(1L);

        facture = new Facture();
        facture.setId(10L);
        facture.setMontant(500f);
        facture.setDate(new Date());
        facture.setStatut("EN_ATTENTE");
        facture.setConsultation(consultation);

        dto = new FactureDTO();
        dto.setMontant(500f);
        dto.setDate(new Date());
        dto.setStatut("EN_ATTENTE");
        dto.setConsultationId(1L);
    }

    // ── createFacture ──────────────────────────────────────────────

    @Test
    void createFacture_success() {
        when(consultationRepository.findById(1L)).thenReturn(Optional.of(consultation));
        when(factureRepository.save(any())).thenReturn(facture);

        Facture result = service.createFacture(dto);

        assertThat(result.getMontant()).isEqualTo(500f);
        assertThat(result.getStatut()).isEqualTo("EN_ATTENTE");
        verify(factureRepository).save(any());
    }

    @Test
    void createFacture_consultationNotFound_throws() {
        when(consultationRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.createFacture(dto))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Consultation");
    }

    @Test
    void createFacture_withoutConsultation_savesWithoutLink() {
        dto.setConsultationId(null);
        when(factureRepository.save(any())).thenReturn(facture);

        Facture result = service.createFacture(dto);

        assertThat(result).isNotNull();
        verify(consultationRepository, never()).findById(any());
    }

    // ── getFactureById ─────────────────────────────────────────────

    @Test
    void getFactureById_found() {
        when(factureRepository.findById(10L)).thenReturn(Optional.of(facture));

        FactureDTO result = service.getFactureById(10L);

        assertThat(result.getMontant()).isEqualTo(500f);
        assertThat(result.getConsultationId()).isEqualTo(1L);
    }

    @Test
    void getFactureById_notFound_throws() {
        when(factureRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getFactureById(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    // ── getAllFactures ─────────────────────────────────────────────

    @Test
    void getAllFactures_returnsList() {
        when(factureRepository.findAll()).thenReturn(List.of(facture));

        List<FactureDTO> result = service.getAllFactures();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getStatut()).isEqualTo("EN_ATTENTE");
    }

    // ── getFactureByConsultation ───────────────────────────────────

    @Test
    void getFactureByConsultation_found() {
        when(factureRepository.findByConsultationId(1L)).thenReturn(Optional.of(facture));

        FactureDTO result = service.getFactureByConsultation(1L);

        assertThat(result.getMontant()).isEqualTo(500f);
    }

    @Test
    void getFactureByConsultation_notFound_throws() {
        when(factureRepository.findByConsultationId(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getFactureByConsultation(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    // ── updateStatut ───────────────────────────────────────────────

    @Test
    void updateStatut_success() {
        when(factureRepository.findById(10L)).thenReturn(Optional.of(facture));
        when(factureRepository.save(any())).thenReturn(facture);

        FactureDTO result = service.updateStatut(10L, "PAYEE");

        assertThat(facture.getStatut()).isEqualTo("PAYEE");
        verify(factureRepository).save(facture);
    }

    @Test
    void updateStatut_notFound_throws() {
        when(factureRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.updateStatut(99L, "PAYEE"))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    // ── deleteFactureById ──────────────────────────────────────────

    @Test
    void deleteFactureById_exists_deletes() {
        when(factureRepository.existsById(10L)).thenReturn(true);

        service.deleteFactureById(10L);

        verify(factureRepository).deleteById(10L);
    }

    @Test
    void deleteFactureById_notFound_throws() {
        when(factureRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> service.deleteFactureById(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
