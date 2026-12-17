package edu.upc.dsa.services;

import edu.upc.dsa.domain.models.Question;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;

/**
 * Servei REST per gestionar les consultes sobre l'aplicació.
 * Ruta base: /question
 */
@Api(value = "/question", description = "Endpoint for App Questions")
@Path("/question")
public class QuestionService {

    private static List<Question> questions = new ArrayList<>();

    /**
     * PETICIÓ: POST /question
     * QUÈ FA: Rep i guarda una nova consulta sobre l'aplicació.
     * DEMANA (Body JSON): Objecte Question amb { "date", "title", "message", "sender" }.
     * RETORNA:
     *   - 201 Created: L'objecte Question rebut.
     *   - 400 Bad Request: Si falta algun camp obligatori o ve buit.
     */
    @POST
    @ApiOperation(value = "Submit a new question", notes = "Receives a consultation about the app")
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Created", response = Question.class),
            @ApiResponse(code = 400, message = "Bad Request (Missing fields)")
    })
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response postQuestion(Question question) {
        if (question == null
                || question.getDate() == null || question.getDate().isEmpty()
                || question.getTitle() == null || question.getTitle().isEmpty()
                || question.getMessage() == null || question.getMessage().isEmpty()
                || question.getSender() == null || question.getSender().isEmpty()) {
            return Response.status(400).entity("All fields are required.").build();
        }

        questions.add(question);
        System.out.println("Nova consulta: " + question.toString());
        return Response.status(201).entity(question).build();
    }
}
