package com.darkode.spring.app.service;

import com.darkode.spring.app.model.Contacto;
import com.darkode.spring.app.repository.ContactoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ContactoService {

    @Autowired
    private ContactoRepository contactoRepository;

    @Transactional
    public void guardarMensaje(Contacto contacto) {
        contactoRepository.save(contacto);
    }
}