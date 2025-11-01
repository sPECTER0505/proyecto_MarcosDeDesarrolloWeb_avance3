package com.darkode.spring.app.controller;

import com.darkode.spring.app.model.Reserva;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AppController {

    @GetMapping("/")
    public String home() {
        return "pagina1"; // página de inicio
    }

    @GetMapping("/pagina1")
    public String pagina1() { return "pagina1"; }

    @GetMapping("/pagina2")
    public String pagina2() { return "pagina2"; }

    @GetMapping("/pagina3")
    public String pagina3() { return "pagina3"; }
    
    // PÁGINAS DE FORMULARIO DE RESERVA (INCLUYEN OBJETO RESERVA Y MODELO)
    
    // Página de Formulario: Ruta Sur Andina
    @GetMapping("/pagina5")
    public String pagina5(Model model) { 
        // Inyecta el objeto Reserva vacío para que el formulario funcione
        model.addAttribute("reserva", new Reserva()); 
        return "pagina5"; 
    }

    // Página de Formulario: Cordillera y Naturaleza
    @GetMapping("/pagina6")
    public String pagina6(Model model) { 
        model.addAttribute("reserva", new Reserva()); 
        return "pagina6"; 
    }

    // Página de Formulario: Pacífico Sur
    @GetMapping("/pagina7")
    public String pagina7(Model model) { 
        model.addAttribute("reserva", new Reserva()); 
        return "pagina7"; 
    }

    // Página de Formulario: Aventura Amazónica
    @GetMapping("/pagina8")
    public String pagina8(Model model) { 
        model.addAttribute("reserva", new Reserva()); 
        return "pagina8"; 
    }
    
    // FIN PÁGINAS DE FORMULARIO
    
    @GetMapping("/pagina9")
    public String pagina9() { return "pagina9"; }

    @GetMapping("/pagina10")
    public String pagina10() { return "pagina10"; }

    @GetMapping("/pagina11")
    public String pagina11() { return "pagina11"; }

    @GetMapping("/pagina12")
    public String pagina12() { return "pagina12"; }

    @GetMapping("/pagina13")
    public String pagina13() { return "pagina13"; }

    @GetMapping("/pagina14")
    public String pagina14() { return "pagina14"; }

    @GetMapping("/pagina15")
    public String pagina15() { return "pagina15"; }

    @GetMapping("/pagina16")
    public String pagina16() { return "pagina16"; }

    @GetMapping("/pagina17")
    public String pagina17() { return "pagina17"; }
    
    @GetMapping("/pagina18")
    public String pagina18() { return "pagina18"; }
    
    @GetMapping("/pagina19")
    public String pagina19() { return "pagina19"; }
}