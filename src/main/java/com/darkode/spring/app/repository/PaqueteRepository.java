package com.darkode.spring.app.repository;

import com.darkode.spring.app.model.Paquete;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional; // Importación necesaria

@Repository
public interface PaqueteRepository extends JpaRepository<Paquete, Long> {
    Optional<Paquete> findByNombre(String nombre);
}