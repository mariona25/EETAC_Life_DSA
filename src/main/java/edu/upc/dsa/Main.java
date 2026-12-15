package edu.upc.dsa;

import io.swagger.jaxrs.config.BeanConfig;
import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.grizzly.http.server.StaticHttpHandler;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;

import java.io.IOException;
import java.net.URI;

public class Main {
    // 1. IP PRIVADA de la màquina virtual (ens3)
    //per local localhost:8080 en lloc de 192.168.10.252:8080
    public static final String BASE_URI = System.getProperty(
            "dsa.baseUri",
            "http://192.168.10.252:8080/dsaApp/");

    public static HttpServer startServer() {
        final ResourceConfig rc = new ResourceConfig().packages("edu.upc.dsa.services");

        rc.register(io.swagger.jaxrs.listing.ApiListingResource.class);
        rc.register(io.swagger.jaxrs.listing.SwaggerSerializers.class);

        BeanConfig beanConfig = new BeanConfig();

        // 2. IP FLOTANT per poder provar des de Swagger al navegador / Android
        //per local localhost:8080 en lloc de 10.4.120.134:8080"
        beanConfig.setHost(System.getProperty(
                "dsa.swaggerHost", "10.4.120.134:8080"));
        beanConfig.setBasePath("/dsaApp");
        beanConfig.setContact("support@eetaclife.upc.edu");
        beanConfig.setDescription("REST API for EETAC Life Backend");
        beanConfig.setLicenseUrl("http://www.apache.org/licenses/LICENSE-2.0.html");
        beanConfig.setResourcePackage("edu.upc.dsa.services");
        beanConfig.setTermsOfServiceUrl("http://www.example.com/resources/eula");
        beanConfig.setTitle("EETAC Life API");
        beanConfig.setVersion("1.0.0");
        beanConfig.setScan(true);

        return GrizzlyHttpServerFactory.createHttpServer(URI.create(BASE_URI), rc);
    }

    public static void main(String[] args) throws IOException {
        final HttpServer server = startServer();

        StaticHttpHandler staticHttpHandler = new StaticHttpHandler("./public/");
        server.getServerConfiguration().addHttpHandler(staticHttpHandler, "/");

        System.out.println(String.format("Jersey app started with WADL available at "
                + "%sapplication.wadl\nSwagger UI available at http://10.4.120.134:8080/swagger/\nHit enter to stop it...", BASE_URI));

        System.in.read();
        server.stop();
    }
}