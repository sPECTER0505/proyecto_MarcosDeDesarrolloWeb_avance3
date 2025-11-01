package com.darkode.spring.app.controller;

import com.darkode.spring.app.model.Usuario;
import com.darkode.spring.app.service.UsuarioService;
import jakarta.validation.Valid;
import jakarta.servlet.http.HttpSession; 
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class UsuarioController {

    private final UsuarioService usuarioService;

    // Inyección del servicio
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // --- REGISTRO ---
    @GetMapping("/register")
    public String mostrarRegistro(Model model) {
        if (!model.containsAttribute("usuario")) {
            model.addAttribute("usuario", new Usuario());
        }
        return "register";
    }

    @PostMapping("/register")
    // ⬇️ CORRECCIÓN: Se eliminó el argumento 'Model model' para evitar el error 400 Bad Request
    public String procesarRegistro(@Valid @ModelAttribute("usuario") Usuario usuario,
                                   BindingResult bindingResult,
                                   @RequestParam String confirmPassword,
                                   RedirectAttributes redirectAttributes) {
        
        if (bindingResult.hasErrors()) {
            return "register";
        }
        // Usamos el 'bindingResult' para añadir el error de confirmación y que Thymeleaf lo muestre.
        if (!usuario.getPassword().equals(confirmPassword)) {
            bindingResult.rejectValue("password", "error.password", "Las contraseñas no coinciden.");
            return "register";
        }
        
        if (usuarioService.registrarUsuario(usuario)) {
            redirectAttributes.addFlashAttribute("success", "Registro exitoso. ¡Ahora puedes iniciar sesión!");
            return "redirect:/login";
        } else {
            // Error: El email ya existe
            bindingResult.rejectValue("email", "error.email", "El email ya está registrado.");
            return "register";
        }
    }

    // --- LOGIN ---
    @GetMapping("/login")
    public String mostrarLogin(Model model) {
        return "login";
    }
    
    // Procesamiento del Login (Manual, sin Spring Security)
    @PostMapping("/login")
    public String procesarLogin(@RequestParam String username, // name="username" del formulario (Email)
                                @RequestParam String password,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {
        
        return usuarioService.validarLogin(username, password).map(usuario -> {
            // Login Exitoso: Guardar en sesión y redirigir
            session.setAttribute("usuarioId", usuario.getId());
            session.setAttribute("usuarioNombre", usuario.getNombre());
            return "redirect:/pagina1"; 
        }).orElseGet(() -> {
            // Login Fallido
            redirectAttributes.addFlashAttribute("error", "Credenciales incorrectas.");
            return "redirect:/login";
        });
    }
}