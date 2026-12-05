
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
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo")
    private Integer codigo;

    @Column(name = "nombre", nullable = false, length = 255)
    private String nombre;

    @ManyToOne
    @JoinColumn(name = "nitproveedor", referencedColumnName = "nit",
                nullable = false)
    private Proveedor proveedor;

    @Column(name = "precio_compra", nullable = false)
    private Double precioCompra;

    @Column(name = "iva", nullable = false)
    private Double iva;

    @Column(name = "precio_venta", nullable = false)
    private Double precioVenta;

    public Producto() {
    }

    public Producto(Integer codigo, String nombre, Proveedor proveedor,
                    Double precioCompra, Double iva, Double precioVenta) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.proveedor = proveedor;
        this.precioCompra = precioCompra;
        this.iva = iva;
        this.precioVenta = precioVenta;
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public Double getPrecioCompra() {
        return precioCompra;
    }

    public void setPrecioCompra(Double precioCompra) {
        this.precioCompra = precioCompra;
    }

    public Double getIva() {
        return iva;
    }

    public void setIva(Double iva) {
        this.iva = iva;
    }

    public Double getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(Double precioVenta) {
        this.precioVenta = precioVenta;
    }
}
