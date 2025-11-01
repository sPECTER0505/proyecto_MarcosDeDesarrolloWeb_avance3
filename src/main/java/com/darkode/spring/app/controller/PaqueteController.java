package com.darkode.spring.app.controller;

import com.darkode.spring.app.model.Paquete;
import com.darkode.spring.app.service.PaqueteService;
import com.darkode.spring.app.model.Reserva;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.Optional; // ⬅️ CORRECCIÓN: Importación añadida

@Controller
@RequestMapping("/paquetes")
public class PaqueteController {

    @Autowired
    private PaqueteService paqueteService;
    
    /**
     * Muestra el detalle del paquete (pagina16, 17, etc.) y prepara el objeto Reserva.
     * Esto resuelve el flujo: Detalle (pagina16) -> Formulario (pagina5).
     */
    @GetMapping("/{id}")
    public String mostrarDetalleOFormulario(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        
        // 1. Buscamos el paquete en la BD
        Optional<Paquete> paqueteOpt = paqueteService.buscarPorId(id);

        if (paqueteOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Paquete no encontrado.");
            return "redirect:/pagina1"; 
        }

        // 2. Pasamos el paquete a la vista de detalle
        model.addAttribute("paqueteDetalle", paqueteOpt.get());
        
        // 3. Pasamos el objeto Reserva vacío (para las páginas 5-8, si este controlador las manejara)
        model.addAttribute("reserva", new Reserva()); 

        // 4. Devolvemos la página de DETALLE correcta
        if (id == 1L) return "pagina16";
        if (id == 2L) return "pagina17";
        if (id == 3L) return "pagina18";
        if (id == 4L) return "pagina19"; // Asumiendo que tienes hasta 4 paquetes

        // Fallback si el ID es otro
        redirectAttributes.addFlashAttribute("error", "Detalle de paquete no válido.");
        return "redirect:/pagina1";
    }
}