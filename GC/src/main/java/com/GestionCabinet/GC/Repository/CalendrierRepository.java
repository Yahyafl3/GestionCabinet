package com.GestionCabinet.GC.Repository;

import com.GestionCabinet.GC.entities.Calendrier;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CalendrierRepository extends JpaRepository<Calendrier, Long> {
    List<Calendrier> findByDentisteId(Long dentisteId);
    List<Calendrier> findByAssistanteId(Long assistanteId);
}

