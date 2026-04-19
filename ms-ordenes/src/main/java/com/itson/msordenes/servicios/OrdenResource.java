/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.itson.msordenes.servicios;

import com.itson.msordenes.client.ProductoServiceClient;
import com.itson.msordenes.entidades.Producto;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;

/**
 *
 * @author Akane
 */
@Path("/ordenes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OrdenResource {
    
    @Inject
    @RestClient
    ProductoServiceClient productClient;

    @POST
    public Response createOrder(Long productId) {

        Producto product = productClient.getById(productId);

        if (product == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        return Response.status(Response.Status.CREATED)
                .entity("Pedido creado para: " + product.name)
                .build();
    }
    
    
    
}
