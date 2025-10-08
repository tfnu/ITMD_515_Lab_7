/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.tfnu.api.rest;

import edu.iit.sat.itmd4515.tfnu.domain.Product;
import edu.iit.sat.itmd4515.tfnu.service.ProductService;
import jakarta.ejb.EJB;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import java.util.logging.Logger;

/**
 *
 * @author Tripti FNU (A20503656)
 */

@Path("/products")
public class ProductServiceRest {

    private static final Logger LOG = Logger.getLogger(ProductServiceRest.class.getName());
    
    @EJB ProductService productService;
    
    
    @GET
    @Path("/version")
    @Produces(MediaType.TEXT_PLAIN)
    public String versionInfo(){
        return "v1";
    }
    
    
    @GET
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public List<Product> getAllProducts(){
        return productService.findAll();
    }
    
    @GET
    @Path("/id/{id}")
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Product findSingleProduct( @PathParam("id") Long id){
        return productService.read(id);
    }
    
    
    @POST
    
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Product createProduct(Product p){
  
        return productService.createAndReturnProduct(p);
    }
}
