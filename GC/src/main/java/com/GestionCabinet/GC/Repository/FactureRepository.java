package com.GestionCabinet.GC.Repository;

import com.GestionCabinet.GC.entities.Facture;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FactureRepository extends JpaRepository<Facture, Long> {
}
