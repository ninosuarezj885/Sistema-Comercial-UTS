
package uts.edu.java.corte3.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "cliente")
public class Cliente {

    @Id
    @Column(name = "cedula")
    private Integer cedula;

    @Column(name = "nombrecompleto", nullable = false, length = 60)
    private String nombrecompleto;

    @Column(name = "direccion", length = 60)
    private String direccion;

    @Column(name = "telefono", length = 17)
    private String telefono;

    @Column(name = "correo", length = 100)
    private String correo;

    public Cliente() {
    }

    public Cliente(Integer cedula, String nombrecompleto,
                   String direccion, String telefono, String correo) {
        this.cedula = cedula;
        this.nombrecompleto = nombrecompleto;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
    }

    public Integer getCedula() {
        return cedula;
    }

    public void setCedula(Integer cedula) {
        this.cedula = cedula;
    }

    public String getNombrecompleto() {
        return nombrecompleto;
    }

    public void setNombrecompleto(String nombrecompleto) {
        this.nombrecompleto = nombrecompleto;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
}
