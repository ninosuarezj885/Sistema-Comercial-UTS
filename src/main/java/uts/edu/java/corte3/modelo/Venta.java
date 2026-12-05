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
@Table(name = "venta")
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "`cedulaCliente`", referencedColumnName = "cedula",
                nullable = false)
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "`idUsuario`", nullable = false)
    private Usuario usuario;

    @Column(name = "`valorVenta`", nullable = false)
    private Double valorVenta;

    @Column(name = "`ivaVenta`", nullable = false)
    private Double ivaVenta;

    @Column(name = "`totalVenta`", nullable = false)
    private Double totalVenta;

    public Venta() {
    }

    public Venta(Integer id, Cliente cliente, Usuario usuario,
                 Double valorVenta, Double ivaVenta, Double totalVenta) {
        this.id = id;
        this.cliente = cliente;
        this.usuario = usuario;
        this.valorVenta = valorVenta;
        this.ivaVenta = ivaVenta;
        this.totalVenta = totalVenta;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Double getValorVenta() {
        return valorVenta;
    }

    public void setValorVenta(Double valorVenta) {
        this.valorVenta = valorVenta;
    }

    public Double getIvaVenta() {
        return ivaVenta;
    }

    public void setIvaVenta(Double ivaVenta) {
        this.ivaVenta = ivaVenta;
    }

    public Double getTotalVenta() {
        return totalVenta;
    }

    public void setTotalVenta(Double totalVenta) {
        this.totalVenta = totalVenta;
    }
}