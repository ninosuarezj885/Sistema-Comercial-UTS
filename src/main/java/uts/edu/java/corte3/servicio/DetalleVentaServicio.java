package uts.edu.java.corte3.servicio;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import uts.edu.java.corte3.modelo.DetalleVenta;
import uts.edu.java.corte3.repositorio.DetalleVentaRepositorio;

@Service
public class DetalleVentaServicio {

    @Autowired
    private DetalleVentaRepositorio detalleVentaRepositorio;

    public List<DetalleVenta> listarDetalles() {
        return detalleVentaRepositorio.findAll();
    }

    public List<DetalleVenta> listarPorVenta(Integer idVenta) {
        return detalleVentaRepositorio.findByVentaId(idVenta);
    }

    public DetalleVenta guardarDetalle(DetalleVenta detalle) {
        return detalleVentaRepositorio.save(detalle);
    }

    public void eliminarDetalle(Integer id) {
        detalleVentaRepositorio.deleteById(id);
    }
}