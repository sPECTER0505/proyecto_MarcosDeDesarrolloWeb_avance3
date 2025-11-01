package com.darkode.spring.app.repository;

import com.darkode.spring.app.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    // Hereda los métodos CRUD de Spring Data JPA
}