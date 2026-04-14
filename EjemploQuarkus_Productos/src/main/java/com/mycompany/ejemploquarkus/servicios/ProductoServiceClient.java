/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.ejemploquarkus.servicios;


import com.mycompany.ejemploquarkus.entidades.ProductoDTO;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@RegisterRestClient(configKey = "producto-api")
@Path("/productos")
public interface ProductoServiceClient {
    
    @GET
    @Path("/{id}")
    ProductoDTO getById(@PathParam("id") Long id);
}