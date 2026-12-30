package edu.upc.dsa.services;

import edu.upc.dsa.domain.models.Badge;
import edu.upc.dsa.domain.models.User;
import edu.upc.dsa.domain.repository.GameManager;
import edu.upc.dsa.domain.repository.GameManagerImpl;
import edu.upc.dsa.exceptions.UnauthorizedException;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.GenericEntity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

/**
 * Servei REST per consultar les insígnies dels estudiants i el catàleg complet.
 * Ruta base: /user
 */
@Api(value = "/user", description = "Endpoint for User Badges and Catalog")
@Path("/user")
public class BadgesService {

    private final GameManager gm;

    public BadgesService() {
        this.gm = GameManagerImpl.getInstance();
    }

    /**
     * PETICIÓ: GET /user/me/badges
     * QUÈ FA: Avalua i retorna les insígnies desbloquejades de l'estudiant autenticat.
     * DEMANA (Header): Authorization: Bearer <token>
     * RETORNA:
     *   - 200 OK: Llista d'objectes Badge desbloquejats per l'usuari.
     *   - 401 Unauthorized: Si falta la capçalera Authorization o el token no és vàlid.
     */
    @GET
    @Path("/me/badges")
    @ApiOperation(value = "Get current user's unlocked badges", notes = "Evaluates and returns badges for the authenticated user")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Successful", response = Badge.class, responseContainer = "List"),
            @ApiResponse(code = 401, message = "Unauthorized (Missing or invalid token)")
    })
    @Produces(MediaType.APPLICATION_JSON)
    public Response getMyBadges(@HeaderParam("Authorization") String authHeader) {
        try {
            User user = this.gm.getUserByToken(authHeader);
            List<Badge> badges = this.gm.getBadges(String.valueOf(user.getIdUser()));
            GenericEntity<List<Badge>> entity = new GenericEntity<List<Badge>>(badges) {};
            return Response.status(200).entity(entity).build();
        } catch (UnauthorizedException e) {
            return Response.status(401).entity(e.getMessage()).build();
        }
    }

    /**
     * PETICIÓ: GET /user/{userId}/badges
     * QUÈ FA: Consulta les insígnies desbloquejades d'un estudiant concret (per ID o username).
     * DEMANA (Path): userId (ID numèric o nom d'usuari).
     * RETORNA:
     *   - 200 OK: Llista d'objectes Badge desbloquejats per l'usuari (o buida si no existeix).
     */
    @GET
    @Path("/{userId}/badges")
    @ApiOperation(value = "Get unlocked badges for a given user", notes = "Returns badges for a user by ID or username")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Successful", response = Badge.class, responseContainer = "List")
    })
    @Produces(MediaType.APPLICATION_JSON)
    public Response getBadges(@PathParam("userId") String userId) {
        List<Badge> badges = this.gm.getBadges(userId);
        GenericEntity<List<Badge>> entity = new GenericEntity<List<Badge>>(badges) {};
        return Response.status(200).entity(entity).build();
    }

    /**
     * PETICIÓ: GET /user/badges/catalog
     * QUÈ FA: Retorna tot el catàleg d'insígnies disponibles al sistema.
     * DEMANA: Res (endpoint públic).
     * RETORNA:
     *   - 200 OK: Llista completa d'objectes Badge del catàleg.
     */
    @GET
    @Path("/badges/catalog")
    @ApiOperation(value = "Get all badges", notes = "Returns the full catalog of available badges")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Successful", response = Badge.class, responseContainer = "List")
    })
    @Produces(MediaType.APPLICATION_JSON)
    public Response getBadgesCatalog() {
        List<Badge> catalog = this.gm.getBadgesCatalog();
        GenericEntity<List<Badge>> entity = new GenericEntity<List<Badge>>(catalog) {};
        return Response.status(200).entity(entity).build();
    }
}