
package uts.edu.java.corte3.controlador;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import uts.edu.java.corte3.modelo.Usuario;
import uts.edu.java.corte3.servicio.UsuarioServicio;

@Controller
public class LoginController {

    @Autowired
    private UsuarioServicio usuarioServicio;

    @GetMapping({"/", "/login"})
    public String loginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String iniciarSesion(
            @RequestParam("usuario") String usuario,
            @RequestParam("clave") String clave,
            HttpSession session,
            Model model) {

        try {
            Usuario userLogged = usuarioServicio.autenticar(usuario, clave);

            if (userLogged != null) {
                session.setAttribute("usuarioLogueado", userLogged);
                return "redirect:/home";
            } else {
                model.addAttribute("error",
                        "Credenciales incorrectas. Verifique usuario y contraseña.");
                return "login";
            }

        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("error",
                    "Ocurrió un error al consultar la base de datos.");
            return "login";
        }
    }

    @GetMapping("/logout")
    public String cerrarSesion(HttpSession session, Model model) {

        session.invalidate();

        model.addAttribute("mensaje",
                "Gracias por utilizar el Sistema Comercial UTS. ¡Hasta pronto!");

        return "login";
    }
}
