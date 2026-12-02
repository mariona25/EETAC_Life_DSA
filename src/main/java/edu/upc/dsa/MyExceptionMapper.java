package edu.upc.dsa;

import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

@Provider
public class MyExceptionMapper implements ExceptionMapper<Throwable> {

    @Override
    public Response toResponse(Throwable ex) {
        String message = (ex != null && ex.getMessage() != null && !ex.getMessage().trim().isEmpty())
                ? ex.getMessage()
                : "Unexpected server error. Please try again.";
        return Response.status(500)
                .entity(message)
                .type(MediaType.TEXT_PLAIN)
                .build();
    }
}