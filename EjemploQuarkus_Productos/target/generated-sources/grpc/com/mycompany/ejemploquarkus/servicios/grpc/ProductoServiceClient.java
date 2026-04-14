package com.mycompany.ejemploquarkus.servicios.grpc;

import java.util.function.BiFunction;
import io.quarkus.grpc.MutinyClient;

@jakarta.annotation.Generated(value = "by Mutiny Grpc generator", comments = "Source: producto.proto")
public class ProductoServiceClient implements ProductoService, MutinyClient<MutinyProductoServiceGrpc.MutinyProductoServiceStub> {

    private final MutinyProductoServiceGrpc.MutinyProductoServiceStub stub;

    public ProductoServiceClient(String name, io.grpc.Channel channel, BiFunction<String, MutinyProductoServiceGrpc.MutinyProductoServiceStub, MutinyProductoServiceGrpc.MutinyProductoServiceStub> stubConfigurator) {
        this.stub = stubConfigurator.apply(name, MutinyProductoServiceGrpc.newMutinyStub(channel));
    }

    private ProductoServiceClient(MutinyProductoServiceGrpc.MutinyProductoServiceStub stub) {
        this.stub = stub;
    }

    public ProductoServiceClient newInstanceWithStub(MutinyProductoServiceGrpc.MutinyProductoServiceStub stub) {
        return new ProductoServiceClient(stub);
    }

    @Override
    public MutinyProductoServiceGrpc.MutinyProductoServiceStub getStub() {
        return stub;
    }

    @Override
    public io.smallrye.mutiny.Uni<com.mycompany.ejemploquarkus.servicios.grpc.ProductoResponse> getProduct(com.mycompany.ejemploquarkus.servicios.grpc.ProductIdRequest request) {
        return stub.getProduct(request);
    }
}
