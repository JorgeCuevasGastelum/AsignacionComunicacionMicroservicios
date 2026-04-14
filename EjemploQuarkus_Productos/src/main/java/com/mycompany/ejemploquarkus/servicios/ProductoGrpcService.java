package com.mycompany.ejemploquarkus.servicios;

import com.mycompany.ejemploquarkus.entidades.Producto;
import com.mycompany.ejemploquarkus.servicios.grpc.ProductIdRequest;
import com.mycompany.ejemploquarkus.servicios.grpc.ProductoResponse;
import com.mycompany.ejemploquarkus.servicios.grpc.ProductoService;
import io.quarkus.grpc.GrpcService;
import io.smallrye.mutiny.Uni;

@GrpcService
public class ProductoGrpcService implements ProductoService {

    @Override
    public Uni<ProductoResponse> getProduct(ProductIdRequest request) {
        Producto producto = Producto.findById(request.getId());
        
        if (producto == null) {
            return Uni.createFrom().failure(new RuntimeException("Producto no encontrado"));
        }

        return Uni.createFrom().item(ProductoResponse.newBuilder()
                .setId(producto.id)
                .setName(producto.name)
                .setPrice(producto.price)
                .build());
    }
}