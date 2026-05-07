package com.GestionCabinet.GC.Service.Implementation;

import com.GestionCabinet.GC.JWT.JwtUtils;
import com.GestionCabinet.GC.Repository.AuthRepository;
import com.GestionCabinet.GC.Service.Traitement.AuthService;
import com.GestionCabinet.GC.dto.UtilisateurDTO;
import com.GestionCabinet.GC.entities.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class AuthServiceImpl implements AuthService {
private final AuthRepository authRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;


    @Override
    public User register(UtilisateurDTO dto) {

        if (authRepository.findByUsername(dto.getUsername()).isPresent()) {
            throw new RuntimeException("Username déjà utilisé : " + dto.getUsername());
        }

        User user;
        String role = dto.getRole() != null ? dto.getRole().toUpperCase() : "PATIENT";
        
        switch (role) {
            case "ADMIN":
                user = new com.GestionCabinet.GC.entities.Admin();
                break;
            case "DENTISTE":
                user = new com.GestionCabinet.GC.entities.Dentiste();
                break;
            case "ASSISTANTE":
                user = new com.GestionCabinet.GC.entities.Assistante();
                break;
            case "PATIENT":
            default:
                user = new com.GestionCabinet.GC.entities.Patient();
                break;
        }
        
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        return authRepository.save(user);
    }

    @Override
    public String login(String username, String password) {

        User user = authRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé : " + username));


        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Mot de passe incorrect");
        }

        String authority = user.getAuthorities().stream().findFirst().map(Object::toString).orElse("ROLE_USER");
        String role = authority.startsWith("ROLE_") ? authority.substring("ROLE_".length()) : authority;
        return jwtUtils.generateToken(username, role);
    }

    @Override
    public UserDetails loadUserByUsername(String username) {
        return authRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé : " + username));
    }
}
