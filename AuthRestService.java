package com.tusistema.visitas.resource;

import com.tusistema.visitas.dao.usuarioDAOImpl; 
import com.tusistema.visitas.model.usuario;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("auth") // URL: /api/auth
public class AuthRestService {

    private final usuarioDAOImpl usuarioDAO = new usuarioDAOImpl();

    @POST 
    @Path("login") // URL completa: /api/auth/login
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED) 
    @Produces(MediaType.APPLICATION_JSON)
    public Response login(
            @FormParam("email") String email,
            @FormParam("password") String password) {

        // 1. Buscar al usuario por el email
        // (Asumimos que tienes un método findByEmail en tu usuarioDAOImpl)
        usuario user = usuarioDAO.findByEmail(email); 

        if (user == null) {
            return Response.status(Response.Status.UNAUTHORIZED) // 401 Unauthorized
                           .entity("{\"message\": \"Usuario o contraseña incorrectos.\"}")
                           .build();
        }

       
        if (user.getPassword().equals(password)) {
            
            // 3. Login exitoso: Devolver datos del usuario (sin la contraseña)
            String successMessage = String.format(
                "{\"message\": \"Login exitoso\", \"user\": {\"nombre\": \"%s\", \"rol\": \"%s\", \"id\": %d}}",
                user.getNombre(), user.getRol(), user.getNombre(), user.getIdUsuario());
            
            return Response.status(Response.Status.OK)
                           .entity(successMessage)
                           .build();
        } else {
            // Contraseña incorrecta
            return Response.status(Response.Status.UNAUTHORIZED) // 401 Unauthorized
                           .entity("{\"message\": \"Usuario o contraseña incorrectos.\"}")
                           .build();
        }
    }
}
