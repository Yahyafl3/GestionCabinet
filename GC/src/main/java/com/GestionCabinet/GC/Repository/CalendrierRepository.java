package com.GestionCabinet.GC.Repository;

import com.GestionCabinet.GC.entities.Calendrier;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CalendrierRepository extends JpaRepository<Calendrier, Long> {
}
