package com.tusistema.visitas.resource;

import com.tusistema.visitas.dao.visitaDAOImpl; 
import com.tusistema.visitas.model.visita;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

@Path("visitas/cerrar") // URL: /api/visitas/cerrar
public class VisitaCierreRestService {

    private final visitaDAOImpl visitaDAO = new visitaDAOImpl();

    @PUT // Usamos PUT para indicar que estamos ACTUALIZANDO un recurso existente
    @Path("{id}") // El ID de la visita a cerrar se pasa en la URL
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED) 
    @Produces(MediaType.APPLICATION_JSON)
    public Response cerrarVisita(
            @PathParam("id") int idVisita, // Capturamos el ID de la URL
            @FormParam("horaLlegadaReal") String horaLlegadaStr,
            @FormParam("horaSalidaReal") String horaSalidaStr,
            @FormParam("reporteFinal") String reporteFinal,
            @FormParam("gpsCoordenadas") String gpsCoordenadas) {

        // 1. BUSCAR LA VISITA EXISTENTE
        visita visitaExistente = visitaDAO.findById(idVisita);

        if (visitaExistente == null) {
            return Response.status(Response.Status.NOT_FOUND)
                           .entity("{\"message\": \"Error: Visita con ID " + idVisita + " no encontrada.\"}")
                           .build();
        }

        try {
            // 2. CONVERTIR Y ACTUALIZAR LOS CAMPOS DEL REPORTE
            LocalTime horaLlegada = LocalTime.parse(horaLlegadaStr);
            LocalTime horaSalida = LocalTime.parse(horaSalidaStr);
            
            visitaExistente.setHoraLlegadaReal(horaLlegada);
            visitaExistente.setHoraSalidaReal(horaSalida);
            visitaExistente.setReporteFinal(reporteFinal);
            visitaExistente.setGpsCoordenadas(gpsCoordenadas);
            visitaExistente.setEstado("Completada"); // Cambiar estado

            // 3. GUARDAR/ACTUALIZAR en la DB (visitaDAO.save usa merge para actualizar)
            visitaDAO.save(visitaExistente);

            return Response.status(Response.Status.OK)
                           .entity("{\"message\": \"Reporte de visita " + idVisita + " guardado y marcado como Completado.\"}")
                           .build();

        } catch (DateTimeParseException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                           .entity("{\"message\": \"Error de formato de hora. Asegúrese de usar HH:mm.\"}")
                           .build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                           .entity("{\"message\": \"Error al guardar el reporte: " + e.getMessage() + "\"}")
                           .build();
        }
    }
}
