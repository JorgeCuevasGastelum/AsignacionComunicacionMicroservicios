package com.mycompany.ejemploquarkus.servicios;

import com.mycompany.ejemploquarkus.entidades.Orden;
import com.mycompany.ejemploquarkus.entidades.ProductoDTO;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/ordenes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OrdenResource {

    @Inject
    @RestClient
    ProductoServiceClient productClient;

    @POST
    @Path("/{productId}")
    @Transactional
    public Response createOrder(@PathParam("productId") Long productId) {
        ProductoDTO product = productClient.getById(productId);
        
        if (product == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        Orden nuevaOrden = new Orden();
        nuevaOrden.productId = productId;
        nuevaOrden.productName = product.name;
        nuevaOrden.persist();

        String mensaje = "Pedido creado para: " + product.name;
        return Response.status(Response.Status.CREATED).entity(mensaje).build();
    }
}