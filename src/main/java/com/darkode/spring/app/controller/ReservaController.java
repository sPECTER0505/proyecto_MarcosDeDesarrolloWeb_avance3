package com.darkode.spring.app.controller;

import com.darkode.spring.app.model.Reserva;
import com.darkode.spring.app.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ReservaController {

    // ⬇️ SE ELIMINA EL @Autowired en el campo ⬇️
    private final ReservaService reservaService;

    // ⬇️ SE AÑADE LA INYECCIÓN POR CONSTRUCTOR (CRÍTICO) ⬇️
    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }
    // ⬆️ INYECCIÓN POR CONSTRUCTOR ⬆️

    // C - PROCESAR CREACIÓN DE RESERVA
    @PostMapping("/reservar") 
    public String guardarReserva(@Valid @ModelAttribute("reserva") Reserva reserva, 
                                 BindingResult result,
                                 RedirectAttributes redirectAttributes,
                                 Model model) { 
        
        int pageNumber = getPageNumber(reserva.getPaquete());
        String pagePath = "pagina" + pageNumber;

        // 1. Si hay errores de validación, retorna la vista directamente
        if (result.hasErrors()) {
            model.addAttribute("error", "Por favor, corrige los errores del formulario.");
            return pagePath; 
        }
        
        // 2. Guardar en la base de datos (Operación C: CREATE)
        try {
            // CRÍTICO: Si la inyección funcionó, esta línea se ejecutará y guardará en MySQL.
            reservaService.guardarReserva(reserva); 
            redirectAttributes.addFlashAttribute("success", "¡Reserva guardada con éxito en MySQL!");
            
            return "redirect:/" + pagePath; 

        } catch (Exception e) {
            // Error de DB
            redirectAttributes.addFlashAttribute("error", "Error interno al procesar la reserva. Vuelva a intentarlo.");
             return "redirect:/pagina3"; 
        }
    }
    
    // Helper para determinar la página de redirección
    private int getPageNumber(String paquete) {
        if (paquete == null || paquete.isEmpty()) return 3; 
        if (paquete.contains("Sur Andina")) return 5;
        if (paquete.contains("Cordillera")) return 6;
        if (paquete.contains("Pacífico")) return 7;
        if (paquete.contains("Amazonica")) return 8;
        return 3; 
    }
    
    @GetMapping("/admin/reservas")
    public String listarReservasAdmin(Model model) {
        // La lógica está en ReservaService
        return "reservas_admin"; 
    }
}