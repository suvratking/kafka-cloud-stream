package com.king.handler;

import com.king.dto.Product;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class ProductStreamHandler {

    public Mono<ServerResponse> getProducts(ServerRequest request) {
        Flux<Product> customersStream = Flux.just(new Product(1L,"King"));
        return ServerResponse.ok().
                contentType(MediaType.TEXT_EVENT_STREAM)
                .body(customersStream, Product.class);
    }
}