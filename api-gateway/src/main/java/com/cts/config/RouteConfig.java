package com.cts.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RouteConfig {

    @Bean
     RouteLocator routeLocator(RouteLocatorBuilder builder) {
        return builder.routes()
        		.route("auth-service", r -> r.path("/api/auth/**")
                        .uri("lb://auth-service"))
            .route("asset", r -> r.path("/api/assets/**")
                .uri("lb://asset"))
            .route("trading-company", r -> r.path("/api/companies/**")
                .uri("lb://trading-company"))
            .route("trade-orders", r -> r.path("/api/tradeOrders/**")
                .uri("lb://trade-orders"))
            .route("settlement", r -> r.path("/api/settlements/**")
                .uri("lb://settlement"))
            .route("TRADERS", r -> r.path("/api/traders/**")
                .uri("lb://traders"))
            .build();
    }
}
