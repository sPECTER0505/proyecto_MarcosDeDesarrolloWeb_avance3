package com.darkode.spring.app.service;

import com.darkode.spring.app.model.Reserva;
import com.darkode.spring.app.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // ⬅️ IMPORTANTE
import java.util.List;
import java.util.Optional;

@Service
// ⬇️ CORRECCIÓN CRÍTICA: Asegura que todos los métodos usen transacciones ⬇️
@Transactional 
public class ReservaService {

    @Autowired
    private ReservaRepository reservaRepository;

    // C: Crear/Actualizar
    public Reserva guardarReserva(Reserva reserva) {
        // La transacción ahora es gestionada por la anotación de la clase
        return reservaRepository.save(reserva);
    }

    // R: Leer todas
    @Transactional(readOnly = true)
    public List<Reserva> listarTodas() {
        return reservaRepository.findAll();
    }
    
    // R: Leer por ID
    @Transactional(readOnly = true)
    public Optional<Reserva> buscarPorId(Long id) {
        return reservaRepository.findById(id);
    }

    // D: Eliminar
    public void eliminarReserva(Long id) {
        reservaRepository.deleteById(id);
    }
}