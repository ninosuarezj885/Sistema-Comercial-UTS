
package uts.edu.java.corte3.controlador;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import uts.edu.java.corte3.modelo.Usuario;
import uts.edu.java.corte3.servicio.UsuarioServicio;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioServicio usuarioServicio;

    @GetMapping
    public String listarUsuarios(Model model) {
        model.addAttribute("usuarios", usuarioServicio.listarUsuarios());
        return "usuario/usuario";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "usuario/formulario";
    }

    @PostMapping("/guardar")
    public String guardarUsuario(Usuario usuario) {
        usuarioServicio.guardarUsuario(usuario);
        return "redirect:/usuarios";
    }

    @GetMapping("/cambiar-clave")
    public String mostrarCambiarClave(HttpSession session) {
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

        if (usuario == null) {
            return "redirect:/login";
        }

        return "usuario/cambiar-clave";
    }

    @PostMapping("/cambiar-clave")
    public String cambiarClave(
            @RequestParam String claveActual,
            @RequestParam String claveNueva,
            @RequestParam String confirmarClave,
            HttpSession session,
            Model model) {

        Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

        if (usuario == null) {
            return "redirect:/login";
        }

        if (claveActual.isBlank() || claveNueva.isBlank()
                || confirmarClave.isBlank()) {
            model.addAttribute("error", "Todos los campos son obligatorios.");
            return "usuario/cambiar-clave";
        }

        if (!claveNueva.equals(confirmarClave)) {
            model.addAttribute("error", "Las contraseñas nuevas no coinciden.");
            return "usuario/cambiar-clave";
        }

        if (claveNueva.equals(claveActual)) {
            model.addAttribute("error",
                    "La nueva contraseña debe ser diferente a la actual.");
            return "usuario/cambiar-clave";
        }

        boolean cambioExitoso = usuarioServicio.cambiarClave(
                usuario.getNombreUsuario(), claveActual, claveNueva);

        if (!cambioExitoso) {
            model.addAttribute("error", "La contraseña actual es incorrecta.");
            return "usuario/cambiar-clave";
        }

        usuario.setClave(claveNueva);
        session.setAttribute("usuarioLogueado", usuario);

        model.addAttribute("mensaje",
                "Tu contraseña fue actualizada correctamente.");

        return "usuario/cambiar-clave";
    }
}
