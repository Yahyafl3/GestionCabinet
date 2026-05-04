package com.GestionCabinet.GC.Service.Implementation;

import com.GestionCabinet.GC.Repository.AuthRepository;
import com.GestionCabinet.GC.Service.Traitement.AuthService;
import com.GestionCabinet.GC.dto.UtilisateurDTO;
import com.GestionCabinet.GC.entities.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class AuthServiceImpl implements AuthService {
private final AuthRepository authRepository;
    @Override
    public User register(UtilisateurDTO dto) {
        return null;
    }

    @Override
    public String login(String username, String password) {
        return "";
    }

    @Override
    public UserDetails loadUserByUsername(String username) {
        return null;
    }
}
