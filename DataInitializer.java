package com.tusistema.visitas.util;

import com.tusistema.visitas.dao.usuarioDAOImpl;
import com.tusistema.visitas.dao.RolDAOImpl;
import com.tusistema.visitas.model.rol;
import com.tusistema.visitas.model.usuario;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Clase para inicializar Roles (Administrador, Supervisor, Técnico) y 
 * el primer usuario Administrador por defecto.
 */
public class DataInitializer {

    private static final Logger LOGGER = Logger.getLogger(DataInitializer.class.getName());

    // Instanciamos los DAOs
    private static final usuarioDAOImpl usuarioDAO = new usuarioDAOImpl();
    private static final RolDAOImpl rolDAO = new RolDAOImpl();

    public static void initialize() {
        
        LOGGER.log(Level.INFO, "--- Inicializando Roles y Usuario Administrador ---");

        try {
            // 1. Inicializar Roles
            rol adminRol = rolDAO.findByName("Administrador");
            if (adminRol == null) {
                // Asumo que tu clase 'rol' tiene un constructor que acepta el nombre
                adminRol = new rol("Administrador"); 
                rolDAO.save(adminRol);
                adminRol = rolDAO.findByName("Administrador"); 
                LOGGER.log(Level.INFO, "Rol Administrador creado.");
            } else {
                LOGGER.log(Level.INFO, "El Rol Administrador ya existe.");
            }

            rol supervisorRol = rolDAO.findByName("Supervisor");
            if (supervisorRol == null) {
                supervisorRol = new rol("Supervisor");
                rolDAO.save(supervisorRol);
                LOGGER.log(Level.INFO, "Rol Supervisor creado.");
            } else {
                LOGGER.log(Level.INFO, "El Rol Supervisor ya existe.");
            }
            
            rol tecnicoRol = rolDAO.findByName("Técnico");
            if (tecnicoRol == null) {
                tecnicoRol = new rol("Técnico");
                rolDAO.save(tecnicoRol);
                LOGGER.log(Level.INFO, "Rol Técnico creado.");
            } else {
                LOGGER.log(Level.INFO, "El Rol Técnico ya existe.");
            }

            // 2. Inicializar Usuario Administrador
            if (adminRol != null) {
                // Creamos el objeto usuario usando setters para evitar errores de constructor
                usuario admin = new usuario();
                admin.setNombre("Super"); 
                admin.setApellido("Admin");
                admin.setEmail("admin@tusistema.com");
                admin.setPassword("admin123"); 
                // Asegúrate de que tu modelo 'usuario' tenga un setter para 'telefono' y 'estado'
                admin.setEstado("Activo"); // Asumo que el estado es un String
   

                // 3. Guardar el Administrador si no existe
                if (usuarioDAO.findByEmail(admin.getEmail()) == null) {
                    usuarioDAO.save(admin);
                    LOGGER.log(Level.INFO, "Administrador creado: admin@tusistema.com / admin123");
                } else {
                    LOGGER.log(Level.INFO, "El Administrador ya existe.");
                }
            } else {
                LOGGER.log(Level.SEVERE, "Advertencia: No se pudo encontrar el Rol 'Administrador'. No se creó el usuario Admin.");
            }

        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error fatal al inicializar datos.", e);
        }
    }
}