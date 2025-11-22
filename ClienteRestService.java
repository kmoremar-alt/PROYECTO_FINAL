package com.tusistema.visitas.resource;

import com.tusistema.visitas.dao.clienteDAOImpl; // Importamos el DAO que acabamos de crear
import com.tusistema.visitas.model.cliente;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("clientes") // Esto mapea a /api/clientes
public class ClienteRestService {

    // Instancia del DAO para usar sus métodos de guardado
    private final clienteDAOImpl clienteDAO = new clienteDAOImpl();

    @POST
    @Path("crear") // Esto mapea a /api/clientes/crear
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED) // Recibe datos de un formulario HTML
    @Produces(MediaType.APPLICATION_JSON) // Responde con JSON
    public Response crearCliente(
            // Las anotaciones @FormParam capturan los campos del formulario HTML
            @FormParam("nombreEmpresa") String nombreEmpresa,
            @FormParam("nombreContacto") String nombreContacto,
            @FormParam("telefono") String telefono,
            @FormParam("email") String email,
            @FormParam("direccion") String direccion,
            @FormParam("estado") String estado) {

        cliente nuevoCliente = new cliente();
        nuevoCliente.setNombreEmpresa(nombreEmpresa);
        nuevoCliente.setNombreContacto(nombreContacto);
        nuevoCliente.setTelefono(telefono);
        nuevoCliente.setEmail(email);
        nuevoCliente.setDireccion(direccion);
        nuevoCliente.setEstado(estado); 

        try {
            // Se llama al DAO para ejecutar la acción de guardado en la DB
            clienteDAO.save(nuevoCliente);

            return Response.status(Response.Status.CREATED)
                           .entity("{\"message\": \"Cliente registrado exitosamente\"}")
                           .build();

        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                           .entity("{\"message\": \"Error interno al registrar cliente.\"}")
                           .build();
        }
    }
}
