package com.example.api_gateway.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class RequestLoggingGatewayFilterFactory
        extends AbstractGatewayFilterFactory<RequestLoggingGatewayFilterFactory.Config> {

    private static final Logger log =
            LoggerFactory.getLogger(RequestLoggingGatewayFilterFactory.class);

    public RequestLoggingGatewayFilterFactory() {
        super(Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            ServerHttpRequest request = exchange.getRequest();

            log.info("  Incoming request:");
            log.info("   Method : {}", request.getMethod());
            log.info("   Path   : {}", request.getURI().getPath());
            log.info("   Host   : {}",
                    request.getHeaders().getFirst("Host"));

            return chain.filter(exchange).then(
                    Mono.fromRunnable(() ->
                            log.info("  Response status: {}",
                                    exchange.getResponse().getStatusCode())
                    )
            );
        };
    }

    public static class Config {
    }
}