
package uts.edu.java.corte3.servicio;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import uts.edu.java.corte3.modelo.Usuario;
import uts.edu.java.corte3.repositorio.UsuarioRepositorio;

@Service
public class UsuarioServicio {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Usuario autenticar(String nombreUsuario, String clave) {

        Usuario usuario = usuarioRepositorio
                .findByNombreUsuario(nombreUsuario);

        if (usuario == null) {
            return null;
        }

        if (passwordEncoder.matches(clave, usuario.getClave())) {
            return usuario;
        }

        return null;
    }

    public List<Usuario> listarUsuarios() {
        return usuarioRepositorio.findAll();
    }

    public Usuario guardarUsuario(Usuario usuario) {

        String clave = usuario.getClave();

        if (clave != null && !clave.isBlank()
                && !esClaveEncriptada(clave)) {

            usuario.setClave(passwordEncoder.encode(clave));
        }

        return usuarioRepositorio.save(usuario);
    }

    public Usuario buscarPorNombreUsuario(String nombreUsuario) {
        return usuarioRepositorio.findByNombreUsuario(nombreUsuario);
    }

    public boolean cambiarClave(String nombreUsuario,
                                String claveActual,
                                String claveNueva) {

        Usuario usuario = usuarioRepositorio
                .findByNombreUsuario(nombreUsuario);

        if (usuario == null
                || !passwordEncoder.matches(
                        claveActual, usuario.getClave())) {
            return false;
        }

        usuario.setClave(passwordEncoder.encode(claveNueva));
        usuarioRepositorio.save(usuario);

        return true;
    }

    private boolean esClaveEncriptada(String clave) {
        return clave.startsWith("$2a$")
                || clave.startsWith("$2b$")
                || clave.startsWith("$2y$");
    }
}
