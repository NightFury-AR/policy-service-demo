package com.nightfury.policy_cloud_service.infrastructure.logging;

import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
public class CorrelationIdWebFilter implements WebFilter {

    public static final String CORRELATION_ID_HEADER = "X-Correlation-Id";
    public static final String CORRELATION_ID_KEY = "correlationId";

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {

        String correlationId = exchange.getRequest()
                .getHeaders()
                .getFirst(CORRELATION_ID_HEADER);

        if (correlationId == null || correlationId.isBlank()) {
            correlationId = UUID.randomUUID().toString();
        }

        String finalCorrelationId = correlationId;

        return chain.filter(exchange)
                // 1️⃣ Put into Reactor Context
                .contextWrite(ctx -> ctx.put(CORRELATION_ID_KEY, finalCorrelationId))

                // 2️⃣ Put into MDC BEFORE logging happens
                .doOnSubscribe(sub -> MDC.put(CORRELATION_ID_KEY, finalCorrelationId))

                // 3️⃣ Always clean MDC
                .doFinally(signalType -> MDC.remove(CORRELATION_ID_KEY));
    }


}

