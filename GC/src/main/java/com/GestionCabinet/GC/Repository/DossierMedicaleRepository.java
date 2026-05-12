package com.GestionCabinet.GC.Repository;

import com.GestionCabinet.GC.entities.Dossier_medicale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DossierMedicaleRepository extends JpaRepository<Dossier_medicale, Long> {
}
