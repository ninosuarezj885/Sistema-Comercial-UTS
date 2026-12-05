package uts.edu.java.corte3.servicio;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import uts.edu.java.corte3.modelo.Venta;
import uts.edu.java.corte3.repositorio.VentaRepositorio;

@Service
public class VentaServicio {

    @Autowired
    private VentaRepositorio ventaRepositorio;

    public List<Venta> listarVentas() {
        return ventaRepositorio.findAll();
    }

    public Venta buscarPorId(Integer id) {
        return ventaRepositorio.findById(id).orElse(null);
    }

    public Venta guardarVenta(Venta venta) {
        return ventaRepositorio.save(venta);
    }

    public void eliminarVenta(Integer id) {
        ventaRepositorio.deleteById(id);
    }
}