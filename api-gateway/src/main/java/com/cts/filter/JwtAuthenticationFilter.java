package com.cts.filter;

import com.cts.dto.UserInfo;
import com.cts.service.AuthServiceClient;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter implements GlobalFilter, Ordered {

    private final AuthServiceClient authServiceClient;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        String path = request.getPath().value();
        String method = request.getMethod().name();

        // Allow public access to auth endpoints
        if (path.startsWith("/api/auth")) {
            return chain.filter(exchange);
        }

        // Protect trader, company, trade-orders, assets, and settlements, endpoints
        if (path.startsWith("/api/traders") ||
                path.startsWith("/api/companies") ||
                path.startsWith("/api/tradeOrders") ||
                path.startsWith("/api/assets") || path.startsWith("/api/settlements"))
        {
            String token = getTokenFromRequest(request);

            if (!StringUtils.hasText(token)) {
                System.out.println(" No token provided");
                return onError(exchange, "No token provided", HttpStatus.UNAUTHORIZED);
            }

            return authServiceClient.validateTokenAndGetUserInfo(token)
                .flatMap(userInfo -> {
                    if (userInfo == null || !userInfo.isValid()) {
                        System.out.println(" Token validation failed: invalid user info");
                        return onError(exchange, "Invalid token", HttpStatus.UNAUTHORIZED);
                    }

                    System.out.println(" Token validated for user: " + userInfo.getUsername());
                    System.out.println(" Roles: " + userInfo.getRoles());

                    // Enforce admin role for modifying methods
                    if (method.equalsIgnoreCase("POST") || method.equalsIgnoreCase("PUT") || method.equalsIgnoreCase("DELETE")) {
                        boolean isAdmin = userInfo.getRoles().stream()
                            .map(String::toUpperCase)
                            .anyMatch(role -> role.equals("ADMIN") || role.equals("ROLE_ADMIN"));

                        if (!isAdmin) {
                            System.out.println(" Access denied: user lacks admin role");
                            return onError(exchange, "Admin privileges required", HttpStatus.FORBIDDEN);
                        }
                    }

                    // Inject user info into headers for all requests
                    ServerHttpRequest mutatedRequest = request.mutate()
                        .header("X-User-Name", userInfo.getUsername())
                        .header("X-User-Roles", String.join(",", userInfo.getRoles()))
                        .build();

                    return chain.filter(exchange.mutate().request(mutatedRequest).build());
                })
                .onErrorResume(e -> {
                    System.out.println(" Exception during token validation: " + e.getMessage());
                    return onError(exchange, "Token validation failed", HttpStatus.UNAUTHORIZED);
                });
        }

        // Allow other paths without filtering
        return chain.filter(exchange);
    }

    private String getTokenFromRequest(ServerHttpRequest request) {
        String bearerToken = request.getHeaders().getFirst("Authorization");
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }

    private Mono<Void> onError(ServerWebExchange exchange, String error, HttpStatus status) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(status);
        response.getHeaders().add("Content-Type", "application/json");
        String body = "{\"error\":\"" + error + "\",\"status\":" + status.value() + "}";
        return response.writeWith(Mono.just(response.bufferFactory().wrap(body.getBytes())));
    }

    @Override
    public int getOrder() {
        return -100;
    }
}
