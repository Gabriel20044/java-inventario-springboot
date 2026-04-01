// src/main/java/pe/edu/cibertec/controller/HomeController.java
package pe.edu.cibertec.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "redirect:/auth/login"; // redirige al login
    }
    
    @GetMapping("/security/index")
    public String usuarioIndex() {
        return "security/index"; // templates/admin/dashboard.html
    }    
}


