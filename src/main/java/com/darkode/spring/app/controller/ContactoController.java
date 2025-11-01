package com.darkode.spring.app.controller;

import com.darkode.spring.app.model.Contacto;
import com.darkode.spring.app.service.ContactoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ContactoController {

    @Autowired
    private ContactoService contactoService;
    
    // ⬇️ ⬇️ CORRECCIÓN CRÍTICA: Añadir el mapeo de la URL de la vista ⬇️ ⬇️
    @GetMapping("/pagina4")
    public String mostrarPagina4(Model model) {
        // Aseguramos que la vista se cargue sin requerir el /contacto
        return mostrarFormularioContacto(model);
    }

    // --- Muestra la página del formulario ---
    @GetMapping("/contacto")
    public String mostrarFormularioContacto(Model model) {
        if (!model.containsAttribute("contacto")) {
            // Envía un objeto Contacto vacío para el formulario
            model.addAttribute("contacto", new Contacto());
        }
        return "pagina4"; // Retorna el nombre de tu HTML
    }

    // --- Procesa el envío del formulario (Guarda en MySQL) ---
    @PostMapping("/contacto")
    public String procesarContacto(@Valid @ModelAttribute("contacto") Contacto contacto,
                                   BindingResult result,
                                   RedirectAttributes redirectAttributes) {

        // 1. Manejo de errores de validación (campos vacíos, email inválido)
        if (result.hasErrors()) {
            // Si la validación falla, NO redirigimos, retornamos la vista directamente
            // Esto permite que los th:errors funcionen
            return "pagina4"; 
        }

        // 2. Guardar en la base de datos
        try {
            contactoService.guardarMensaje(contacto);
            redirectAttributes.addFlashAttribute("success", "¡Mensaje enviado con éxito! Se guardó en MySQL.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al enviar el mensaje. (Error de DB)");
        }

        // 3. Redireccionar al GET /contacto para mostrar el mensaje
        return "redirect:/contacto";
    }
}