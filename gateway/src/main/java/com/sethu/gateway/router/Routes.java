package com.sethu.gateway.router;

import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import org.apache.catalina.Server;
import org.springframework.cloud.gateway.server.mvc.filter.CircuitBreakerFilterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.web.servlet.function.*;

import java.net.URI;

import static org.springframework.cloud.gateway.server.mvc.common.MvcUtils.setRequestUrl;
import static org.springframework.http.HttpStatus.SERVICE_UNAVAILABLE;

@Configuration
public class Routes {

    @Bean
    public RouterFunction<ServerResponse> productServiceRoute() {
        return GatewayRouterFunctions.route("product-service")
            .route(RequestPredicates.path("/api/product/**"), HandlerFunctions.http())
            .before(request -> {
                setRequestUrl(request, URI.create("http://localhost:8080"));
                return request;
            })
            .filter(CircuitBreakerFilterFunctions.circuitBreaker("product-service-circuitbreaker",
                URI.create("forward:/fallback")))
            .build();
    }

    @Bean
    public RouterFunction<ServerResponse> orderServiceRoute() {
        return GatewayRouterFunctions.route("order-service")
            .route(RequestPredicates.path("/api/orders/**"), HandlerFunctions.http())
            .before(request -> {
                setRequestUrl(request, URI.create("http://localhost:8081"));
                return request;
            })
            .filter(CircuitBreakerFilterFunctions.circuitBreaker("order-service-circuitbreaker",
                URI.create("forward:/fallback")))
            .build();
    }

    @Bean
    public RouterFunction<ServerResponse> inventoryServiceRoute() {
        return GatewayRouterFunctions.route("inventory-service")
            .route(RequestPredicates.path("/api/inventory/**"), HandlerFunctions.http())
            .before(request -> {
                setRequestUrl(request, URI.create("http://localhost:8082"));
                return request;
            })
            .filter(CircuitBreakerFilterFunctions.circuitBreaker("inventory-service-circuitbreaker",
                URI.create("forward:/fallback")))
            .build();
    }

    @Bean
    public RouterFunction<ServerResponse> fallback() {
        return GatewayRouterFunctions.route("fallbackRoute")
            .GET("/fallback",request -> ServerResponse.status(HttpStatus.SERVICE_UNAVAILABLE)
            .body("Service Not Available"))
            .build();
    }
}
