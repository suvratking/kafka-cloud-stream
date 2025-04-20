package com.king.handler;

import com.king.dto.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;

@Service
public class ProductHandler {

    @Autowired
    private Sinks.Many<Product> orderSinks;

    public Mono<ServerResponse> getProduct(ServerRequest request){
        var product = new Product(System.currentTimeMillis(), "King");
        var customerList = Flux.just(product);
        boolean success = orderSinks.tryEmitNext(product).isSuccess();
        System.out.printf("success: %s, product: %s%n", success, product);
        return ServerResponse.ok().body(customerList,Product.class);
    }

}