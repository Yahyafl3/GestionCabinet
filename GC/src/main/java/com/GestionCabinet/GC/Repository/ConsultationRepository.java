// ConsultationRepository.java
package com.GestionCabinet.GC.Repository;

import com.GestionCabinet.GC.entities.Consultation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ConsultationRepository extends JpaRepository<Consultation, Long> {
    List<Consultation> findByPatientId(Long patientId);
    List<Consultation> findByDentisteId(Long dentisteId);
}