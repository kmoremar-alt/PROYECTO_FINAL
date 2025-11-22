package com.tusistema.visitas.resource;

import com.tusistema.visitas.dao.usuarioDAOImpl; // Importamos el DAO para acceso a datos
import com.tusistema.visitas.model.usuario; // La Entidad (Asegúrate de que el nombre de la clase sea 'Usuario' con mayúscula)
import com.tusistema.visitas.dto.LoginRequest; // DTO para recibir el JSON (Asumiendo que existe)

// Reemplazamos las importaciones de Spring por las de Jakarta (JAX-RS)
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path; // Reemplaza a @RequestMapping
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType; // Para definir JSON
import jakarta.ws.rs.core.Response; // Reemplaza a ResponseEntity

import java.util.HashMap;
import java.util.Map;

// 1. Reemplazamos @RestController y @RequestMapping
@Path("/auth") // URL base: /api/auth
@Produces(MediaType.APPLICATION_JSON) // Produce JSON
@Consumes(MediaType.APPLICATION_JSON) // Consume JSON
public class AuthResource {

    // 2. Reemplazamos @Autowired por instanciación directa o CDI (@Inject, si lo configuras)
    // Usaremos instanciación directa para hacerlo simple, ya que el @Autowired de Spring no funciona aquí.
    private final usuarioDAOImpl usuarioRepository = new usuarioDAOImpl(); 

    // 3. Reemplazamos @PostMapping
    @POST
    @Path("/login")
    public Response login(LoginRequest request) { // Usamos Response en lugar de ResponseEntity

        // 4. Asegúrate que la clase 'Usuario' sea la correcta.
        usuario usuario = usuarioRepository.findByEmail(request.getEmail());
        
        // 1. Verificar si el usuario existe y si su estado es 'Activo'
        if (usuario == null || !"Activo".equals(usuario.getEstado())) {
            Map<String, Object> error = new HashMap<>();
            error.put("mensaje", "Credenciales inválidas o usuario inactivo.");
            // Retorna 401 Unauthorized
            return Response.status(Response.Status.UNAUTHORIZED).entity(error).build();
        }

        // 2. Verificar la contraseña (Mantenemos la lógica de prueba '12345')
        if (request.getPassword().equals("12345")) {
            // Éxito: Generar respuesta con datos del usuario
            String token = "TOKEN_JAXRS_SIMULADO_" + usuario.getEmail();

            Map<String, Object> response = new HashMap<>();
            response.put("token", token);
            response.put("rol", usuario.getRol());
            response.put("nombre", usuario.getNombre());

            // Retorna 200 OK
            return Response.ok(response).build();

        } else {
            // Contraseña incorrecta
            Map<String, Object> error = new HashMap<>();
            error.put("mensaje", "Credenciales inválidas: Contraseña incorrecta.");
            // Retorna 401 Unauthorized
            return Response.status(Response.Status.UNAUTHORIZED).entity(error).build();
        }
    }
}