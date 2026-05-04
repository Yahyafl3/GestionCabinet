package com.GestionCabinet.GC.Repository;

import com.GestionCabinet.GC.entities.Consultation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsultationRepository extends JpaRepository<Consultation,Long> {
}
