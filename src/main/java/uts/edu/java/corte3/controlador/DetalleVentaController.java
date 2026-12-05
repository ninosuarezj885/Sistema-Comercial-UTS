
package uts.edu.java.corte3.controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import uts.edu.java.corte3.servicio.DetalleVentaServicio;

@Controller
@RequestMapping("/detalleventas")
public class DetalleVentaController {

    @Autowired
    private DetalleVentaServicio detalleVentaServicio;

    @GetMapping
    public String listarDetalles(Model model) {
        model.addAttribute("detalles", detalleVentaServicio.listarDetalles());
        return "detalleventa/detalleventa";
    }
}
