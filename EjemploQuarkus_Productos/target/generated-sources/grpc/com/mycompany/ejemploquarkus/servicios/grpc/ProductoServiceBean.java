package com.mycompany.ejemploquarkus.servicios.grpc;

import io.grpc.BindableService;
import io.quarkus.grpc.GrpcService;
import io.quarkus.grpc.MutinyBean;

@jakarta.annotation.Generated(value = "by Mutiny Grpc generator", comments = "Source: producto.proto")
public class ProductoServiceBean extends MutinyProductoServiceGrpc.ProductoServiceImplBase implements BindableService, MutinyBean {

    private final ProductoService delegate;

    ProductoServiceBean(@GrpcService ProductoService delegate) {
        this.delegate = delegate;
    }

    @Override
    public io.smallrye.mutiny.Uni<com.mycompany.ejemploquarkus.servicios.grpc.ProductoResponse> getProduct(com.mycompany.ejemploquarkus.servicios.grpc.ProductIdRequest request) {
        try {
            return delegate.getProduct(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }
}
