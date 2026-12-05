
package uts.edu.java.corte3.repositorio;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uts.edu.java.corte3.modelo.DetalleVenta;

@Repository
public interface DetalleVentaRepositorio extends JpaRepository<DetalleVenta, Integer> {

    List<DetalleVenta> findByVentaId(Integer idVenta);

}

