package com.tusistema.visitas.dao;

import com.tusistema.visitas.model.rol;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class RolDAOImpl {

  
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
   private static final String URL = "jdbc:mysql://localhost:3306/skynet_db?serverTimezone=UTC"; 
    private static final String USER = "root"; 
    private static final String PASS = "1234";
   
    // Método de conexión (igual que en usuarioDAOImpl)
    private Connection getConnection() throws SQLException {
        try {
            Class.forName(DRIVER);
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(RolDAOImpl.class.getName()).log(Level.SEVERE, null, ex);
            throw new SQLException("Error: No se encontró el driver JDBC de MySQL.");
        }
    }

    /**
     * Busca un rol por nombre.
     */
    public rol findByName(String name) {
        String SQL = "SELECT id_rol, nombre FROM rol WHERE nombre = ?";
        rol rol = null;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL)) {

            ps.setString(1, name);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    rol = new rol();
                    rol.setIdRol(rs.getLong("id_rol"));
                    rol.setNombre(rs.getString("nombre"));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar rol: " + e.getMessage());
        }
        return rol;
    }

    /**
     * Guarda un nuevo rol en la base de datos.
     */
    public void save(rol rol) {
        String SQL = "INSERT INTO rol (nombre) VALUES (?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, rol.getNombre());
            ps.executeUpdate();
            
            // Opcional: Recuperar el ID generado por MySQL
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    rol.setIdRol(rs.getLong(1));
                }
            }
            System.out.println("Rol '" + rol.getNombre() + "' guardado exitosamente.");

        } catch (SQLException e) {
            System.err.println("Error al guardar rol: " + e.getMessage());
        }
    }
}