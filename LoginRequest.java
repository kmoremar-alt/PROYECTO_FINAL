package com.tusistema.visitas.dto;

// Clase DTO para manejar la solicitud de login (email y password)
public class LoginRequest {
    
    // Los nombres de los atributos deben coincidir con las claves JSON que envías
    private String email;
    private String password;

    // Constructor vacío (necesario para JAX-RS/JSON-B)
    public LoginRequest() {
    }

    // Constructor con parámetros (opcional, pero útil)
    public LoginRequest(String email, String password) {
        this.email = email;
        this.password = password;
    }

    // *** Getters y Setters ***
    
    // El 'setter' es CRUCIAL para que JAX-RS pueda inyectar los valores del JSON.
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
