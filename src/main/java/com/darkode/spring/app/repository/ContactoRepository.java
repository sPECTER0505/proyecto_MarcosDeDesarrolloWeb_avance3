package com.darkode.spring.app.repository;

import com.darkode.spring.app.model.Contacto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactoRepository extends JpaRepository<Contacto, Long> {
    // Hereda métodos como save(), findAll(), etc.
}