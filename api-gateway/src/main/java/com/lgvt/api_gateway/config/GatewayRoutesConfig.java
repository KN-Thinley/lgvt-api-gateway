package com.lgvt.api_gateway.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayRoutesConfig {
    @Autowired
    private AuthenticationFilter filter;

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()

                // Route for USER-SERVICE
                .route("user-service", r -> r
                        .path("/api/auth/**") // Frontend will call this
                        .filters(f -> f.filter(filter)) // Apply the AuthenticationFilter
                        .uri("lb://USER-SERVICE")) // Internally forwards to the service registered with Eureka

                // Route for CANDIDATE-SERVICE
                .route("candidate-service", r -> r
                        .path("/api/candidates/**")
                        .filters(f -> f.filter(filter)) // Apply the AuthenticationFilter
                        .uri("lb://CANDIDATE-SERVICE"))

                .route("ballot-service", r -> r
                        .path("/api/ballot/**")
                        .filters(f -> f.filter(filter)) // Apply the AuthenticationFilter
                        .uri("lb://BALLOT-SERVICE"))

                .route("voting-service", r -> r
                        .path("/api/voting/**")
                        .filters(f -> f.filter(filter)) // Apply the AuthenticationFilter
                        .uri("lb://VOTING-SERVICE"))

                .route("audit-log-service", r -> r
                        .path("/api/audits/**")
                        .filters(f -> f.filter(filter)) // Apply the AuthenticationFilter
                        .uri("lb://AUDIT-LOG-SERVICE"))

                // Add more routes here for other services
                .build();
    }
}
