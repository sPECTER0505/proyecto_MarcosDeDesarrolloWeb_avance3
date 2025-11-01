package com.darkode.spring.app.service;

import com.darkode.spring.app.model.Paquete;
import com.darkode.spring.app.repository.PaqueteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional; // Importación necesaria

@Service
public class PaqueteService {

    @Autowired
    private PaqueteRepository paqueteRepository;

    @Transactional(readOnly = true)
    public List<Paquete> listarTodos() {
        return paqueteRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Paquete> buscarPorId(Long id) {
        return paqueteRepository.findById(id);
    }
    
    @Transactional(readOnly = true)
    public Optional<Paquete> buscarPorNombre(String nombre) {
        return paqueteRepository.findByNombre(nombre);
    }

    @Transactional
    public Paquete guardar(Paquete paquete) {
        return paqueteRepository.save(paquete);
    }
}