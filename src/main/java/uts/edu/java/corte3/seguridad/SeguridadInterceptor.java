
package uts.edu.java.corte3.seguridad;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import uts.edu.java.corte3.modelo.Usuario;

@Component
public class SeguridadInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        HttpSession session = request.getSession(false);

        if (session == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return false;
        }

        Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

        if (usuario == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return false;
        }

        String tipoUsuario = usuario.getTipoUsuario();

        String ruta = request.getRequestURI()
                .substring(request.getContextPath().length());

        boolean esAdministrador =
                "Administrador".equalsIgnoreCase(tipoUsuario);

        boolean esVendedor =
                "Vendedor".equalsIgnoreCase(tipoUsuario);

        if (!esAdministrador && !esVendedor) {
            response.sendError(403, "Tipo de usuario no autorizado.");
            return false;
        }

        if (esVendedor) {

            // El vendedor puede cambiar su propia contraseña,
            // pero no administrar otros usuarios.
            if (ruta.startsWith("/usuarios")
                    && !ruta.equals("/usuarios/cambiar-clave")) {

                response.sendError(403,
                        "No tienes permisos para administrar usuarios.");
                return false;
            }

            if (ruta.startsWith("/proveedores")
                    || ruta.startsWith("/reportes")) {

                response.sendError(403,
                        "No tienes permisos para acceder a esta sección.");
                return false;
            }

            if (ruta.startsWith("/productos")
                    && (ruta.contains("/editar")
                    || ruta.contains("/eliminar")
                    || ruta.contains("/guardar")
                    || ruta.contains("/nuevo"))) {

                response.sendError(403,
                        "No tienes permisos para administrar productos.");
                return false;
            }

            if (ruta.startsWith("/clientes")
                    && (ruta.contains("/editar")
                    || ruta.contains("/eliminar"))) {

                response.sendError(403,
                        "No tienes permisos para modificar clientes.");
                return false;
            }

            if (ruta.contains("/editar")
                    || ruta.contains("/eliminar")) {

                response.sendError(403,
                        "No tienes permisos para realizar esta modificación.");
                return false;
            }
        }

        return true;
    }
}
