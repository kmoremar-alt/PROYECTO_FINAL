package com.tusistema.visitas.dao;

import com.tusistema.visitas.model.usuario;
import com.tusistema.visitas.model.rol; 
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement; // Importación necesaria para Statement.RETURN_GENERATED_KEYS
import java.util.logging.Level;
import java.util.logging.Logger;

public class usuarioDAOImpl {

    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3306/skynet_db?serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "1234";

    // Método que establece la conexión
    private Connection getConnection() throws SQLException {
        try {
            // Carga el driver JDBC de MySQL
            Class.forName(DRIVER);
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(usuarioDAOImpl.class.getName()).log(Level.SEVERE, null, ex);
            throw new SQLException("Error: No se encontró el driver JDBC de MySQL. Asegúrate de tener el JAR en el proyecto.");
        }
    }
    
    /** * Guarda un nuevo usuario en la base de datos. 
     */
    public void save(usuario user) {
        
        String SQL = "INSERT INTO usuario (nombre, apellido, email, contrasena, id_rol, estado) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        String estadoDB = user.getEstado(); 

        try (Connection conn = getConnection(); 
             // Le decimos a JDBC que queremos que nos devuelva la clave generada (id_usuario)
             PreparedStatement ps = conn.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS)) {

            // Asignar valores a los placeholders (?)
            ps.setString(1, user.getNombre());
            ps.setString(2, user.getApellido());
            ps.setString(3, user.getEmail());
            ps.setString(4, user.getPassword()); 
            ps.setString(6, user.getRol());
            ps.setString(7, estadoDB);
            
            ps.executeUpdate();
            
            // Recuperar el ID que MySQL generó para el nuevo usuario
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    user.setIdUsuario(rs.getLong(1));
                }
            }
            System.out.println("Usuario '" + user.getEmail() + "' guardado exitosamente.");

        } catch (SQLException e) {
            System.err.println("Error al guardar usuario. Revisa la tabla 'usuario' y la FK 'id_rol'.");
            System.err.println("Detalle del Error: " + e.getMessage());
        }
    }
    
    /**
     * Busca un usuario por email, ejecutando la consulta SQL (para Login).
     * @param email El email a buscar.
     * @return Objeto 'usuario' con los datos, o null si no existe.
     */
    public usuario findByEmail(String email) {
        // Incluimos id_rol en la selección para poder crear el objeto 'rol' en el modelo.
        String SQL = "SELECT id_usuario, nombre, apellido, email, contrasena, id_rol, estado, telefono FROM usuario WHERE email = ?";
        usuario user = null;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL)) {

            ps.setString(1, email);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    user = new usuario();
                    user.setIdUsuario(rs.getLong("id_usuario"));
                    user.setNombre(rs.getString("nombre"));
                    user.setApellido(rs.getString("apellido"));
                    user.setEmail(rs.getString("email"));
                    user.setPassword(rs.getString("contrasena"));
                    user.setRol(rs.getString("id_rol")); 
                    user.setEstado(rs.getString("estado"));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error SQL o de conexión en findByEmail. Detalle: " + e.getMessage());
        }
        
        return user;
    }
    
}