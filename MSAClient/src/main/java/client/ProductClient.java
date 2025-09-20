/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package client;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import model.Product;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

/**
 *
 * @author LENOVO
 */
@RegisterRestClient(baseUri = "http://localhost:8085/MSAResource/rest/product")
public interface ProductClient {
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllProducts();
}
