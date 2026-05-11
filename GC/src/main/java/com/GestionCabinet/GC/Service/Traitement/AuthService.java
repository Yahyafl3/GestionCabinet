package com.GestionCabinet.GC.Service.Traitement;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.GestionCabinet.GC.dto.UtilisateurDTO;
import com.GestionCabinet.GC.entities.User;

public interface AuthService extends UserDetailsService {
   User register(UtilisateurDTO dto);
   String login(String username, String password);
}
