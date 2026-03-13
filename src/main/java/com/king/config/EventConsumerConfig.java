package com.king.config;

import com.king.dto.Product;
import com.king.entity.ProductEntity;
import com.king.repo.ProductRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
public class EventConsumerConfig {
    @Bean
    public Consumer<Product> paymentEventConsumer(final ProductRepository productRepository) {
        //listen payment-event-topic
        //will check payment status
        //if payment status completed -> complete the order
        //if payment status failed -> cancel the order
        return (product) -> {
            System.out.println("Product Event Received: " + product);
            ProductEntity entity = new ProductEntity();
            entity.setId(product.id());
            entity.setName(product.name());

            ProductEntity savedProduct = productRepository.save(entity).block();
            if (savedProduct == null) {
                throw new IllegalStateException("Product save returned null for id " + product.id());
            }
            System.out.println("Product saved: " + savedProduct.getId());
        };
    }
}
