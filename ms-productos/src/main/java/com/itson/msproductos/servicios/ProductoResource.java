/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.itson.msproductos.servicios;

import com.itson.msproductos.entidades.Producto;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import jakarta.transaction.Transactional;

@Path("/productos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
/**
 *
 * @author Akane
 */
public class ProductoResource {
    
    @GET
    public List<Producto> list() {
        return Producto.listAll();
    }

    @GET
    @Path("/{id}")
    public Producto get(@PathParam("id") Long id) {
        return Producto.findById(id);
    }

    @POST
    @Transactional
    public Producto create(Producto producto) {
        producto.persist();
        return producto;
    }
    
}
