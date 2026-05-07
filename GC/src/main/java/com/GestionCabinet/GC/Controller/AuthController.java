package com.GestionCabinet.GC.Controller;

import com.GestionCabinet.GC.Service.Traitement.AuthService;
import com.GestionCabinet.GC.dto.UtilisateurDTO;
import com.GestionCabinet.GC.entities.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody UtilisateurDTO dto) {
        System.out.println("=== REGISTER REQUEST ===");
        System.out.println("Username: " + dto.getUsername());
        System.out.println("Password: " + (dto.getPassword() != null ? "***" : "null"));
        System.out.println("Role: " + dto.getRole());
        System.out.println("========================");
        
        return ResponseEntity.ok(authService.register(dto));
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UtilisateurDTO dto) {
        return ResponseEntity.ok(authService.login(dto.getUsername(), dto.getPassword()));
    }
}