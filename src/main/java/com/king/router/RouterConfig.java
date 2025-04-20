package com.king.router;

import com.king.handler.ProductHandler;
import com.king.handler.ProductStreamHandler;
import io.swagger.v3.oas.annotations.Operation;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class RouterConfig {

    @Autowired
    private ProductHandler handler;

    @Autowired
    private ProductStreamHandler streamHandler;

    @Bean
    @RouterOperations({@RouterOperation(path = "/router/product", beanClass = ProductHandler.class, beanMethod = "getProduct", method = RequestMethod.GET, produces = "application/json", operation = @Operation(summary = "Get Product", description = "Get Product by Id", tags = {"Product"})),
            @RouterOperation(path = "/router/customers/stream", beanClass = ProductStreamHandler.class, beanMethod = "getProducts", method = RequestMethod.GET, produces = "text/event-stream", operation = @Operation(summary = "Get Products Stream", description = "Get Products Stream", tags = {"Product"})),
            @RouterOperation(path = "/")})
    public RouterFunction<ServerResponse> routerFunction() {
        return RouterFunctions.route()
                .GET("/router/product", handler::getProduct)
                .GET("/router/customers/stream", streamHandler::getProducts)
                .GET("/", request -> ServerResponse.ok().bodyValue("Hello World"))
                .build();

    }
}