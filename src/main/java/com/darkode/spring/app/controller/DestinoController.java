package com.darkode.spring.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DestinoController {

    @GetMapping("/destinos/arequipa")
    public String arequipa() {
        return "pagina10"; // -> templates/pagina10.html
    }

    @GetMapping("/destinos/cusco")
    public String cusco() {
        return "pagina11"; // -> templates/pagina11.html
    }

    @GetMapping("/destinos/huaraz")
    public String huaraz() {
        return "pagina12"; // -> templates/pagina12.html
    }

    @GetMapping("/destinos/oxapampa")
    public String oxapampa() {
        return "pagina13"; // -> templates/pagina13.html
    }

    @GetMapping("/destinos/puno")
    public String puno() {
        return "pagina14"; // -> templates/pagina14.html
    }

    @GetMapping("/destinos/paracas")
    public String paracas() {
        return "pagina15"; // -> templates/pagina15.html
    }
}
