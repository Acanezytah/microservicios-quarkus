/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.itson.msordenes.client;

import com.itson.msordenes.entidades.Producto;
import jakarta.ws.rs.*;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

/**
 *
 * @author Akane
 */
@RegisterRestClient
@Path("/productos")
public interface ProductoServiceClient {
    
    @GET
    @Path("/{id}")
    Producto getById(@PathParam("id") Long id);
    
}
