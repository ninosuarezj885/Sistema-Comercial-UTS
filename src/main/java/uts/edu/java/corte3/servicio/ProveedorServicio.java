
package uts.edu.java.corte3.servicio;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uts.edu.java.corte3.modelo.Proveedor;
import uts.edu.java.corte3.repositorio.ProveedorRepositorio;

@Service
public class ProveedorServicio {

    @Autowired
    private ProveedorRepositorio proveedorRepositorio;

    public List<Proveedor> listarProveedores() {
        return proveedorRepositorio.findAll();
    }

    public Proveedor buscarPorNit(Integer nit) {
        return proveedorRepositorio.findById(nit).orElse(null);
    }

    public Proveedor guardarProveedor(Proveedor proveedor) {
        return proveedorRepositorio.save(proveedor);
    }

    public void eliminarProveedor(Integer nit) {
        proveedorRepositorio.deleteById(nit);
    }

    public Object listar() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
