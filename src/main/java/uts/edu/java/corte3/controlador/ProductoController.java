
package uts.edu.java.corte3.controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import uts.edu.java.corte3.modelo.Producto;
import uts.edu.java.corte3.modelo.Proveedor;
import uts.edu.java.corte3.servicio.ProductoServicio;
import uts.edu.java.corte3.servicio.ProveedorServicio;

@Controller
public class ProductoController {

    @Autowired
    private ProductoServicio productoServicio;

    @Autowired
    private ProveedorServicio proveedorServicio;

    @GetMapping("/productos")
    public String listarProductos(Model model) {
        model.addAttribute("productos", productoServicio.listarProductos());
        return "producto/producto";
    }

    @GetMapping("/productos/nuevo")
    public String nuevoProducto(Model model) {
        model.addAttribute("proveedores",
                proveedorServicio.listarProveedores());

        return "producto/formulario";
    }

    @PostMapping("/productos/guardar")
    public String guardarProducto(
            @RequestParam(value = "codigo", required = false) Integer codigo,
            @RequestParam("nombre") String nombre,
            @RequestParam("nitproveedor") Integer nitproveedor,
            @RequestParam("precioCompra") Double precioCompra,
            @RequestParam("iva") Double iva,
            @RequestParam("precioVenta") Double precioVenta) {

        Proveedor proveedor =
                proveedorServicio.buscarPorNit(nitproveedor);

        if (proveedor == null) {
            return "redirect:/productos/nuevo";
        }

        Producto producto;

        if (codigo != null) {
            producto = productoServicio.buscarPorCodigo(codigo);

            if (producto == null) {
                return "redirect:/productos";
            }
        } else {
            producto = new Producto();
        }

        producto.setNombre(nombre);
        producto.setProveedor(proveedor);
        producto.setPrecioCompra(precioCompra);
        producto.setIva(iva);
        producto.setPrecioVenta(precioVenta);

        productoServicio.guardarProducto(producto);

        return "redirect:/productos";
    }

    @GetMapping("/productos/editar/{codigo}")
    public String editarProducto(
            @PathVariable Integer codigo,
            Model model) {

        Producto producto =
                productoServicio.buscarPorCodigo(codigo);

        if (producto == null) {
            return "redirect:/productos";
        }

        model.addAttribute("producto", producto);
        model.addAttribute("proveedores",
                proveedorServicio.listarProveedores());

        return "producto/formulario";
    }

    @GetMapping("/productos/eliminar/{codigo}")
    public String eliminarProducto(
            @PathVariable Integer codigo) {

        productoServicio.eliminarProducto(codigo);

        return "redirect:/productos";
    }
}
