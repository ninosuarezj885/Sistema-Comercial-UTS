
package uts.edu.java.corte3.seguridad;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsPasswordService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import uts.edu.java.corte3.modelo.Usuario;
import uts.edu.java.corte3.repositorio.UsuarioRepositorio;

@Service
public class ActualizarClaveUsuario
        implements UserDetailsPasswordService {

    private final UsuarioRepositorio usuarioRepositorio;

    public ActualizarClaveUsuario(
            UsuarioRepositorio usuarioRepositorio) {
        this.usuarioRepositorio = usuarioRepositorio;
    }

    @Override
    public UserDetails updatePassword(
            UserDetails user,
            String newPassword) {

        Usuario usuario = usuarioRepositorio
                .findByNombreUsuario(user.getUsername());

        if (usuario == null) {
            throw new UsernameNotFoundException(
                    "No se encontró el usuario para actualizar su contraseña.");
        }

        // Guarda la nueva contraseña, que Spring Security ya entrega cifrada.
        usuario.setClave(newPassword);
        usuarioRepositorio.save(usuario);

        return User.withUserDetails(user)
                .password(newPassword)
                .build();
    }
}
