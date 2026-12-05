
package uts.edu.java.corte3.servicio;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uts.edu.java.corte3.modelo.Producto;
import uts.edu.java.corte3.repositorio.ProductoRepositorio;

@Service
public class ProductoServicio {

    @Autowired
    private ProductoRepositorio productoRepositorio;

    public List<Producto> listarProductos() {
        return productoRepositorio.findAll();
    }

    public Producto buscarPorCodigo(Integer codigo) {
        return productoRepositorio.findById(codigo).orElse(null);
    }

    public Producto guardarProducto(Producto producto) {
        return productoRepositorio.save(producto);
    }

    public void eliminarProducto(Integer codigo) {
        productoRepositorio.deleteById(codigo);
    }
}
