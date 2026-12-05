
package uts.edu.java.corte3.servicio;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uts.edu.java.corte3.modelo.Cliente;
import uts.edu.java.corte3.repositorio.ClienteRepositorio;

@Service
public class ClienteServicio {

    @Autowired
    private ClienteRepositorio clienteRepositorio;

    public List<Cliente> listarClientes() {
        return clienteRepositorio.findAll();
    }

    public Cliente buscarPorCedula(Integer cedula) {
        return clienteRepositorio.findById(cedula).orElse(null);
    }

    public Cliente guardarCliente(Cliente cliente) {
        return clienteRepositorio.save(cliente);
    }

    public void eliminarCliente(Integer cedula) {
        clienteRepositorio.deleteById(cedula);
    }
}
