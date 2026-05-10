package com.GestionCabinet.GC;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.GestionCabinet.GC.JWT.JwtUtils;
import com.GestionCabinet.GC.Repository.AuthRepository;
import com.GestionCabinet.GC.Service.Implementation.AuthServiceImpl;
import com.GestionCabinet.GC.dto.UtilisateurDTO;
import com.GestionCabinet.GC.entities.Admin;
import com.GestionCabinet.GC.entities.Assistante;
import com.GestionCabinet.GC.entities.Dentiste;
import com.GestionCabinet.GC.entities.Patient;
import com.GestionCabinet.GC.entities.User;

@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

    @Mock AuthRepository authRepository;
    @Mock PasswordEncoder passwordEncoder;
    @Mock JwtUtils jwtUtils;

    @InjectMocks AuthServiceImpl service;

    private UtilisateurDTO dto;

    @BeforeEach
    void setUp() {
        dto = new UtilisateurDTO();
        dto.setUsername("sara.bennani");
        dto.setPassword("password123");
        dto.setRole("DENTISTE");
    }

    // ── register ───────────────────────────────────────────────────

    @Test
    void register_dentiste_success() {
        when(authRepository.findByUsername("sara.bennani")).thenReturn(Optional.empty());
        when(passwordEncoder.encode("password123")).thenReturn("encoded");
        when(authRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        User result = service.register(dto);

        assertThat(result).isInstanceOf(Dentiste.class);
        assertThat(result.getUsername()).isEqualTo("sara.bennani");
        assertThat(result.getPassword()).isEqualTo("encoded");
    }

    @Test
    void register_admin_success() {
        dto.setRole("ADMIN");
        when(authRepository.findByUsername(anyString())).thenReturn(Optional.empty());
        when(passwordEncoder.encode(anyString())).thenReturn("encoded");
        when(authRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        User result = service.register(dto);

        assertThat(result).isInstanceOf(Admin.class);
    }

    @Test
    void register_assistante_success() {
        dto.setRole("ASSISTANTE");
        when(authRepository.findByUsername(anyString())).thenReturn(Optional.empty());
        when(passwordEncoder.encode(anyString())).thenReturn("encoded");
        when(authRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        User result = service.register(dto);

        assertThat(result).isInstanceOf(Assistante.class);
    }

    @Test
    void register_patient_defaultRole() {
        dto.setRole("PATIENT");
        when(authRepository.findByUsername(anyString())).thenReturn(Optional.empty());
        when(passwordEncoder.encode(anyString())).thenReturn("encoded");
        when(authRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        User result = service.register(dto);

        assertThat(result).isInstanceOf(Patient.class);
    }

    @Test
    void register_duplicateUsername_throws() {
        Dentiste existing = new Dentiste();
        existing.setUsername("sara.bennani");
        when(authRepository.findByUsername("sara.bennani")).thenReturn(Optional.of(existing));

        assertThatThrownBy(() -> service.register(dto))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Username déjà utilisé");
    }

    // ── login ──────────────────────────────────────────────────────

    @Test
    void login_success_returnsToken() {
        Dentiste dentiste = new Dentiste();
        dentiste.setUsername("sara.bennani");
        dentiste.setPassword("encoded");

        when(authRepository.findByUsername("sara.bennani")).thenReturn(Optional.of(dentiste));
        when(passwordEncoder.matches("password123", "encoded")).thenReturn(true);
        when(jwtUtils.generateToken("sara.bennani", "DENTISTE")).thenReturn("jwt-token");

        String token = service.login("sara.bennani", "password123");

        assertThat(token).isEqualTo("jwt-token");
    }

    @Test
    void login_userNotFound_throws() {
        when(authRepository.findByUsername("unknown")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.login("unknown", "pass"))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Utilisateur non trouvé");
    }

    @Test
    void login_wrongPassword_throws() {
        Dentiste dentiste = new Dentiste();
        dentiste.setUsername("sara.bennani");
        dentiste.setPassword("encoded");

        when(authRepository.findByUsername("sara.bennani")).thenReturn(Optional.of(dentiste));
        when(passwordEncoder.matches("wrongpass", "encoded")).thenReturn(false);

        assertThatThrownBy(() -> service.login("sara.bennani", "wrongpass"))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Mot de passe incorrect");
    }

    // ── loadUserByUsername ─────────────────────────────────────────

    @Test
    void loadUserByUsername_found() {
        Dentiste dentiste = new Dentiste();
        dentiste.setUsername("sara.bennani");
        when(authRepository.findByUsername("sara.bennani")).thenReturn(Optional.of(dentiste));

        var result = service.loadUserByUsername("sara.bennani");

        assertThat(result.getUsername()).isEqualTo("sara.bennani");
    }

    @Test
    void loadUserByUsername_notFound_throws() {
        when(authRepository.findByUsername("unknown")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.loadUserByUsername("unknown"))
                .isInstanceOf(UsernameNotFoundException.class);
    }
}
