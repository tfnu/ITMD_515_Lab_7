/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.tfnu.resources;

import jakarta.ws.rs.Path;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.core.Response;

/**
 *
 * @author Tripti FNU (A20503656)
 */
@Path("jakartaee9")
public class JakartaEE91Resource {

    @GET
    public Response ping() {
        return Response
                .ok("ping jakarta EE")
                .build();
    }

}
