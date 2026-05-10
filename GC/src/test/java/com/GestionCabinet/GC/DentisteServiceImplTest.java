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

import com.GestionCabinet.GC.Repository.CalendrierRepository;
import com.GestionCabinet.GC.Repository.ConsultationRepository;
import com.GestionCabinet.GC.Repository.DentisteRrepository;
import com.GestionCabinet.GC.Service.Implementation.DentisteServiceImpl;
import com.GestionCabinet.GC.dto.DentisteDTO;
import com.GestionCabinet.GC.entities.Dentiste;

@ExtendWith(MockitoExtension.class)
class DentisteServiceImplTest {

    @Mock DentisteRrepository dentisteRrepository;
    @Mock CalendrierRepository calendrierRepository;
    @Mock ConsultationRepository consultationRepository;

    @InjectMocks DentisteServiceImpl service;

    private Dentiste dentiste;
    private DentisteDTO dto;

    @BeforeEach
    void setUp() {
        dentiste = new Dentiste();
        dentiste.setId(1L);
        dentiste.setNom("Bennani");
        dentiste.setPrenom("Sara");
        dentiste.setSpecialite("Orthodontie");
        dentiste.setTelephone("0623456789");
        dentiste.setUsername("Bennani.Sara");
        dentiste.setPassword("TEMP_PASSWORD");

        dto = new DentisteDTO();
        dto.setNom("Bennani");
        dto.setPrenom("Sara");
        dto.setSpecialite("Orthodontie");
        dto.setTelephone("0623456789");
    }

    // ── createDentiste ─────────────────────────────────────────────

    @Test
    void createDentiste_success() {
        when(dentisteRrepository.save(any())).thenReturn(dentiste);

        Dentiste result = service.createDentiste(dto);

        assertThat(result.getNom()).isEqualTo("Bennani");
        assertThat(result.getUsername()).isEqualTo("Bennani.Sara");
        verify(dentisteRrepository).save(any());
    }

    @Test
    void createDentiste_setsUsernameFromNomPrenom() {
        when(dentisteRrepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Dentiste result = service.createDentiste(dto);

        assertThat(result.getUsername()).isEqualTo("Bennani.Sara");
        assertThat(result.getPassword()).isEqualTo("TEMP_PASSWORD");
    }

    // ── getDentisteById ────────────────────────────────────────────

    @Test
    void getDentisteById_found() {
        when(dentisteRrepository.findById(1L)).thenReturn(Optional.of(dentiste));

        DentisteDTO result = service.getDentisteById(1L);

        assertThat(result.getNom()).isEqualTo("Bennani");
        assertThat(result.getSpecialite()).isEqualTo("Orthodontie");
    }

    @Test
    void getDentisteById_notFound_throws() {
        when(dentisteRrepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getDentisteById(99L))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("99");
    }

    // ── getAllDentistes ────────────────────────────────────────────

    @Test
    void getAllDentistes_returnsList() {
        when(dentisteRrepository.findAll()).thenReturn(List.of(dentiste));

        List<DentisteDTO> result = service.getAllDentistes();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getPrenom()).isEqualTo("Sara");
    }

    @Test
    void getAllDentistes_empty() {
        when(dentisteRrepository.findAll()).thenReturn(List.of());

        assertThat(service.getAllDentistes()).isEmpty();
    }

    // ── updateDentiste ─────────────────────────────────────────────

    @Test
    void updateDentiste_success() {
        dto.setSpecialite("Chirurgie");
        when(dentisteRrepository.findById(1L)).thenReturn(Optional.of(dentiste));
        when(dentisteRrepository.save(any())).thenReturn(dentiste);

        service.updateDentiste(1L, dto);

        assertThat(dentiste.getSpecialite()).isEqualTo("Chirurgie");
        verify(dentisteRrepository).save(dentiste);
    }

    @Test
    void updateDentiste_notFound_throws() {
        when(dentisteRrepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.updateDentiste(99L, dto))
                .isInstanceOf(RuntimeException.class);
    }

    // ── deleteDentiste ─────────────────────────────────────────────

    @Test
    void deleteDentiste_success() {
        when(dentisteRrepository.findById(1L)).thenReturn(Optional.of(dentiste));

        service.deleteDentiste(1L);

        verify(dentisteRrepository).delete(dentiste);
    }

    @Test
    void deleteDentiste_notFound_throws() {
        when(dentisteRrepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.deleteDentiste(99L))
                .isInstanceOf(RuntimeException.class);
    }
}
