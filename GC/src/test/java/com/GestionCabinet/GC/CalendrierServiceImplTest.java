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
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.GestionCabinet.GC.Repository.AssistanteRepository;
import com.GestionCabinet.GC.Repository.CalendrierRepository;
import com.GestionCabinet.GC.Repository.DentisteRrepository;
import com.GestionCabinet.GC.Service.Implementation.CalendrierServiceImpl;
import com.GestionCabinet.GC.dto.CalendrierDTO;
import com.GestionCabinet.GC.entities.Assistante;
import com.GestionCabinet.GC.entities.Calendrier;
import com.GestionCabinet.GC.entities.Dentiste;

@ExtendWith(MockitoExtension.class)
class CalendrierServiceImplTest {

    @Mock CalendrierRepository calendrierRepository;
    @Mock DentisteRrepository dentisteRepository;
    @Mock AssistanteRepository assistanteRepository;

    @InjectMocks CalendrierServiceImpl service;

    private Dentiste dentiste;
    private Assistante assistante;
    private Calendrier calendrier;
    private CalendrierDTO dto;

    @BeforeEach
    void setUp() {
        dentiste = new Dentiste();
        dentiste.setId(1L);
        dentiste.setNom("Bennani");

        assistante = new Assistante();
        assistante.setId(2L);
        assistante.setNom("Idrissi");

        calendrier = new Calendrier();
        calendrier.setId(10L);
        calendrier.setDate(LocalDate.of(2026, 5, 15));
        calendrier.setHeureDebut(LocalTime.of(9, 0));
        calendrier.setHeureFin(LocalTime.of(17, 0));
        calendrier.setType("DISPONIBLE");

        dto = new CalendrierDTO();
        dto.setDate(LocalDate.of(2026, 5, 15));
        dto.setHeureDebut(LocalTime.of(9, 0));
        dto.setHeureFin(LocalTime.of(17, 0));
        dto.setType("DISPONIBLE");
        dto.setDentisteId(1L);
    }

    // ── createCreneau ──────────────────────────────────────────────

    @Test
    void createCreneau_withDentiste_success() {
        when(calendrierRepository.save(any())).thenReturn(calendrier);
        when(dentisteRepository.findById(1L)).thenReturn(Optional.of(dentiste));
        when(dentisteRepository.save(any())).thenReturn(dentiste);

        CalendrierDTO result = service.createCreneau(dto);

        assertThat(result.getType()).isEqualTo("DISPONIBLE");
        verify(calendrierRepository).save(any());
        verify(dentisteRepository).save(dentiste);
        assertThat(dentiste.getCalendrier()).isEqualTo(calendrier);
    }

    @Test
    void createCreneau_withAssistante_success() {
        dto.setDentisteId(null);
        dto.setAssistanteId(2L);
        when(calendrierRepository.save(any())).thenReturn(calendrier);
        when(assistanteRepository.findById(2L)).thenReturn(Optional.of(assistante));
        when(assistanteRepository.save(any())).thenReturn(assistante);

        CalendrierDTO result = service.createCreneau(dto);

        assertThat(result).isNotNull();
        verify(assistanteRepository).save(assistante);
        assertThat(assistante.getCalendrier()).isEqualTo(calendrier);
    }

    @Test
    void createCreneau_dentisteNotFound_throws() {
        when(calendrierRepository.save(any())).thenReturn(calendrier);
        when(dentisteRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.createCreneau(dto))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Dentiste");
    }

    @Test
    void createCreneau_withoutOwner_savesCalendrier() {
        dto.setDentisteId(null);
        dto.setAssistanteId(null);
        when(calendrierRepository.save(any())).thenReturn(calendrier);

        CalendrierDTO result = service.createCreneau(dto);

        assertThat(result.getId()).isEqualTo(10L);
        verify(dentisteRepository, never()).save(any());
        verify(assistanteRepository, never()).save(any());
    }

    // ── getCreneauxByDentiste ──────────────────────────────────────

    @Test
    void getCreneauxByDentiste_success() {
        when(dentisteRepository.findById(1L)).thenReturn(Optional.of(dentiste));
        when(calendrierRepository.findByDentisteId(1L)).thenReturn(List.of(calendrier));

        List<CalendrierDTO> result = service.getCreneauxByDentiste(1L);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getType()).isEqualTo("DISPONIBLE");
    }

    @Test
    void getCreneauxByDentiste_dentisteNotFound_throws() {
        when(dentisteRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getCreneauxByDentiste(99L))
                .isInstanceOf(RuntimeException.class);
    }

    // ── getCreneauxByAssistante ────────────────────────────────────

    @Test
    void getCreneauxByAssistante_success() {
        when(assistanteRepository.findById(2L)).thenReturn(Optional.of(assistante));
        when(calendrierRepository.findByAssistanteId(2L)).thenReturn(List.of(calendrier));

        List<CalendrierDTO> result = service.getCreneauxByAssistante(2L);

        assertThat(result).hasSize(1);
    }

    @Test
    void getCreneauxByAssistante_notFound_throws() {
        when(assistanteRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getCreneauxByAssistante(99L))
                .isInstanceOf(RuntimeException.class);
    }

    // ── deleteCreneau ──────────────────────────────────────────────

    @Test
    void deleteCreneau_success() {
        when(calendrierRepository.findById(10L)).thenReturn(Optional.of(calendrier));

        service.deleteCreneau(10L);

        verify(calendrierRepository).delete(calendrier);
    }

    @Test
    void deleteCreneau_notFound_throws() {
        when(calendrierRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.deleteCreneau(99L))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("99");
    }
}
