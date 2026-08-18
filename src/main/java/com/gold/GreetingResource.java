package com.gold;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;


public class GreetingResource {

    @GET
    @Path("/greeting")
    @Produces(MediaType.APPLICATION_JSON)
    public String saludo(@QueryParam("name") String name) {
        String mensaje = String.format("Hola, %s!", name != null ? name : "ciudadano promedio");
        return mensaje;
    }
}
