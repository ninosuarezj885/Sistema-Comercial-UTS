package uts.edu.java.corte3.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AppController {

    @GetMapping("/home")
    public String home(Model model) {
        model.addAttribute("titulo", "Panel Principal - Sistema Corte 3");
        return "home";
    }
}
