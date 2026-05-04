package com.GestionCabinet.GC.Repository;

import com.GestionCabinet.GC.entities.Dentiste;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DentisteRrepository extends JpaRepository<Dentiste,Long> {
}
