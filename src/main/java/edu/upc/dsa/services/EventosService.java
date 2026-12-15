package edu.upc.dsa.services;

import edu.upc.dsa.domain.models.Evento;
import edu.upc.dsa.domain.models.InscripcionEvento;
import edu.upc.dsa.domain.repository.EventoManager;
import edu.upc.dsa.domain.repository.EventoManagerImpl;

import edu.upc.dsa.exceptions.BadRequestException;
import edu.upc.dsa.exceptions.ConflictException;
import edu.upc.dsa.exceptions.NotFoundException;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

import javax.ws.rs.*;
import javax.ws.rs.core.GenericEntity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import java.util.List;

@Api(value = "/api/eventos")
@Path("/api/eventos")
public class EventosService {

    private EventoManager em;

    public EventosService() {
        this.em = EventoManagerImpl.getInstance();
    }

    @GET
    @ApiOperation(value = "Get game events")
    @ApiResponses(value = {
            @ApiResponse(
                    code = 200,
                    message = "Successful",
                    response = Evento.class,
                    responseContainer = "List")
    })
    @Produces(MediaType.APPLICATION_JSON)
    public Response getEventos() {

        List<Evento> eventos = this.em.getEventos();

        GenericEntity<List<Evento>> entity =
                new GenericEntity<List<Evento>>(eventos) {};

        return Response.status(200).entity(entity).build();
    }

    @POST
    @Path("/{id}/inscripciones")
    @ApiOperation(value = "Register user for an event")
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Registered"),
            @ApiResponse(code = 400, message = "Bad request"),
            @ApiResponse(code = 404, message = "Event not found"),
            @ApiResponse(code = 409, message = "Already registered")
    })
    @Consumes(MediaType.APPLICATION_JSON)
    public Response inscribirUsuario(
            @PathParam("id") int idEvento,
            InscripcionEvento inscripcion) {

        if (inscripcion == null) {
            return Response.status(400).build();
        }

        try {

            this.em.inscribirUsuario(
                    idEvento, inscripcion.getIdUser());

            return Response.status(201).build();

        } catch (BadRequestException e) {

            return Response.status(400)
                    .entity(e.getMessage()).build();

        } catch (NotFoundException e) {

            return Response.status(404)
                    .entity(e.getMessage()).build();

        } catch (ConflictException e) {

            return Response.status(409)
                    .entity(e.getMessage()).build();
        }
    }
}