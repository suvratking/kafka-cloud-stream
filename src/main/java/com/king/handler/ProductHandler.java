package com.king.handler;

import com.king.dto.Product;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;

@Service
public class ProductHandler {

    private final Sinks.Many<Message<Product>> orderSinks;

    public ProductHandler(Sinks.Many<Message<Product>> orderSinks) {
        this.orderSinks = orderSinks;
    }

    public Mono<ServerResponse> getProduct(ServerRequest request){
        var product = new Product(System.currentTimeMillis(), "iPhone");
        var customerList = Flux.just(product);
        var message = MessageBuilder.withPayload(product)
                .setHeader(KafkaHeaders.KEY, "product-" + product.id())
                .build();
        boolean success = orderSinks.tryEmitNext(message).isSuccess();
        System.out.printf("success: %s, product: %s%n", success, product);
        return ServerResponse.ok().body(customerList,Product.class);
    }

}
