package com.GestionCabinet.GC.Repository;

import com.GestionCabinet.GC.entities.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient,Long> {
}
