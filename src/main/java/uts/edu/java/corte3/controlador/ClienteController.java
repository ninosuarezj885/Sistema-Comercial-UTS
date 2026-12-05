
package uts.edu.java.corte3.controlador;
      
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import uts.edu.java.corte3.modelo.Cliente;
import uts.edu.java.corte3.servicio.ClienteServicio;

@Controller
public class ClienteController {

    @Autowired
    private ClienteServicio clienteServicio;

    @GetMapping("/clientes")
    public String listarClientes(Model model) {
        model.addAttribute("clientes", clienteServicio.listarClientes());
        return "cliente/cliente";
    }

    @GetMapping("/clientes/nuevo")
    public String nuevoCliente() {
        return "cliente/formulario";
    }

    @PostMapping("/clientes/guardar")
    public String guardarCliente(
            @RequestParam("cedula") Integer cedula,
            @RequestParam("nombrecompleto") String nombrecompleto,
            @RequestParam(value = "direccion", required = false) String direccion,
            @RequestParam(value = "telefono", required = false) String telefono,
            @RequestParam(value = "correo", required = false) String correo) {

        Cliente cliente = new Cliente(
                cedula, nombrecompleto, direccion, telefono, correo
        );

        clienteServicio.guardarCliente(cliente);

        return "redirect:/clientes";
    }

    @GetMapping("/clientes/editar/{cedula}")
    public String editarCliente(@PathVariable Integer cedula, Model model) {
        Cliente cliente = clienteServicio.buscarPorCedula(cedula);

        if (cliente == null) {
            return "redirect:/clientes";
        }

        model.addAttribute("cliente", cliente);
        return "cliente/formulario";
    }

    @GetMapping("/clientes/eliminar/{cedula}")
    public String eliminarCliente(@PathVariable Integer cedula) {
        clienteServicio.eliminarCliente(cedula);
        return "redirect:/clientes";
    }
}
