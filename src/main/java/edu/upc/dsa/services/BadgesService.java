package edu.upc.dsa.services;

import edu.upc.dsa.domain.models.Badge;
import edu.upc.dsa.domain.repository.GameManager;
import edu.upc.dsa.domain.repository.GameManagerImpl;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.GenericEntity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

@Path("/user")
public class BadgesService {

    private final GameManager gm;

    public BadgesService() {
        this.gm = GameManagerImpl.getInstance();
    }

    @GET
    @Path("/{userId}/badges")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getBadges(@PathParam("userId") String userId) {
        List<Badge> badges = this.gm.getBadges(userId);
        GenericEntity<List<Badge>> entity = new GenericEntity<List<Badge>>(badges) {};
        return Response.status(200).entity(entity).build();
    }
}