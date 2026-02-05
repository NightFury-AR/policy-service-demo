package com.nightfury.policy_cloud_service.demo.resilence;


import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/simulate")
@RequiredArgsConstructor
public class ResilienceSimulationController {

    private final ResilienceSimulationService service;

    @GetMapping("/circuit-breaker")
    public Mono<String> circuitBreaker() {
        return service.failure();
    }

    @GetMapping("/retry")
    public Mono<String> retry() {
        return service.retryFailure();
    }

    @GetMapping("/time-limiter")
    public Mono<String> timeLimiter() {
        return service.delay(3000);
    }

    @GetMapping("/bulkhead")
    public Mono<String> bulkhead() {
        return service.bulkhead();
    }
}

