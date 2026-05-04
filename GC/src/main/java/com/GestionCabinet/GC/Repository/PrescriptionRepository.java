package com.GestionCabinet.GC.Repository;

import com.GestionCabinet.GC.entities.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {
}
