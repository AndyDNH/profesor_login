package uce.edu.web.repository.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
@Entity
@Table(name = "profesor")
public class Profesor {

    @Id
    @Column(name = "profe_cedula")
    private Integer cedula;
    
    @Column(name = "profe_nombre")
    private String nombre;
    @Column(name = "profe_apellido")
    private String apellido;
    @Column(name = "profe_nacimiento")
    private LocalDate fechaNaciemiento;

    @Column(name = "profe_rol")
    private String rol;
    @Column(name = "profe_contrasenia")
    private String contrasenia;

    public Integer getCedula() {
        return cedula;
    }
    public void setCedula(Integer cedula) {
        this.cedula = cedula;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public LocalDate getFechaNaciemiento() {
        return fechaNaciemiento;
    }
    public void setFechaNaciemiento(LocalDate fechaNaciemiento) {
        this.fechaNaciemiento = fechaNaciemiento;
    }
    public String getRol() {
        return rol;
    }
    public void setRol(String rol) {
        this.rol = rol;
    }
    public String getContrasenia() {
        return contrasenia;
    }
    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }
    

    

}
