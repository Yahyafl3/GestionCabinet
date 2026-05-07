package com.GestionCabinet.GC.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .cors(cors -> {}) // IMPORTANT
                .csrf(csrf -> csrf.disable())

                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                .authorizeHttpRequests(auth -> auth

                        .requestMatchers("/api/auth/**").permitAll()

                        .requestMatchers("/api/users/**").hasRole("ADMIN")
                        .requestMatchers("/api/admin/**").hasRole("ADMIN")

                        .requestMatchers("/api/consultations/**")
                        .hasAnyRole("DENTISTE", "ADMIN")

                        .requestMatchers("/api/prescriptions/**")
                        .hasAnyRole("DENTISTE", "ADMIN")

                        .requestMatchers("/api/rendezvous/**").permitAll()

                        .requestMatchers("/api/patients/**")
                        .hasAnyRole("ASSISTANTE", "ADMIN")

                        .requestMatchers("/api/ocr/**")
                        .hasAnyRole("ASSISTANTE", "ADMIN")

                        .requestMatchers("/api/calendrier/**").authenticated()
                        .requestMatchers("/api/factures/**").authenticated()

                        .anyRequest().authenticated()
                );

        return http.build();
    }
}