package com.mycompany.ejemploquarkus.servicios.grpc;

import io.quarkus.grpc.MutinyService;

@jakarta.annotation.Generated(value = "by Mutiny Grpc generator", comments = "Source: producto.proto")
public interface ProductoService extends MutinyService {

    io.smallrye.mutiny.Uni<com.mycompany.ejemploquarkus.servicios.grpc.ProductoResponse> getProduct(com.mycompany.ejemploquarkus.servicios.grpc.ProductIdRequest request);
}
