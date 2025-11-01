package com.darkode.spring.app.service;

import com.darkode.spring.app.model.Usuario;
import com.darkode.spring.app.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Transactional
    public boolean registrarUsuario(Usuario usuario) {
        // Verifica si el email ya existe
        if (usuarioRepository.findByEmail(usuario.getEmail()).isPresent()) {
            return false;
        }
        // Guarda la contraseña en texto plano (ya que la seguridad está deshabilitada)
        usuarioRepository.save(usuario);
        return true;
    }

    // Lógica de Login (Compara contraseñas en texto plano)
    @Transactional(readOnly = true)
    public Optional<Usuario> validarLogin(String email, String password) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(email);
        
        // Compara si el usuario existe y si la contraseña (texto plano) coincide
        if (usuarioOpt.isPresent() && usuarioOpt.get().getPassword().equals(password)) {
            return usuarioOpt;
        }
        return Optional.empty();
    }
}