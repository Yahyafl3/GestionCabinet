package com.GestionCabinet.GC.Repository;

import com.GestionCabinet.GC.entities.Facture;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FactureRepository extends JpaRepository<Facture,Long> {
    Optional<Facture> findByConsultationId(Long consultationId);

}
