
package uts.edu.java.corte3.servicio;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import uts.edu.java.corte3.modelo.Usuario;
import uts.edu.java.corte3.repositorio.UsuarioRepositorio;

@Service
public class UsuarioServicio {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    public Usuario autenticar(String nombreUsuario, String clave) {
        return usuarioRepositorio.findByNombreUsuarioAndClave(
                nombreUsuario, clave);
    }

    public List<Usuario> listarUsuarios() {
        return usuarioRepositorio.findAll();
    }

    public Usuario guardarUsuario(Usuario usuario) {
        return usuarioRepositorio.save(usuario);
    }

    public Usuario buscarPorNombreUsuario(String nombreUsuario) {
        return usuarioRepositorio.findByNombreUsuario(nombreUsuario);
    }

    public boolean cambiarClave(String nombreUsuario, String claveActual,
                                String claveNueva) {

        Usuario usuario = usuarioRepositorio.findByNombreUsuarioAndClave(
                nombreUsuario, claveActual);

        if (usuario == null) {
            return false;
        }

        usuario.setClave(claveNueva);
        usuarioRepositorio.save(usuario);

        return true;
    }
}
