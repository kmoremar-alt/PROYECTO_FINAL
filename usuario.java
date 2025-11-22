package com.tusistema.visitas.model;

import java.io.Serializable;
import java.sql.Timestamp; 

public class usuario implements Serializable {

    // 1. ATRIBUTOS (FIELDS) - USANDO STRING SEGÚN LO SOLICITADO
    private Long idUsuario;
    private String nombre;
    private String apellido;
    private String email; 
    private String password; 
    
    private String estado = "Activo"; // Estado como String, valor por defecto 'Activo'
    private String rol;             // Rol como String (Ej: "Administrador")
    
    private Timestamp fechaCreacion; 

    
    public usuario() {
    }
    
   
    public usuario(String nombre, String apellido, String email, String password, String rol) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.password = password;
        this.rol = rol;
        this.estado = "Activo"; // Por defecto
        this.fechaCreacion = new Timestamp(System.currentTimeMillis());
    }

    // ---------------------------------------------------------------------
    // 4. GETTERS y SETTERS
    // ---------------------------------------------------------------------

    public Long getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Long idUsuario) { this.idUsuario = idUsuario; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getRol() { return rol; } // Devuelve String
    public void setRol(String rol) { this.rol = rol; } // Acepta String

    public Timestamp getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(Timestamp fechaCreacion) { this.fechaCreacion = fechaCreacion; }
}