package uce.edu.ec.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "producto")
public class Producto {
    
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_producto_generator")
    @SequenceGenerator(name = "seq_producto_generator", sequenceName = "seq_producto", allocationSize = 1)
    @Id
    private Integer id;
    private String nombre;
    private String registroSanitario;
    private LocalDateTime fechaElaboracion;
    private LocalDateTime fechaCaducidad;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRegistroSanitario() {
        return registroSanitario;
    }

    public void setRegistroSanitario(String registroSanitario) {
        this.registroSanitario = registroSanitario;
    }

    public LocalDateTime getFechaElaboracion() {
        return fechaElaboracion;
    }

    public void setFechaElaboracion(LocalDateTime fechaElaboracion) {
        this.fechaElaboracion = fechaElaboracion;
    }

    public LocalDateTime getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(LocalDateTime fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }



}
