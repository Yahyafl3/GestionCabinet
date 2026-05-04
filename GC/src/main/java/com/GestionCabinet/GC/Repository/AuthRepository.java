package com.GestionCabinet.GC.Repository;

import com.GestionCabinet.GC.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthRepository extends JpaRepository<User,Long> {
}
