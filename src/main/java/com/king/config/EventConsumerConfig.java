package com.king.config;

import com.king.dto.Product;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
public class EventConsumerConfig {


    @Bean
    public Consumer<Product> paymentEventConsumer() {
        //listen payment-event-topic
        //will check payment status
        //if payment status completed -> complete the order
        //if payment status failed -> cancel the order
        return (product) -> {
            System.out.println("Product Event Received: " + product);
        };
    }
}