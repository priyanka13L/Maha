package com.example.Rest_Gateway.filter;

import com.example.Rest_Gateway.Util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;





    @Component
    public class JwtAuthFilter extends AbstractGatewayFilterFactory<com.example.Rest_Gateway.filter.JwtAuthFilter.Config> {

        @Autowired
        private JwtUtil jwtUtil;

        public JwtAuthFilter() {
            super(Config.class);
        }

        @Override
        public GatewayFilter apply(Config config) {
            return (exchange, chain) -> {
                String path = exchange.getRequest().getURI().getPath();

                // ✅ Skip JWT check for login and register endpoints
                if (path.contains("/user/login") || path.contains("/user/register")) {
                    return chain.filter(exchange);
                }

                String authHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);

                if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                    return this.onError(exchange, "Missing or invalid Authorization header",
                            HttpStatus.UNAUTHORIZED);
                }

                String token = authHeader.substring(7);

                if (!jwtUtil.isTokenValid(token)) {
                    return this.onError(exchange, "Invalid JWT token", HttpStatus.UNAUTHORIZED);
                }

                // Optionally forward username to downstream services
                String username = jwtUtil.extractUsername(token);
                exchange = exchange.mutate()
                        .request(r -> r.headers(headers -> headers.add("X-Authenticated-User", username)))
                        .build();

                return chain.filter(exchange);
            };
        }

        private Mono<Void> onError(ServerWebExchange exchange, String err, HttpStatus httpStatus) {
            exchange.getResponse().setStatusCode(httpStatus);
            return exchange.getResponse().setComplete();
        }

        public static class Config {
        }
    }


