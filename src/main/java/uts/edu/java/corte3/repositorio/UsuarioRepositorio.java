package uts.edu.java.corte3.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uts.edu.java.corte3.modelo.Usuario;

@Repository
public interface UsuarioRepositorio extends JpaRepository<Usuario, Integer> {

    Usuario findByNombreUsuarioAndClave(String nombreUsuario, String clave);

    public Usuario findByNombreUsuario(String nombreUsuario);
}