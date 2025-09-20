/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package client;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

/**
 *
 * @author LENOVO
 */
@RegisterRestClient(baseUri = "http://localhost:8085/MSAResource/rest/example")
public interface exampleClient {
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    String hello();
}
