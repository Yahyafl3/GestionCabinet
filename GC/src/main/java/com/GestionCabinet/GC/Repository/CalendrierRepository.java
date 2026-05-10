package com.GestionCabinet.GC.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.GestionCabinet.GC.entities.Calendrier;

public interface CalendrierRepository extends JpaRepository<Calendrier, Long> {

    @Query("SELECT d.calendrier FROM Dentiste d WHERE d.id = :dentisteId AND d.calendrier IS NOT NULL")
    List<Calendrier> findByDentisteId(@Param("dentisteId") Long dentisteId);

    @Query("SELECT a.calendrier FROM Assistante a WHERE a.id = :assistanteId AND a.calendrier IS NOT NULL")
    List<Calendrier> findByAssistanteId(@Param("assistanteId") Long assistanteId);
}

