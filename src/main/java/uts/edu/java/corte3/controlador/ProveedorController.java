
package uts.edu.java.corte3.controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import uts.edu.java.corte3.modelo.Proveedor;
import uts.edu.java.corte3.servicio.ProveedorServicio;

@Controller
public class ProveedorController {

    @Autowired
    private ProveedorServicio proveedorServicio;

    @GetMapping("/proveedores")
    public String listarProveedores(Model model) {
        model.addAttribute("proveedores", proveedorServicio.listarProveedores());
        return "proveedor/proveedor";
    }

    @GetMapping("/proveedores/nuevo")
    public String nuevoProveedor() {
        return "proveedor/formulario";
    }

    @PostMapping("/proveedores/guardar")
    public String guardarProveedor(
            @RequestParam("nit") Integer nit,
            @RequestParam("nombre") String nombre,
            @RequestParam(value = "direccion", required = false) String direccion,
            @RequestParam(value = "ciudad", required = false) String ciudad,
            @RequestParam(value = "telefono", required = false) String telefono) {

        Proveedor proveedor = new Proveedor(
                nit, nombre, direccion, ciudad, telefono
        );

        proveedorServicio.guardarProveedor(proveedor);

        return "redirect:/proveedores";
    }

    @GetMapping("/proveedores/editar/{nit}")
    public String editarProveedor(@PathVariable Integer nit, Model model) {
        Proveedor proveedor = proveedorServicio.buscarPorNit(nit);

        if (proveedor == null) {
            return "redirect:/proveedores";
        }

        model.addAttribute("proveedor", proveedor);
        return "proveedor/formulario";
    }

    @GetMapping("/proveedores/eliminar/{nit}")
    public String eliminarProveedor(@PathVariable Integer nit) {
        proveedorServicio.eliminarProveedor(nit);
        return "redirect:/proveedores";
    }
}
