package com.mycompany.ejemploquarkus.servicios.grpc;

import static com.mycompany.ejemploquarkus.servicios.grpc.ProductoServiceGrpc.getServiceDescriptor;
import static io.grpc.stub.ServerCalls.asyncUnaryCall;
import static io.grpc.stub.ServerCalls.asyncServerStreamingCall;
import static io.grpc.stub.ServerCalls.asyncClientStreamingCall;
import static io.grpc.stub.ServerCalls.asyncBidiStreamingCall;

@jakarta.annotation.Generated(value = "by Mutiny Grpc generator", comments = "Source: producto.proto")
public final class MutinyProductoServiceGrpc implements io.quarkus.grpc.MutinyGrpc {

    private MutinyProductoServiceGrpc() {
    }

    public static MutinyProductoServiceStub newMutinyStub(io.grpc.Channel channel) {
        return new MutinyProductoServiceStub(channel);
    }

    /**
     * <pre>
     *  Servicio RPC
     * </pre>
     */
    public static class MutinyProductoServiceStub extends io.grpc.stub.AbstractStub<MutinyProductoServiceStub> implements io.quarkus.grpc.MutinyStub {

        private ProductoServiceGrpc.ProductoServiceStub delegateStub;

        private MutinyProductoServiceStub(io.grpc.Channel channel) {
            super(channel);
            delegateStub = ProductoServiceGrpc.newStub(channel);
        }

        private MutinyProductoServiceStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            super(channel, callOptions);
            delegateStub = ProductoServiceGrpc.newStub(channel).build(channel, callOptions);
        }

        @Override
        protected MutinyProductoServiceStub build(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            return new MutinyProductoServiceStub(channel, callOptions);
        }

        public io.smallrye.mutiny.Uni<com.mycompany.ejemploquarkus.servicios.grpc.ProductoResponse> getProduct(com.mycompany.ejemploquarkus.servicios.grpc.ProductIdRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::getProduct);
        }
    }

    /**
     * <pre>
     *  Servicio RPC
     * </pre>
     */
    public static abstract class ProductoServiceImplBase implements io.grpc.BindableService {

        private String compression;

        /**
         * Set whether the server will try to use a compressed response.
         *
         * @param compression the compression, e.g {@code gzip}
         */
        public ProductoServiceImplBase withCompression(String compression) {
            this.compression = compression;
            return this;
        }

        public io.smallrye.mutiny.Uni<com.mycompany.ejemploquarkus.servicios.grpc.ProductoResponse> getProduct(com.mycompany.ejemploquarkus.servicios.grpc.ProductIdRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        @java.lang.Override
        public io.grpc.ServerServiceDefinition bindService() {
            return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor()).addMethod(com.mycompany.ejemploquarkus.servicios.grpc.ProductoServiceGrpc.getGetProductMethod(), asyncUnaryCall(new MethodHandlers<com.mycompany.ejemploquarkus.servicios.grpc.ProductIdRequest, com.mycompany.ejemploquarkus.servicios.grpc.ProductoResponse>(this, METHODID_GET_PRODUCT, compression))).build();
        }
    }

    private static final int METHODID_GET_PRODUCT = 0;

    private static final class MethodHandlers<Req, Resp> implements io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>, io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>, io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>, io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {

        private final ProductoServiceImplBase serviceImpl;

        private final int methodId;

        private final String compression;

        MethodHandlers(ProductoServiceImplBase serviceImpl, int methodId, String compression) {
            this.serviceImpl = serviceImpl;
            this.methodId = methodId;
            this.compression = compression;
        }

        @java.lang.Override
        @java.lang.SuppressWarnings("unchecked")
        public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
            switch(methodId) {
                case METHODID_GET_PRODUCT:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.mycompany.ejemploquarkus.servicios.grpc.ProductIdRequest) request, (io.grpc.stub.StreamObserver<com.mycompany.ejemploquarkus.servicios.grpc.ProductoResponse>) responseObserver, compression, serviceImpl::getProduct);
                    break;
                default:
                    throw new java.lang.AssertionError();
            }
        }

        @java.lang.Override
        @java.lang.SuppressWarnings("unchecked")
        public io.grpc.stub.StreamObserver<Req> invoke(io.grpc.stub.StreamObserver<Resp> responseObserver) {
            switch(methodId) {
                default:
                    throw new java.lang.AssertionError();
            }
        }
    }
}
