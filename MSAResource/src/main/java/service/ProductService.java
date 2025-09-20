/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import ejb.ProductBeanLocal;
import entity.Product;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.EJB;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

/**
 *
 * @author LENOVO
 */

@Path("/product")
public class ProductService {
    
    @EJB ProductBeanLocal local;
    
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllProduct()
    {
        List<Product> products = local.getAllProducts();
        return Response.ok(products).build();
    }
    
}
