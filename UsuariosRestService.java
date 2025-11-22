package com.tusistema.visitas.resource;

import com.tusistema.visitas.dao.usuarioDAOImpl; 
import com.tusistema.visitas.dao.RolDAOImpl; // Necesario para buscar el Rol
import com.tusistema.visitas.model.usuario;
import com.tusistema.visitas.model.rol; // Necesario para el objeto Rol
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.logging.Level;
import java.util.logging.Logger;

@Path("usuarios")
public class UsuariosRestService {

    private static final Logger LOGGER = Logger.getLogger(UsuariosRestService.class.getName());
    private final usuarioDAOImpl usuarioDAO = new usuarioDAOImpl();
    private final RolDAOImpl rolDAO = new RolDAOImpl(); // Instanciamos el DAO de Rol

    @POST
    @Path("crear") // URL completa: /api/usuarios/crear
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON)
    public Response crearUsuario(
            // Mapeo directo de los campos del formulario HTML
            @FormParam("nombre") String nombre,
            @FormParam("apellido") String apellido,
            @FormParam("email") String email,
            @FormParam("password") String password,
            @FormParam("telefono") String telefono,
            @FormParam("rol") String rol, // El nombre del rol como String, como solicitaste
            @FormParam("estado") String estado) {

        try {

            if (email == null || email.trim().isEmpty() || password == null || password.isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                               .entity("{\"message\": \"Email y contraseña son obligatorios.\"}")
                               .build();
            }


            rol userRol = rolDAO.findByName(rol);

            if (userRol == null) {
                LOGGER.log(Level.WARNING, "Intento de creación de usuario con rol inexistente: {0}", rol);
                return Response.status(Response.Status.BAD_REQUEST)
                               .entity("{\"message\": \"El rol especificado ('" + rol + "') no existe en la base de datos.\"}")
                               .build();
            }

            usuario nuevoUsuario = new usuario();
            nuevoUsuario.setNombre(nombre);
            nuevoUsuario.setApellido(apellido);
            nuevoUsuario.setEmail(email);
            nuevoUsuario.setPassword(password); 
            nuevoUsuario.setRol(rol);
            nuevoUsuario.setEstado(estado);

            usuarioDAO.save(nuevoUsuario);

            return Response.status(Response.Status.CREATED)
                           .entity("{\"message\": \"Usuario registrado exitosamente\"}")
                           .build();

        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error al registrar usuario: " + e.getMessage(), e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                           .entity("{\"message\": \"Error interno al registrar usuario: " + e.getMessage() + "\"}")
                           .build();
        }
    }
}