package com.GestionCabinet.GC.Service.Traitement;

import com.GestionCabinet.GC.dto.UtilisateurDTO;
import com.GestionCabinet.GC.entities.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public interface AuthService {
   User register(UtilisateurDTO dto);
   String login(String username, String password);
   UserDetails loadUserByUsername(String username);

}
