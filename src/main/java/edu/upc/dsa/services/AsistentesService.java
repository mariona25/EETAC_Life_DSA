package edu.upc.dsa.services;

import edu.upc.dsa.domain.models.Asistente;
import edu.upc.dsa.domain.repository.AsistentesManager;
import edu.upc.dsa.domain.repository.AsistentesManagerImpl;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

import javax.ws.rs.*;
import javax.ws.rs.core.GenericEntity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

@Api(value = "/api/eventos", description = "Gestió d'usuaris inscrits a un esdeveniment")
@Path("/api/eventos")
public class AsistentesService {

    private final AsistentesManager manager;

    public AsistentesService() {
        this.manager = AsistentesManagerImpl.getInstance();
    }

    @GET
    @Path("/{id}/asistentes")
    @ApiOperation(value = "Obtenir la llista d'usuaris apuntats a un esdeveniment", response = Asistente.class, responseContainer = "List")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Llista d'assistents trobada", response = Asistente.class, responseContainer = "List"),
            @ApiResponse(code = 404, message = "Esdeveniment no trobat")
    })
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAsistentes(@PathParam("id") int idEvento) {
        try {
            List<Asistente> asistentes = this.manager.getAsistentes(idEvento);
            GenericEntity<List<Asistente>> entity = new GenericEntity<List<Asistente>>(asistentes) {};
            return Response.status(200).entity(entity).build();
        } catch (NotFoundException e) {
            return Response.status(404).entity(e.getMessage()).build();
        }
    }

    @DELETE
    @Path("/{id}/asistentes/{idUser}")
    @ApiOperation(value = "Eliminar un usuari de la llista de participants d'un esdeveniment")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Usuari eliminat correctament"),
            @ApiResponse(code = 404, message = "Esdeveniment o usuari no trobat")
    })
    public Response eliminarAsistente(@PathParam("id") int idEvento, @PathParam("idUser") int idUser) {
        try {
            this.manager.eliminarAsistente(idEvento, idUser);
            return Response.status(200).build();
        } catch (NotFoundException e) {
            return Response.status(404).entity(e.getMessage()).build();
        }
    }
}