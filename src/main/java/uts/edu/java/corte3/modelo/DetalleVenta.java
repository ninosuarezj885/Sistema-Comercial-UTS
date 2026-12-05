
package uts.edu.java.corte3.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "detalleventa")
public class DetalleVenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "`idVenta`", referencedColumnName = "id",
                nullable = false)
    private Venta venta;

    @ManyToOne
    @JoinColumn(name = "`idProducto`", referencedColumnName = "codigo",
                nullable = false)
    private Producto producto;

    @Column(name = "`cantidadProducto`", nullable = false)
    private Integer cantidadProducto;

    @Column(name = "`valorVenta`", nullable = false)
    private Double valorVenta;

    @Column(name = "`valorIva`", nullable = false)
    private Double valorIva;

    @Column(name = "`valorTotal`", nullable = false)
    private Double valorTotal;

    public DetalleVenta() {
    }

    public DetalleVenta(Integer id, Venta venta, Producto producto,
                        Integer cantidadProducto, Double valorVenta,
                        Double valorIva, Double valorTotal) {
        this.id = id;
        this.venta = venta;
        this.producto = producto;
        this.cantidadProducto = cantidadProducto;
        this.valorVenta = valorVenta;
        this.valorIva = valorIva;
        this.valorTotal = valorTotal;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Venta getVenta() {
        return venta;
    }

    public void setVenta(Venta venta) {
        this.venta = venta;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Integer getCantidadProducto() {
        return cantidadProducto;
    }

    public void setCantidadProducto(Integer cantidadProducto) {
        this.cantidadProducto = cantidadProducto;
    }

    public Double getValorVenta() {
        return valorVenta;
    }

    public void setValorVenta(Double valorVenta) {
        this.valorVenta = valorVenta;
    }

    public Double getValorIva() {
        return valorIva;
    }

    public void setValorIva(Double valorIva) {
        this.valorIva = valorIva;
    }

    public Double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(Double valorTotal) {
        this.valorTotal = valorTotal;
    }
}
