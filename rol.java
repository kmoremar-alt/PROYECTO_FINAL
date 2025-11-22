package com.tusistema.visitas.model;

import java.io.Serializable;

// Esta clase NO necesita las anotaciones de JPA si vas a usar JDBC (que es lo que estamos haciendo)
public class rol implements Serializable {

    private Long idRol;
    private String nombre; // Ej: "Administrador", "Técnico"

    // Constructor vacío (necesario)
    public rol() {
    }

    // Constructor para inicialización de datos
    public rol(String nombre) {
        this.nombre = nombre;
    }

    // --- Getters y Setters ---

    public Long getIdRol() {
        return idRol;
    }

    public void setIdRol(Long idRol) {
        this.idRol = idRol;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}