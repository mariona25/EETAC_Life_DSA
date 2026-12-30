package edu.upc.dsa.services;

import edu.upc.dsa.domain.models.Minigame;
import edu.upc.dsa.domain.models.PassedMinigame;
import edu.upc.dsa.domain.models.User;
import edu.upc.dsa.domain.repository.GameManager;
import edu.upc.dsa.domain.repository.GameManagerImpl;
import edu.upc.dsa.exceptions.BadRequestException;
import edu.upc.dsa.exceptions.NotFoundException;
import edu.upc.dsa.exceptions.UnauthorizedException;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

import javax.ws.rs.*;
import javax.ws.rs.core.GenericEntity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

/**
 * Servei REST per gestionar els minijocs de l'EETAC (catàleg, progrés, inici de partida i recompenses).
 * Ruta base: /api/minijocs
 */
@Api(value = "/api/minijocs", description = "Endpoint for EETAC Minigames")
@Path("/api/minijocs")
public class MinigamesService {

    private GameManager gm;

    public MinigamesService() {
        this.gm = GameManagerImpl.getInstance();
    }

    /**
     * PETICIÓ: GET /api/minijocs
     * QUÈ FA: Obté la llista completa de minijocs disponibles al campus de l'EETAC.
     * DEMANA: Res (no requereix paràmetres ni Body).
     * RETORNA:
     *   - 200 OK: Llista en format JSON d'objectes Minigame (idMinigame, name, description, energyCost, ectsReward, coinsReward).
     */
    @GET
    @ApiOperation(value = "Get all minigames", notes = "Returns all available minigames at EETAC")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Successful", response = Minigame.class, responseContainer = "List")
    })
    @Produces(MediaType.APPLICATION_JSON)
    public Response getMinigames() {
        List<Minigame> minigames = this.gm.getMinigamesCatalog();
        GenericEntity<List<Minigame>> entity = new GenericEntity<List<Minigame>>(minigames) {};
        return Response.status(200).entity(entity).build();
    }

    /**
     * PETICIÓ: GET /api/minijocs/{id}
     * QUÈ FA: Obté el detall d'un minijoc concret a partir del seu identificador.
     * DEMANA:
     *   - PathParam: {id} -> L'identificador numèric (idMinigame) del minijoc.
     * RETORNA:
     *   - 200 OK: Objecte Minigame en format JSON.
     *   - 404 Not Found: Si el minijoc amb aquest {id} no existeix.
     */
    @GET
    @Path("/{id: \\d+}")
    @ApiOperation(value = "Get minigame by ID", notes = "Returns details for a single minigame")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Successful", response = Minigame.class),
            @ApiResponse(code = 404, message = "Not Found (Minigame does not exist)")
    })
    @Produces(MediaType.APPLICATION_JSON)
    public Response getMinigameById(@PathParam("id") int minigameId) {
        try {
            Minigame minigame = this.gm.getMinigameById(minigameId);
            return Response.status(200).entity(minigame).build();
        } catch (NotFoundException e) {
            return Response.status(404).entity(e.getMessage()).build();
        }
    }

    /**
     * PETICIÓ: GET /api/minijocs/superats
     * QUÈ FA: Obté els registres de minijocs superats (PassedMinigame) per l'estudiant autenticat.
     * DEMANA:
     *   - Header: Authorization: Bearer <token>
     * RETORNA:
     *   - 200 OK: Llista en format JSON d'objectes PassedMinigame (idPassed, userId, minigameId, passedDate).
     *   - 401 Unauthorized: Si falta la capçalera Authorization o el token no és vàlid.
     */
    @GET
    @Path("/superats")
    @ApiOperation(value = "Get passed minigames", notes = "Returns the list of PassedMinigame records for the authenticated user")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Successful", response = PassedMinigame.class, responseContainer = "List"),
            @ApiResponse(code = 401, message = "Unauthorized (Missing or invalid token)")
    })
    @Produces(MediaType.APPLICATION_JSON)
    public Response getPassedMinigames(@HeaderParam("Authorization") String authHeader) {
        try {
            List<PassedMinigame> passed = this.gm.getPassedMinigames(authHeader);
            GenericEntity<List<PassedMinigame>> entity = new GenericEntity<List<PassedMinigame>>(passed) {};
            return Response.status(200).entity(entity).build();
        } catch (UnauthorizedException e) {
            return Response.status(401).entity(e.getMessage()).build();
        }
    }

    /**
     * PETICIÓ: POST /api/minijocs/{id}/iniciar
     * QUÈ FA: Inicia un minijoc per a l'estudiant autenticat. Si encara no l'ha superat mai, li resta l'energia necessària.
     *         Si ja l'havia superat anteriorment, li permet rejugar-lo sense gastar energia.
     * DEMANA:
     *   - Header: Authorization: Bearer <token>
     *   - PathParam: {id} -> L'identificador numèric (idMinigame) del minijoc.
     * RETORNA:
     *   - 200 OK: L'objecte User actualitzat (amb la nova energia si se li ha descomptat).
     *   - 400 Bad Request: Si l'estudiant no té prou energia per iniciar el minijoc per primer cop.
     *   - 401 Unauthorized: Si falta la capçalera Authorization o el token no és vàlid.
     *   - 404 Not Found: Si el minijoc amb aquest {id} no existeix.
     */
    @POST
    @Path("/{id}/iniciar")
    @ApiOperation(value = "Start a minigame", notes = "Deducts energy if the minigame has not been passed yet; free replay otherwise")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Minigame started", response = User.class),
            @ApiResponse(code = 400, message = "Bad Request (Insufficient energy)"),
            @ApiResponse(code = 401, message = "Unauthorized (Missing or invalid token)"),
            @ApiResponse(code = 404, message = "Not Found (Minigame does not exist)")
    })
    @Produces(MediaType.APPLICATION_JSON)
    public Response startMinigame(@HeaderParam("Authorization") String authHeader, @PathParam("id") int minigameId) {
        try {
            User updatedUser = this.gm.startMinigame(authHeader, minigameId);
            return Response.status(200).entity(updatedUser.copyWithoutPassword()).build();
        } catch (UnauthorizedException e) {
            return Response.status(401).entity(e.getMessage()).build();
        } catch (NotFoundException e) {
            return Response.status(404).entity(e.getMessage()).build();
        } catch (BadRequestException e) {
            return Response.status(400).entity(e.getMessage()).build();
        }
    }

    /**
     * PETICIÓ: POST /api/minijocs/{id}/completar
     * QUÈ FA: Registra la victòria de l'estudiant en un minijoc.
     *         - Primer cop superat: suma els ECTS i les monedes, el marca com aprovat i comprova si arriba als ECTS per graduar-se.
     *         - Minijoc ja superat (rejugat): suma únicament les monedes (0 ECTS).
     * DEMANA:
     *   - Header: Authorization: Bearer <token>
     *   - PathParam: {id} -> L'identificador numèric (idMinigame) del minijoc.
     * RETORNA:
     *   - 200 OK: L'objecte User actualitzat (amb els nous ECTS, monedes, passedMinigames i isGraduated).
     *   - 400 Bad Request: Si la petició no és vàlida.
     *   - 401 Unauthorized: Si falta la capçalera Authorization o el token no és vàlid.
     *   - 404 Not Found: Si el minijoc amb aquest {id} no existeix.
     */
    @POST
    @Path("/{id}/completar")
    @ApiOperation(value = "Complete a minigame", notes = "Grants ECTS and coins on first win, or only coins on replay")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Minigame completed", response = User.class),
            @ApiResponse(code = 400, message = "Bad Request"),
            @ApiResponse(code = 401, message = "Unauthorized (Invalid token)"),
            @ApiResponse(code = 404, message = "Not Found (Minigame does not exist)")
    })
    @Produces(MediaType.APPLICATION_JSON)
    public Response completeMinigame(@HeaderParam("Authorization") String authHeader, @PathParam("id") int minigameId) {
        try {
            User updatedUser = this.gm.completeMinigame(authHeader, minigameId);
            return Response.status(200).entity(updatedUser.copyWithoutPassword()).build();
        } catch (UnauthorizedException e) {
            return Response.status(401).entity(e.getMessage()).build();
        } catch (NotFoundException e) {
            return Response.status(404).entity(e.getMessage()).build();
        } catch (BadRequestException e) {
            return Response.status(400).entity(e.getMessage()).build();
        }
    }
}