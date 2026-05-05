package com.GestionCabinet.GC.Repository;

import com.GestionCabinet.GC.entities.ScanCIN;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ScancinRepository extends JpaRepository<ScanCIN, Long> {
    Optional<ScanCIN> findByPatientId(Long patientId);
}