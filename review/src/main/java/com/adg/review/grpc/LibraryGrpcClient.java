package com.adg.review.grpc;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
public class LibraryGrpcClient {

    @Value("${grpc.library.host:localhost}")
    private String host;

    @Value("${grpc.library.port:9090}")
    private int port;

    private ManagedChannel channel;
    private LibraryServiceGrpc.LibraryServiceBlockingStub stub;

    @PostConstruct
    public void init() {
        channel = ManagedChannelBuilder
                .forAddress(host, port)
                .usePlaintext() // ATTENZIONE: solo per sviluppo locale. In produzione usare .useTransportSecurity()
                .build();
        stub = LibraryServiceGrpc.newBlockingStub(channel);
    }

    @PreDestroy
    public void shutdown() {
        if (channel != null && !channel.isShutdown()) {
            channel.shutdown();
        }
    }

    public boolean verifyOwnership(String username, Long gameId) {
        try {
            LibraryProto.OwnershipRequest request = LibraryProto.OwnershipRequest.newBuilder()
                    .setUsername(username)
                    .setGameId(gameId)
                    .build();

            LibraryProto.OwnershipResponse response = stub.verifyOwnership(request);
            return response.getOwnsGame();

        } catch (Exception e) {
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Libreria Digitale non raggiungibile: " + e.getMessage()
            );
        }
    }
}