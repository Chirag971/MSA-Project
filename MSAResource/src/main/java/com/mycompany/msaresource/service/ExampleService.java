package com.mycompany.msaresource.service;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;

@Path("/example")
public class ExampleService {

    @GET
    public String get() {
        return "hello from msa";
    }

}
