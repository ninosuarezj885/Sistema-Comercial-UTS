
package uts.edu.java.corte3.controlador;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import uts.edu.java.corte3.modelo.Cliente;
import uts.edu.java.corte3.modelo.DetalleVenta;
import uts.edu.java.corte3.modelo.Producto;
import uts.edu.java.corte3.modelo.Usuario;
import uts.edu.java.corte3.modelo.Venta;
import uts.edu.java.corte3.servicio.ClienteServicio;
import uts.edu.java.corte3.servicio.DetalleVentaServicio;
import uts.edu.java.corte3.servicio.ProductoServicio;
import uts.edu.java.corte3.servicio.UsuarioServicio;
import uts.edu.java.corte3.servicio.VentaServicio;

@Controller
@RequestMapping("/ventas")
public class VentaController {

    @Autowired
    private VentaServicio ventaServicio;

    @Autowired
    private ClienteServicio clienteServicio;

    @Autowired
    private ProductoServicio productoServicio;

    @Autowired
    private DetalleVentaServicio detalleVentaServicio;

    @Autowired
    private UsuarioServicio usuarioServicio;

    @GetMapping
    public String listarVentas(Model model) {

        model.addAttribute("ventas", ventaServicio.listarVentas());

        return "venta/venta";
    }

    @GetMapping("/nueva")
    public String nuevaVenta(Model model) {

        model.addAttribute("clientes", clienteServicio.listarClientes());
        model.addAttribute("productos", productoServicio.listarProductos());

        return "venta/formulario";
    }

    @PostMapping("/guardar")
    @Transactional
    public String guardarVenta(
            @RequestParam("cedulaCliente") Integer cedulaCliente,
            @RequestParam("idProductos") List<Integer> idProductos,
            @RequestParam("cantidades") List<Integer> cantidades,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        try {

            if (idProductos.size() != cantidades.size()) {
                redirectAttributes.addFlashAttribute(
                        "error", "Los productos y las cantidades no coinciden.");
                return "redirect:/ventas/nueva";
            }

            Cliente cliente = clienteServicio.buscarPorCedula(cedulaCliente);

            Usuario usuario = null;

            if (authentication != null) {
                usuario = usuarioServicio.buscarPorNombreUsuario(
                        authentication.getName());
            }

            if (cliente == null || usuario == null) {
                redirectAttributes.addFlashAttribute(
                        "error", "No se encontró el cliente o el usuario autenticado.");
                return "redirect:/ventas/nueva";
            }

            List<DetalleVenta> detalles = new ArrayList<>();

            double subtotalVenta = 0;
            double ivaVenta = 0;
            double totalVenta = 0;

            for (int i = 0; i < idProductos.size(); i++) {

                Integer cantidad = cantidades.get(i);

                if (cantidad == null || cantidad < 0) {
                    redirectAttributes.addFlashAttribute(
                            "error", "Las cantidades no pueden ser negativas.");
                    return "redirect:/ventas/nueva";
                }

                if (cantidad == 0) {
                    continue;
                }

                Producto producto = productoServicio.buscarPorCodigo(
                        idProductos.get(i));

                if (producto == null) {
                    redirectAttributes.addFlashAttribute(
                            "error", "Uno de los productos seleccionados no existe.");
                    return "redirect:/ventas/nueva";
                }

                double precioUnitario = producto.getPrecioVenta();
                double porcentajeIva = producto.getIva();

                double subtotalProducto = precioUnitario * cantidad;
                double ivaProducto = subtotalProducto * porcentajeIva / 100.0;
                double totalProducto = subtotalProducto + ivaProducto;

                subtotalProducto = Math.round(subtotalProducto * 100.0) / 100.0;
                ivaProducto = Math.round(ivaProducto * 100.0) / 100.0;
                totalProducto = Math.round(totalProducto * 100.0) / 100.0;

                DetalleVenta detalle = new DetalleVenta();

                detalle.setProducto(producto);
                detalle.setCantidadProducto(cantidad);
                detalle.setValorVenta(subtotalProducto);
                detalle.setValorIva(ivaProducto);
                detalle.setValorTotal(totalProducto);

                detalles.add(detalle);

                subtotalVenta += subtotalProducto;
                ivaVenta += ivaProducto;
                totalVenta += totalProducto;
            }

            if (detalles.isEmpty()) {
                redirectAttributes.addFlashAttribute(
                        "error", "Debes seleccionar al menos un producto.");
                return "redirect:/ventas/nueva";
            }

            Venta venta = new Venta();

            venta.setCliente(cliente);
            venta.setUsuario(usuario);
            venta.setValorVenta(Math.round(subtotalVenta * 100.0) / 100.0);
            venta.setIvaVenta(Math.round(ivaVenta * 100.0) / 100.0);
            venta.setTotalVenta(Math.round(totalVenta * 100.0) / 100.0);

            venta = ventaServicio.guardarVenta(venta);

            for (DetalleVenta detalle : detalles) {
                detalle.setVenta(venta);
                detalleVentaServicio.guardarDetalle(detalle);
            }

            redirectAttributes.addFlashAttribute(
                    "mensaje", "La venta se registró correctamente.");

            return "redirect:/ventas";

        } catch (Exception e) {

            e.printStackTrace();

            redirectAttributes.addFlashAttribute(
                    "error", "No fue posible registrar la venta. Verifica los datos.");

            return "redirect:/ventas/nueva";
        }
    }
}
